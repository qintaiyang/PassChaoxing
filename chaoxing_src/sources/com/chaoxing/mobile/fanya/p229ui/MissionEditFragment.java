package com.chaoxing.mobile.fanya.p229ui;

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
import android.widget.ListAdapter;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.course.persistence.C11563d;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.p229ui.MissionEditAdapter;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1119yd.C41628a;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MissionEditFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener, DragSortListView.InterfaceC29071j {

    /* renamed from: x */
    public static final int f44217x = 20737;

    /* renamed from: y */
    public static final int f44218y = 20738;

    /* renamed from: z */
    public static final int f44219z = 20739;

    /* renamed from: e */
    public DragSortListView f44220e;

    /* renamed from: f */
    public View f44221f;

    /* renamed from: g */
    public View f44222g;

    /* renamed from: h */
    public Button f44223h;

    /* renamed from: i */
    public Button f44224i;

    /* renamed from: k */
    public Course f44226k;

    /* renamed from: l */
    public Clazz f44227l;

    /* renamed from: m */
    public Group f44228m;

    /* renamed from: n */
    public MissionEditAdapter f44229n;

    /* renamed from: o */
    public int f44230o;

    /* renamed from: p */
    public int f44231p;

    /* renamed from: q */
    public int f44232q;

    /* renamed from: j */
    public ArrayList<MissionListData> f44225j = new ArrayList<>();

    /* renamed from: r */
    public boolean f44233r = false;

    /* renamed from: s */
    public List<Attachment> f44234s = new ArrayList();

    /* renamed from: t */
    public List<Attachment> f44235t = new ArrayList();

    /* renamed from: u */
    public AdapterView.OnItemClickListener f44236u = new C12896a();

    /* renamed from: v */
    public MissionEditAdapter.InterfaceC12895d f44237v = new C12897b();

    /* renamed from: w */
    public AdapterView.OnItemLongClickListener f44238w = new C12898c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditFragment$a */
    public class C12896a implements AdapterView.OnItemClickListener {
        public C12896a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (parent.getItemAtPosition(position) instanceof Attachment) {
                ((CheckBox) view.findViewById(C8207R.id.cb_selector)).setChecked(!r1.isChecked());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditFragment$b */
    public class C12897b implements MissionEditAdapter.InterfaceC12895d {
        public C12897b() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionEditAdapter.InterfaceC12895d
        /* renamed from: a */
        public void mo49826a(boolean selected, Attachment attachment) {
            if (selected) {
                MissionEditFragment.this.f44234s.add(attachment);
            } else {
                MissionEditFragment.this.f44234s.remove(attachment);
            }
            MissionEditFragment.this.m49848t9();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionEditAdapter.InterfaceC12895d
        /* renamed from: b */
        public boolean mo49827b(Attachment attachment) {
            return MissionEditFragment.this.f44234s.contains(attachment);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditFragment$c */
    public class C12898c implements AdapterView.OnItemLongClickListener {
        public C12898c() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if (parent.getItemAtPosition(position) instanceof MissionGroup) {
                MissionEditFragment.this.m49849v9();
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditFragment$d */
    public class DialogInterfaceOnClickListenerC12899d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12899d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MissionEditFragment.this.m49846r9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditFragment$e */
    public class C12900e implements Observer<C32518b<Result>> {
        public C12900e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                MissionEditFragment.this.f44221f.setVisibility(0);
                return;
            }
            MissionEditFragment.this.f44221f.setVisibility(8);
            if (response.m132376g()) {
                MissionEditFragment.this.m49854A9(response.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditFragment$f */
    public class C12901f implements Observer<C32518b<Result<List<MissionListData>>>> {
        public C12901f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<List<MissionListData>>> response) {
            if (response.m132375f()) {
                MissionEditFragment.this.f44221f.setVisibility(0);
                return;
            }
            MissionEditFragment.this.f44221f.setVisibility(8);
            if (response.m132376g()) {
                MissionEditFragment.this.m49855C9(response.f125855c);
            } else if (response.m132373d()) {
                C6518a.m23606k(MissionEditFragment.this.getContext(), C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditFragment$g */
    public class C12902g implements Observer<C32518b<Result>> {
        public C12902g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                MissionEditFragment.this.f44221f.setVisibility(0);
                return;
            }
            MissionEditFragment.this.f44221f.setVisibility(8);
            if (response.m132376g()) {
                MissionEditFragment.this.m49835D9(response.f125855c);
            } else if (response.m132373d()) {
                C6518a.m23606k(MissionEditFragment.this.getActivity(), C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditFragment$h */
    public class C12903h implements Observer<C32518b<Result>> {
        public C12903h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                MissionEditFragment.this.f44221f.setVisibility(0);
                return;
            }
            MissionEditFragment.this.f44221f.setVisibility(8);
            if (response.m132376g()) {
                MissionEditFragment.this.m49835D9(response.f125855c);
            } else if (response.m132373d()) {
                C6518a.m23606k(MissionEditFragment.this.getActivity(), C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* renamed from: G9 */
    private void m49837G9(int position) {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f44225j.size(); i12++) {
            if (i11 == position) {
                this.f44225j.remove(i12);
                return;
            }
            i11++;
            List<Attachment> missionList = this.f44225j.get(i12).getMissionList();
            if (missionList != null) {
                for (int i13 = 0; i13 < missionList.size(); i13++) {
                    if (i11 == position) {
                        missionList.remove(i13);
                        return;
                    }
                    i11++;
                }
            }
        }
    }

    /* renamed from: w9 */
    private MissionListData m49850w9(int position) {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f44225j.size(); i12++) {
            if (i11 == position) {
                return this.f44225j.get(i12);
            }
            i11++;
            List<Attachment> missionList = this.f44225j.get(i12).getMissionList();
            if (missionList != null) {
                for (int i13 = 0; i13 < missionList.size(); i13++) {
                    if (i11 == position) {
                        return this.f44225j.get(i12);
                    }
                    i11++;
                }
            }
        }
        return null;
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        this.f44233r = true;
        if (from == to2 || to2 == 0) {
            return;
        }
        Attachment attachment = (Attachment) this.f44229n.getItem(from);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= this.f44225j.size()) {
                break;
            }
            if (i12 == to2) {
                m49837G9(from);
                MissionListData missionListData = (i11 == 0 || from < to2) ? this.f44225j.get(i11) : this.f44225j.get(i11 - 1);
                List<Attachment> missionList = missionListData.getMissionList();
                if (missionList == null) {
                    missionList = new ArrayList<>();
                }
                if (i11 == 0 || from < to2) {
                    missionList.add(0, attachment);
                } else {
                    missionList.add(missionList.isEmpty() ? 0 : missionList.size(), attachment);
                }
                missionListData.setMissionList(missionList);
            } else {
                i12++;
                List<Attachment> missionList2 = this.f44225j.get(i11).getMissionList();
                if (missionList2 != null) {
                    int i13 = 0;
                    while (i13 < missionList2.size()) {
                        if (i12 == to2) {
                            MissionListData missionListDataM49850w9 = m49850w9(from);
                            MissionListData missionListDataM49850w92 = m49850w9(to2);
                            m49837G9(from);
                            if (from >= to2 || missionListDataM49850w9 == missionListDataM49850w92) {
                                missionList2.add(i13, attachment);
                            } else {
                                missionList2.add(i13 + 1, attachment);
                            }
                        } else {
                            i12++;
                            i13++;
                        }
                    }
                }
                i11++;
            }
        }
        this.f44229n.notifyDataSetChanged();
        m49848t9();
    }

    /* renamed from: B9 */
    private void m49834B9(List<MissionGroup> removeGroups, List<Attachment> removeAttachments) {
        this.f44225j.get(0).getMissionList().addAll(removeAttachments);
        Iterator<MissionListData> it = this.f44225j.iterator();
        while (it.hasNext()) {
            MissionGroup missionGroup = it.next().getMissionGroup();
            Iterator<MissionGroup> it2 = removeGroups.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (C26117w.m106852d(it2.next().getId(), missionGroup.getId())) {
                    it.remove();
                    break;
                }
            }
        }
        C12265d.m47318b().m47322e("data", this.f44225j);
        this.f44229n.notifyDataSetChanged();
    }

    /* renamed from: F9 */
    private void m49836F9() {
        Clazz clazz = this.f44227l;
        String str = clazz == null ? "" : clazz.f23564id;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        C11563d c11563dM44343l = C11563d.m44343l();
        Course course = this.f44226k;
        c11563dM44343l.m44355n(course.f23564id, str, puid, this.f44230o, 0, "", course.role).observe(this, new C12901f());
    }

    private void initView(View view) {
        this.f44221f = view.findViewById(C8207R.id.viewLoading);
        this.f44220e = (DragSortListView) view.findViewById(C8207R.id.list_view);
        MissionEditAdapter missionEditAdapter = new MissionEditAdapter(getActivity(), this.f44225j, this.f44230o);
        this.f44229n = missionEditAdapter;
        missionEditAdapter.m49833f(this.f44237v);
        this.f44220e.setAdapter((ListAdapter) this.f44229n);
        this.f44220e.setOnItemLongClickListener(this.f44238w);
        this.f44220e.setOnItemClickListener(this.f44236u);
        this.f44220e.setSelection(this.f44231p);
        this.f44220e.setDragEnabled(true);
        this.f44220e.setDropListener(this);
        this.f44222g = view.findViewById(C8207R.id.edit_toolbar);
        Button button = (Button) view.findViewById(C8207R.id.btn_delete);
        this.f44223h = button;
        button.setOnClickListener(this);
        Button button2 = (Button) view.findViewById(C8207R.id.btn_move);
        this.f44224i = button2;
        button2.setOnClickListener(this);
        m49848t9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r9 */
    public void m49846r9() {
        if (this.f44234s.isEmpty()) {
            return;
        }
        this.f44233r = true;
        try {
            String strM49851x9 = m49851x9();
            if (this.f44232q == 0) {
                C11563d.m44343l().m44344b(strM49851x9).observe(this, new C12900e());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: s9 */
    private void m49847s9() {
        if (this.f44234s.isEmpty()) {
            return;
        }
        this.f44233r = true;
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 0);
        C12265d.m47318b().m47322e("data", this.f44225j);
        C12265d.m47318b().m47322e("attachments", (ArrayList) this.f44234s);
        bundle.putParcelable("course", this.f44226k);
        bundle.putInt("type", 0);
        Intent intent = new Intent(getActivity(), (Class<?>) MissonGroupActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 20739);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t9 */
    public void m49848t9() {
        List<Attachment> list = this.f44234s;
        if (list == null || list.isEmpty()) {
            this.f44224i.setClickable(false);
            this.f44223h.setClickable(false);
            this.f44224i.setTextColor(Color.parseColor("#999999"));
            this.f44223h.setTextColor(Color.parseColor("#999999"));
            this.f44224i.setBackgroundColor(0);
            this.f44223h.setBackgroundColor(0);
        } else {
            this.f44224i.setClickable(true);
            this.f44223h.setClickable(true);
            this.f44224i.setTextColor(-1);
            this.f44223h.setTextColor(-1);
            this.f44224i.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_move));
            this.f44223h.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
        }
        if (getActivity() instanceof EditMissionActivity) {
            ((EditMissionActivity) getActivity()).m49647h5();
        }
    }

    /* renamed from: x9 */
    private String m49851x9() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f44234s.size(); i11++) {
            Attachment attachment = this.f44234s.get(i11);
            if (attachment.getAttachmentType() == 15) {
                if (i11 == this.f44234s.size() - 1) {
                    sb2.append(attachment.getAtt_chat_course().getAid() + "");
                } else {
                    sb2.append(attachment.getAtt_chat_course().getAid() + ",");
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: y9 */
    private void m49852y9() {
        this.f44235t.clear();
        Iterator<MissionListData> it = this.f44225j.iterator();
        while (it.hasNext()) {
            MissionListData next = it.next();
            if (next != null && next.getMissionList() != null && !next.getMissionList().isEmpty()) {
                this.f44235t.addAll(next.getMissionList());
            }
        }
    }

    /* renamed from: z9 */
    private JSONObject m49853z9() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator<MissionListData> it = this.f44225j.iterator();
            while (it.hasNext()) {
                MissionListData next = it.next();
                JSONObject jSONObject2 = new JSONObject();
                String id2 = next.getMissionGroup().getId();
                ArrayList arrayList = (ArrayList) next.getMissionList();
                StringBuilder sb2 = new StringBuilder();
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        Attachment attachment = (Attachment) arrayList.get(i11);
                        if (i11 == arrayList.size() - 1) {
                            sb2.append(attachment.getAtt_chat_course().getAid() + "");
                        } else {
                            sb2.append(attachment.getAtt_chat_course().getAid() + ",");
                        }
                    }
                }
                jSONObject2.put("plantid", id2);
                jSONObject2.put("aid", sb2.toString());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("data", jSONArray);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: E9 */
    public boolean m49856E9() {
        return (this.f44234s.isEmpty() || this.f44235t.isEmpty() || this.f44234s.size() != this.f44235t.size()) ? false : true;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return this.f44233r;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (!this.f44233r) {
            return false;
        }
        m49860K9();
        return true;
    }

    /* renamed from: u9 */
    public void m49861u9() {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateMissonGroupActivity.class);
        Bundle bundle = new Bundle();
        if (this.f44232q == 0) {
            bundle.putParcelable("course", this.f44226k);
        } else {
            bundle.putParcelable("group", this.f44228m);
        }
        bundle.putInt("type", this.f44232q);
        intent.putExtras(bundle);
        startActivityForResult(intent, 20737);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D9 */
    public void m49835D9(Result data) {
        if (data.getStatus() == 1) {
            getActivity().setResult(-1);
            getActivity().finish();
        } else {
            C6518a.m23606k(getActivity(), data.getMessage()).m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v9 */
    public void m49849v9() {
        if (getActivity() instanceof EditMissionActivity) {
            ((EditMissionActivity) getActivity()).m49645e5(0);
        }
    }

    /* renamed from: A9 */
    public final void m49854A9(Result data) {
        if (data.getStatus() == 1) {
            this.f44234s.clear();
            C6518a.m23606k(getActivity(), data.getMessage()).m23623s();
            m49836F9();
            return;
        }
        C6518a.m23606k(getActivity(), data.getMessage()).m23623s();
    }

    /* renamed from: C9 */
    public final void m49855C9(Result data) {
        if (data.getStatus() == 1) {
            List list = (List) data.getData();
            this.f44225j.clear();
            this.f44225j.addAll(list);
            C12265d.m47318b().m47322e("data", this.f44225j);
            m49852y9();
            this.f44229n.notifyDataSetChanged();
            m49848t9();
            return;
        }
        C6518a.m23606k(getActivity(), data.getMessage()).m23623s();
    }

    /* renamed from: H9 */
    public void m49857H9() {
        if (m49856E9()) {
            this.f44234s.clear();
            this.f44229n.notifyDataSetChanged();
        } else {
            this.f44234s.clear();
            this.f44234s.addAll(this.f44235t);
            this.f44229n.notifyDataSetChanged();
        }
        m49848t9();
    }

    /* renamed from: I9 */
    public final void m49858I9(String data) {
        C11563d.m44343l().m44365x(data).observe(this, new C12902g());
    }

    /* renamed from: J9 */
    public final void m49859J9(String data) {
        C11563d.m44343l().m44366y(data).observe(this, new C12903h());
    }

    /* renamed from: K9 */
    public void m49860K9() {
        try {
            String string = m49853z9().toString();
            if (this.f44232q == 0) {
                m49858I9(string);
            } else {
                m49859J9(string);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        MissionGroup missionGroup;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 20737) {
            if (resultCode == -1 && data != null && (missionGroup = (MissionGroup) data.getParcelableExtra("data")) != null) {
                MissionListData missionListData = new MissionListData();
                missionListData.setMissionGroup(missionGroup);
                this.f44225j.add(missionListData);
                C12265d.m47318b().m47322e("data", this.f44225j);
                this.f44229n.notifyDataSetChanged();
                this.f44220e.setSelection(this.f44229n.getCount());
                return;
            }
            return;
        }
        if (requestCode == 20738) {
            if (resultCode == -1 && data != null) {
                m49834B9(data.getParcelableArrayListExtra("removeGroup"), data.getParcelableArrayListExtra("removeMission"));
                return;
            }
            return;
        }
        if (requestCode == 20739 && resultCode == -1) {
            this.f44234s.clear();
            m49836F9();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            m49861u9();
        } else if (id2 == C8207R.id.btn_delete) {
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            customerDialog.m24883z(C8207R.string.activity_delete_message).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC12899d()).m24862G(C25727R.string.dialog_cancel_button, null);
            customerDialog.show();
        } else if (id2 == C8207R.id.btn_move) {
            m49847s9();
        } else if (id2 == C8207R.id.btnLeft2) {
            if (m49856E9()) {
                this.f44234s.clear();
                this.f44229n.notifyDataSetChanged();
            } else {
                this.f44234s.clear();
                this.f44234s.addAll(this.f44235t);
                this.f44229n.notifyDataSetChanged();
            }
            m49848t9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_mission_edit, (ViewGroup) null);
        List list = (List) C12265d.m47318b().m47321d("data");
        if (list != null && !list.isEmpty()) {
            this.f44225j.addAll(list);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f44226k = (Course) arguments.getParcelable("course");
            this.f44227l = (Clazz) arguments.getParcelable("clazz");
            this.f44228m = (Group) arguments.getParcelable("group");
            this.f44230o = arguments.getInt("status");
            this.f44231p = arguments.getInt("position");
            this.f44232q = arguments.getInt("type");
        }
        initView(viewInflate);
        m49852y9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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
