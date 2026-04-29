package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import androidx.activity.C0264s;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.course.persistence.C11563d;
import com.chaoxing.mobile.fanya.C12264c;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.p229ui.TaskEditAdapter;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m30.InterfaceC37621c;
import n30.InterfaceC37865b;
import n30.InterfaceC37867d;
import ne.C37914j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p1119yd.C41628a;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TaskEditFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener {

    /* renamed from: z */
    public static final int f44632z = 20739;

    /* renamed from: e */
    public SwipeRecyclerView f44633e;

    /* renamed from: f */
    public View f44634f;

    /* renamed from: g */
    public View f44635g;

    /* renamed from: h */
    public Button f44636h;

    /* renamed from: i */
    public Button f44637i;

    /* renamed from: j */
    public Course f44638j;

    /* renamed from: k */
    public Clazz f44639k;

    /* renamed from: l */
    public TaskEditAdapter f44640l;

    /* renamed from: n */
    public int f44642n;

    /* renamed from: m */
    public boolean f44641m = false;

    /* renamed from: o */
    public List<ClassTaskItem> f44643o = new ArrayList();

    /* renamed from: p */
    public List<ClassTaskItem> f44644p = new ArrayList();

    /* renamed from: q */
    public List<ClassTaskItem> f44645q = new ArrayList();

    /* renamed from: r */
    public int f44646r = -1;

    /* renamed from: s */
    public int f44647s = -1;

    /* renamed from: t */
    public boolean f44648t = false;

    /* renamed from: u */
    public InterfaceC37867d f44649u = new C12991a();

    /* renamed from: v */
    public InterfaceC37865b f44650v = new C12992b();

    /* renamed from: w */
    public InterfaceC37621c f44651w = new C12993c();

    /* renamed from: x */
    public TaskEditAdapter.InterfaceC12990d f44652x = new C12994d();

    /* renamed from: y */
    public AdapterView.OnItemLongClickListener f44653y = new C12995e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskEditFragment$a */
    public class C12991a implements InterfaceC37867d {

        /* renamed from: d */
        public int f44654d;

        @Override // n30.InterfaceC37867d
        /* renamed from: a */
        public void mo27102a(RecyclerView.ViewHolder viewHolder, int actionState) {
            if (actionState == 2) {
                this.f44654d = viewHolder.getAdapterPosition();
            } else if (actionState == 0) {
                int adapterPosition = viewHolder.getAdapterPosition();
                if (adapterPosition == 0 || adapterPosition == this.f44654d) {
                    return;
                }
                TaskEditFragment taskEditFragment = TaskEditFragment.this;
                taskEditFragment.f44641m = true;
                taskEditFragment.f44648t = true;
                TaskEditFragment.this.f44643o.add(adapterPosition, (ClassTaskItem) taskEditFragment.f44643o.remove(adapterPosition));
                TaskEditFragment.this.f44640l.notifyDataSetChanged();
                if (TaskEditFragment.this.f44646r == -1 || TaskEditFragment.this.f44647s == -1) {
                    TaskEditFragment.this.f44646r = this.f44654d;
                    TaskEditFragment.this.f44647s = adapterPosition;
                }
                TaskEditFragment taskEditFragment2 = TaskEditFragment.this;
                taskEditFragment2.f44646r = Math.min(taskEditFragment2.f44646r, this.f44654d);
                TaskEditFragment taskEditFragment3 = TaskEditFragment.this;
                taskEditFragment3.f44646r = Math.min(taskEditFragment3.f44646r, adapterPosition);
                TaskEditFragment taskEditFragment4 = TaskEditFragment.this;
                taskEditFragment4.f44647s = Math.max(taskEditFragment4.f44647s, this.f44654d);
                TaskEditFragment taskEditFragment5 = TaskEditFragment.this;
                taskEditFragment5.f44647s = Math.max(taskEditFragment5.f44647s, adapterPosition);
            }
            ((EditTaskActivity) TaskEditFragment.this.getActivity()).m49664i5();
        }

        public C12991a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskEditFragment$b */
    public class C12992b implements InterfaceC37865b {
        public C12992b() {
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: a */
        public boolean mo27100a(RecyclerView.ViewHolder srcHolder, RecyclerView.ViewHolder targetHolder) {
            int adapterPosition = srcHolder.getAdapterPosition();
            int adapterPosition2 = targetHolder.getAdapterPosition();
            if (adapterPosition2 == 0) {
                return true;
            }
            Collections.swap(TaskEditFragment.this.f44643o, adapterPosition, adapterPosition2);
            TaskEditFragment.this.f44640l.notifyItemMoved(adapterPosition, adapterPosition2);
            C12264c.m47294i(TaskEditFragment.this.getContext()).m47314u(true);
            return true;
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: b */
        public void mo27101b(RecyclerView.ViewHolder srcHolder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskEditFragment$c */
    public class C12993c implements InterfaceC37621c {
        public C12993c() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            CheckBox checkBox;
            if (!C0264s.m968a(TaskEditFragment.this.f44640l.m50151o(position)) || (checkBox = (CheckBox) itemView.findViewById(C8207R.id.cb_selector)) == null) {
                return;
            }
            checkBox.setChecked(!checkBox.isChecked());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskEditFragment$d */
    public class C12994d implements TaskEditAdapter.InterfaceC12990d {
        public C12994d() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TaskEditAdapter.InterfaceC12990d
        /* renamed from: a */
        public void mo50156a(boolean selected, ClassTaskItem task) {
            if (selected) {
                TaskEditFragment.this.f44644p.add(task);
            } else {
                TaskEditFragment.this.f44644p.remove(task);
            }
            TaskEditFragment.this.m50159A9();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TaskEditAdapter.InterfaceC12990d
        /* renamed from: b */
        public void mo50157b(TaskEditAdapter.TaskHolder holder) {
            TaskEditFragment.this.f44633e.m131427y(holder);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TaskEditAdapter.InterfaceC12990d
        /* renamed from: c */
        public boolean mo50158c(ClassTaskItem task) {
            return TaskEditFragment.this.f44644p.contains(task);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskEditFragment$e */
    public class C12995e implements AdapterView.OnItemLongClickListener {
        public C12995e() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if (parent.getItemAtPosition(position) instanceof MissionGroup) {
                TaskEditFragment.this.m50161E9();
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskEditFragment$f */
    public class DialogInterfaceOnClickListenerC12996f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12996f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TaskEditFragment.this.m50184y9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskEditFragment$g */
    public class C12997g implements Observer<C32518b<Result>> {
        public C12997g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                TaskEditFragment.this.f44634f.setVisibility(0);
                return;
            }
            TaskEditFragment.this.f44634f.setVisibility(8);
            if (response.m132376g()) {
                TaskEditFragment.this.m50164I9(response.f125855c);
            } else if (response.m132373d()) {
                C6518a.m23606k(TaskEditFragment.this.getContext(), C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskEditFragment$h */
    public class C12998h implements Observer<C32518b<Result>> {
        public C12998h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                TaskEditFragment.this.f44634f.setVisibility(0);
                return;
            }
            TaskEditFragment.this.f44634f.setVisibility(8);
            if (response.m132376g()) {
                TaskEditFragment.this.m50166K9(response.f125855c);
            } else if (response.m132373d()) {
                C6518a.m23606k(TaskEditFragment.this.getContext(), C41628a.m168537a(response.f125856d)).m23623s();
                TaskEditFragment.this.getActivity().finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A9 */
    public void m50159A9() {
        List<ClassTaskItem> list = this.f44644p;
        if (list == null || list.isEmpty()) {
            this.f44637i.setClickable(false);
            this.f44636h.setClickable(false);
            this.f44637i.setTextColor(Color.parseColor("#999999"));
            this.f44636h.setTextColor(Color.parseColor("#999999"));
            this.f44637i.setBackgroundColor(0);
            this.f44636h.setBackgroundColor(0);
        } else {
            this.f44637i.setClickable(true);
            this.f44636h.setClickable(true);
            this.f44637i.setTextColor(-1);
            this.f44636h.setTextColor(-1);
            this.f44637i.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_move));
            this.f44636h.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
        }
        if (getActivity() instanceof EditTaskActivity) {
            ((EditTaskActivity) getActivity()).m49664i5();
        }
    }

    /* renamed from: B9 */
    private void m50160B9() {
        if (this.f44644p.isEmpty() && this.f44645q.isEmpty()) {
            if (getActivity() instanceof EditTaskActivity) {
                ((EditTaskActivity) getActivity()).m49665j5(false);
            }
        } else if (getActivity() instanceof EditTaskActivity) {
            ((EditTaskActivity) getActivity()).m49665j5(true);
        }
    }

    /* renamed from: F9 */
    private String m50162F9() {
        String str = "";
        for (int i11 = 0; i11 < this.f44644p.size(); i11++) {
            ClassTaskItem classTaskItem = this.f44644p.get(i11);
            str = i11 == this.f44644p.size() - 1 ? str + classTaskItem.getClassTask().getAid() + "" : str + classTaskItem.getClassTask().getAid() + ",";
        }
        return str;
    }

    /* renamed from: H9 */
    private JSONObject m50163H9() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            long id2 = 0;
            for (ClassTaskItem classTaskItem : this.f44643o) {
                String str = "";
                if (classTaskItem.getItemType() == ClassTaskItem.ITEM_TYPE_TASK_GROUP) {
                    id2 = classTaskItem.getTaskGroup().getId();
                    jSONObject2.put("plaid", id2);
                    List<ClassTaskItem> unStartList = classTaskItem.getTaskGroup().getUnStartList();
                    if (unStartList != null && !unStartList.isEmpty()) {
                        String str2 = "";
                        for (int i11 = 0; i11 < unStartList.size(); i11++) {
                            ClassTaskItem classTaskItem2 = unStartList.get(i11);
                            str2 = i11 == unStartList.size() - 1 ? str2 + classTaskItem2.getClassTask().getAid() + "" : str2 + classTaskItem2.getClassTask().getAid() + ",";
                        }
                        str = str2;
                    }
                }
                jSONObject2.put("plantid", id2);
                jSONObject2.put("aid", str);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("data", jSONArray);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private void initView(View view) {
        this.f44634f = view.findViewById(C8207R.id.viewLoading);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.list_view);
        this.f44633e = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        TaskEditAdapter taskEditAdapter = new TaskEditAdapter(getActivity(), this.f44643o);
        this.f44640l = taskEditAdapter;
        taskEditAdapter.m50154r(this.f44652x);
        this.f44633e.setOnItemClickListener(this.f44651w);
        this.f44633e.setOnItemMoveListener(this.f44650v);
        this.f44633e.setOnItemStateChangedListener(this.f44649u);
        this.f44633e.setAdapter(this.f44640l);
        this.f44635g = view.findViewById(C8207R.id.edit_toolbar);
        Button button = (Button) view.findViewById(C8207R.id.btn_delete);
        this.f44636h = button;
        button.setOnClickListener(this);
        Button button2 = (Button) view.findViewById(C8207R.id.btn_move);
        this.f44637i = button2;
        button2.setOnClickListener(this);
        m50159A9();
    }

    /* renamed from: x9 */
    private List<MissionListData> m50183x9(List<Attachment> list, List<MissionGroup> taskList) {
        ArrayList arrayList = new ArrayList();
        for (MissionGroup missionGroup : taskList) {
            MissionListData missionListData = new MissionListData();
            missionListData.setMissionGroup(missionGroup);
            ArrayList arrayList2 = new ArrayList();
            for (Attachment attachment : list) {
                AttChatCourse att_chat_course = attachment.getAtt_chat_course();
                if (att_chat_course != null && C26117w.m106852d(missionGroup.getId(), att_chat_course.getPlanId())) {
                    arrayList2.add(attachment);
                }
            }
            missionListData.setMissionList(arrayList2);
            arrayList.add(missionListData);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y9 */
    public void m50184y9() {
        if (this.f44644p.isEmpty()) {
            return;
        }
        try {
            C11563d.m44343l().m44344b(m50162F9()).observe(this, new C12997g());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: D9 */
    public final void m50187D9() {
        Iterator<ClassTaskItem> it = this.f44645q.iterator();
        while (it.hasNext()) {
            ClassTaskItem next = it.next();
            if (next.getItemType() == ClassTaskItem.ITEM_TYPE_TASK) {
                Iterator<ClassTaskItem> it2 = this.f44644p.iterator();
                while (it2.hasNext()) {
                    if (C26117w.m106852d(it2.next().getClassTask().getAid(), next.getClassTask().getAid())) {
                        it.remove();
                    }
                }
            }
        }
    }

    /* renamed from: L9 */
    public boolean m50189L9() {
        return (this.f44644p.isEmpty() || this.f44643o.isEmpty() || this.f44644p.size() != this.f44645q.size()) ? false : true;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return this.f44641m && !this.f44645q.isEmpty();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (!this.f44641m || this.f44645q.isEmpty()) {
            return false;
        }
        m50191P9();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public void m50161E9() {
        if (getActivity() instanceof EditMissionActivity) {
            ((EditMissionActivity) getActivity()).m49645e5(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m50164I9(Result data) {
        if (data.getStatus() == 1) {
            Iterator<ClassTaskItem> it = this.f44643o.iterator();
            while (it.hasNext()) {
                ClassTaskItem next = it.next();
                if (next.getItemType() == ClassTaskItem.ITEM_TYPE_TASK) {
                    Iterator<ClassTaskItem> it2 = this.f44644p.iterator();
                    while (it2.hasNext()) {
                        if (C26117w.m106852d(it2.next().getClassTask().getAid(), next.getClassTask().getAid())) {
                            it.remove();
                        }
                    }
                }
            }
            C12264c c12264cM47294i = C12264c.m47294i(getContext());
            c12264cM47294i.m47314u(true);
            Map<Integer, List<ClassTaskItem>> mapM47304k = c12264cM47294i.m47304k();
            Integer num = C12264c.f42138o;
            mapM47304k.remove(num);
            mapM47304k.put(num, this.f44643o);
            this.f44640l.notifyDataSetChanged();
            m50187D9();
            this.f44644p.clear();
            m50159A9();
            m50160B9();
            C6518a.m23606k(getActivity(), data.getMessage()).m23623s();
            return;
        }
        C6518a.m23606k(getActivity(), data.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m50166K9(Result data) {
        if (data.getStatus() == 1) {
            getActivity().setResult(-1);
            getActivity().finish();
        } else {
            C6518a.m23606k(getActivity(), data.getMessage()).m23623s();
            getActivity().finish();
        }
    }

    /* renamed from: N9 */
    private void m50168N9(Result result) {
        String rawData = result.getRawData();
        if (!C26117w.m106867s(rawData)) {
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                int iOptInt = jSONObject.optInt("status");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("message");
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("taskList");
                ArrayList<Attachment> arrayList = new ArrayList<>();
                ArrayList arrayList2 = new ArrayList();
                if (jSONArrayOptJSONArray != null) {
                    arrayList = C37914j.m156011c(jSONArrayOptJSONArray.toString());
                }
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                        arrayList2.add((MissionGroup) C41243d.m166798a().m107935r(jSONArrayOptJSONArray2.getJSONObject(i11).toString(), MissionGroup.class));
                    }
                }
                List<MissionListData> listM50183x9 = m50183x9(arrayList, arrayList2);
                result.setStatus(iOptInt);
                result.setData(listM50183x9);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: z9 */
    private void m50185z9() {
        C12264c c12264cM47294i = C12264c.m47294i(getContext());
        c12264cM47294i.m47310q(this.f44643o);
        c12264cM47294i.m47314u(true);
        c12264cM47294i.m47317x(this.f44644p);
        c12264cM47294i.m47316w(1);
        c12264cM47294i.m47313t(39169);
        c12264cM47294i.m47312s(this.f44638j);
        c12264cM47294i.m47311r(this.f44639k);
        Intent intent = new Intent(getContext(), (Class<?>) EditTaskActivity.class);
        intent.putExtra("editMode", 39169);
        startActivityForResult(intent, 20739);
    }

    /* renamed from: C9 */
    public void m50186C9() {
        ((EditTaskActivity) getActivity()).m49662e5();
    }

    /* renamed from: G9 */
    public void m50188G9() {
        C12264c c12264cM47294i = C12264c.m47294i(getContext());
        this.f44638j = c12264cM47294i.m47301g();
        this.f44639k = c12264cM47294i.m47300f();
        this.f44643o.clear();
        this.f44643o.addAll(c12264cM47294i.m47298d());
        this.f44645q.clear();
        for (ClassTaskItem classTaskItem : this.f44643o) {
            if (classTaskItem.getItemType() == ClassTaskItem.ITEM_TYPE_TASK) {
                this.f44645q.add(classTaskItem);
            }
        }
        TaskEditAdapter taskEditAdapter = this.f44640l;
        if (taskEditAdapter != null) {
            taskEditAdapter.notifyDataSetChanged();
        }
        m50160B9();
    }

    /* renamed from: O9 */
    public void m50190O9() {
        if (m50189L9()) {
            this.f44644p.clear();
            this.f44640l.notifyDataSetChanged();
        } else {
            this.f44644p.clear();
            this.f44644p.addAll(this.f44645q);
            this.f44640l.notifyDataSetChanged();
        }
        m50159A9();
    }

    /* renamed from: P9 */
    public void m50191P9() {
        try {
            C11563d.m44343l().m44365x(C12264c.m47294i(getContext()).m47303j(this.f44643o)).observe(this, new C12998h());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 20739 && resultCode == -1) {
            this.f44644p.clear();
            m50167M9();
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
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            m50186C9();
        } else if (id2 == C8207R.id.btn_delete) {
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            customerDialog.m24883z(C8207R.string.activity_delete_message).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC12996f()).m24862G(C25727R.string.dialog_cancel_button, null);
            customerDialog.show();
        } else if (id2 == C8207R.id.btn_move) {
            m50185z9();
        } else if (id2 == C8207R.id.btnLeft2) {
            if (m50189L9()) {
                this.f44644p.clear();
                this.f44640l.notifyDataSetChanged();
            } else {
                this.f44644p.clear();
                this.f44644p.addAll(this.f44645q);
                this.f44640l.notifyDataSetChanged();
            }
            m50159A9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_task_edit, (ViewGroup) null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f44642n = arguments.getInt("editMode");
        }
        initView(viewInflate);
        m50188G9();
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

    /* renamed from: M9 */
    private void m50167M9() {
    }

    /* renamed from: J9 */
    private void m50165J9(Loader<Result> loader, Result data) {
    }
}
