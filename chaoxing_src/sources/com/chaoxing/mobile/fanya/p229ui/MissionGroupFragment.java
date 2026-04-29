package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListAdapter;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.p229ui.C13171d1;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MissionGroupFragment extends BaseFragment implements View.OnClickListener, AdapterView.OnItemClickListener, DragSortListView.InterfaceC29071j, DataLoader.OnCompleteListener {

    /* renamed from: t */
    public static final int f44247t = 61328;

    /* renamed from: u */
    public static final int f44248u = 61329;

    /* renamed from: v */
    public static final int f44249v = 61330;

    /* renamed from: w */
    public static final int f44250w = 61331;

    /* renamed from: x */
    public static final int f44251x = 61056;

    /* renamed from: y */
    public static final int f44252y = 0;

    /* renamed from: z */
    public static final int f44253z = 1;

    /* renamed from: e */
    public DragSortListView f44254e;

    /* renamed from: f */
    public int f44255f;

    /* renamed from: g */
    public int f44256g;

    /* renamed from: h */
    public View f44257h;

    /* renamed from: i */
    public C13171d1 f44258i;

    /* renamed from: l */
    public Course f44261l;

    /* renamed from: m */
    public Group f44262m;

    /* renamed from: n */
    public String f44263n;

    /* renamed from: o */
    public MissionGroup f44264o;

    /* renamed from: s */
    public MissionListData f44268s;

    /* renamed from: j */
    public List<MissionListData> f44259j = new ArrayList();

    /* renamed from: k */
    public List<Attachment> f44260k = new ArrayList();

    /* renamed from: p */
    public List<Attachment> f44265p = new ArrayList();

    /* renamed from: q */
    public List<MissionGroup> f44266q = new ArrayList();

    /* renamed from: r */
    public boolean f44267r = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionGroupFragment$a */
    public class C12904a implements C13171d1.b {
        public C12904a() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13171d1.b
        /* renamed from: a */
        public void mo49887a(MissionGroup group, int position) {
            MissionGroupFragment.this.m49868C9(group, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionGroupFragment$b */
    public class DialogInterfaceOnClickListenerC12905b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12905b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionGroupFragment$c */
    public class DialogInterfaceOnClickListenerC12906c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ MissionGroup f44271a;

        /* renamed from: b */
        public final /* synthetic */ int f44272b;

        public DialogInterfaceOnClickListenerC12906c(final MissionGroup val$group, final int val$position) {
            this.f44271a = val$group;
            this.f44272b = val$position;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MissionGroupFragment.this.m49876r9(this.f44271a, this.f44272b);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionGroupFragment$d */
    public class DialogInterfaceOnClickListenerC12907d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12907d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionGroupFragment$e */
    public class DialogInterfaceOnClickListenerC12908e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f44275a;

        /* renamed from: b */
        public final /* synthetic */ MissionGroup f44276b;

        /* renamed from: c */
        public final /* synthetic */ int f44277c;

        public DialogInterfaceOnClickListenerC12908e(final EditText val$etName, final MissionGroup val$missionGroup, final int val$position) {
            this.f44275a = val$etName;
            this.f44276b = val$missionGroup;
            this.f44277c = val$position;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MissionGroupFragment.this.f44263n = this.f44275a.getText().toString();
            MissionGroupFragment missionGroupFragment = MissionGroupFragment.this;
            missionGroupFragment.m49877s9(this.f44276b, missionGroupFragment.f44263n, this.f44277c);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionGroupFragment$f */
    public class C12909f implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f44279a;

        /* renamed from: b */
        public MissionGroup f44280b;

        /* renamed from: c */
        public String f44281c;

        public C12909f(HashMap<String, String> fieldsMap, MissionGroup group, String name) {
            this.f44279a = fieldsMap;
            this.f44280b = group;
            this.f44281c = name;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            MissionGroupFragment.this.getLoaderManager().destroyLoader(loader.getId());
            MissionGroupFragment.this.f44257h.setVisibility(8);
            MissionGroupFragment.this.m49882x9(loader.getId(), data, this.f44280b, this.f44281c);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            args.putSerializable("fieldsMap", this.f44279a);
            DataLoader dataLoader = new DataLoader(MissionGroupFragment.this.getActivity(), args);
            dataLoader.setOnCompleteListener(MissionGroupFragment.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: A9 */
    private void m49866A9(Result result) {
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("messages");
            result.setStatus(iOptInt);
            result.setMessage(strOptString);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: B9 */
    private void m49867B9(final MissionGroup missionGroup, final int position) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24879v("编辑分组名称");
        View viewInflate = LayoutInflater.from(getActivity()).inflate(C8207R.layout.mission_group_et, (ViewGroup) null);
        EditText editText = (EditText) viewInflate.findViewById(C8207R.id.et_name);
        editText.setText(missionGroup.getName());
        editText.setSelection(editText.length());
        customerDialog.m24870i(viewInflate);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC12907d());
        customerDialog.m24867L(C8207R.string.positive, new DialogInterfaceOnClickListenerC12908e(editText, missionGroup, position));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m49868C9(final MissionGroup group, final int position) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24879v("删除此分组，组下的活动会移动到未分组，确认删除？");
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC12905b());
        customerDialog.m24867L(C8207R.string.positive, new DialogInterfaceOnClickListenerC12906c(group, position));
        customerDialog.show();
    }

    private void initView(View view) {
        this.f44257h = view.findViewById(C8207R.id.viewLoading);
        DragSortListView dragSortListView = (DragSortListView) view.findViewById(C8207R.id.listView);
        this.f44254e = dragSortListView;
        dragSortListView.setDragEnabled(true);
        this.f44254e.setDropListener(this);
        this.f44254e.setOnItemClickListener(this);
        C13171d1 c13171d1 = new C13171d1(getActivity(), this.f44259j, this.f44255f);
        this.f44258i = c13171d1;
        this.f44254e.setAdapter((ListAdapter) c13171d1);
        this.f44258i.notifyDataSetChanged();
        this.f44258i.m50793b(new C12904a());
    }

    /* renamed from: t9 */
    private String m49878t9() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f44260k.size(); i11++) {
            Attachment attachment = this.f44260k.get(i11);
            if (attachment.getAttachmentType() == 15) {
                if (i11 == this.f44260k.size() - 1) {
                    sb2.append(attachment.getAtt_chat_course().getAid() + "");
                } else {
                    sb2.append(attachment.getAtt_chat_course().getAid() + ",");
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: u9 */
    private void m49879u9(Result result, MissionGroup group) {
        this.f44266q.clear();
        this.f44265p.clear();
        if (result.getStatus() != 1) {
            C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
            return;
        }
        Iterator<MissionListData> it = this.f44259j.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            MissionListData next = it.next();
            MissionGroup missionGroup = next.getMissionGroup();
            if (next.getMissionList() != null) {
                this.f44265p.addAll(next.getMissionList());
            }
            if (C26117w.m106852d(group.getId(), missionGroup.getId())) {
                this.f44266q.add(missionGroup);
                it.remove();
                break;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f44268s);
        arrayList.addAll(this.f44259j);
        C12265d.m47318b().m47322e("data", arrayList);
        this.f44258i.notifyDataSetChanged();
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* renamed from: D9 */
    public void m49885D9() {
        getLoaderManager().destroyLoader(61331);
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        try {
            JSONArray jSONArray = new JSONArray();
            for (MissionListData missionListData : this.f44259j) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", missionListData.getMissionGroup().getId());
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", jSONArray);
            map.put("data", jSONObject2.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        bundle.putString("apiUrl", this.f44256g == 0 ? String.format(C40492a.m164863y3(this.f44261l.f23564id), new Object[0]) : String.format(C40492a.m164858x3(), new Object[0]));
        getLoaderManager().initLoader(61331, bundle, new C12909f(map, null, ""));
        this.f44257h.setVisibility(0);
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        if (from == to2) {
            return;
        }
        this.f44267r = true;
        if (getActivity() instanceof EditMissionActivity) {
            ((EditMissionActivity) getActivity()).m49647h5();
        }
        List<MissionListData> list = this.f44259j;
        list.add(to2, list.remove(from));
        this.f44258i.notifyDataSetChanged();
    }

    /* renamed from: q9 */
    public void m49886q9() {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateMissonGroupActivity.class);
        Bundle bundle = new Bundle();
        if (this.f44256g == 0) {
            bundle.putParcelable("course", this.f44261l);
        } else {
            bundle.putParcelable("group", this.f44262m);
        }
        bundle.putInt("type", this.f44256g);
        intent.putExtras(bundle);
        startActivityForResult(intent, 61056);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r9 */
    public void m49876r9(MissionGroup group, int position) {
        String str;
        getLoaderManager().destroyLoader(61330);
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        map.put("id", group.getId());
        if (this.f44256g == 0) {
            str = String.format(C40492a.m164794l(), new Object[0]);
        } else {
            str = String.format(C40492a.m164789k(), new Object[0]);
        }
        bundle.putString("apiUrl", str);
        getLoaderManager().initLoader(61330, bundle, new C12909f(map, group, ""));
        this.f44257h.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s9 */
    public void m49877s9(MissionGroup missionGroup, String name, int position) {
        String str;
        getLoaderManager().destroyLoader(61329);
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        map.put("id", missionGroup.getId());
        map.put("name", name);
        if (this.f44256g == 0) {
            str = String.format(C40492a.m164829s(), new Object[0]);
        } else {
            str = String.format(C40492a.m164824r(), new Object[0]);
        }
        bundle.putString("apiUrl", str);
        getLoaderManager().initLoader(61329, bundle, new C12909f(map, missionGroup, name));
        this.f44257h.setVisibility(0);
    }

    /* renamed from: v9 */
    private void m49880v9(Result result, MissionGroup group, String name) {
        if (result.getStatus() == 1) {
            Iterator<MissionListData> it = this.f44259j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                MissionGroup missionGroup = it.next().getMissionGroup();
                if (C26117w.m106852d(group.getId(), missionGroup.getId())) {
                    missionGroup.setName(name);
                    break;
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f44268s);
            arrayList.addAll(this.f44259j);
            C12265d.m47318b().m47322e("data", arrayList);
            this.f44258i.notifyDataSetChanged();
            C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
            return;
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* renamed from: w9 */
    private void m49881w9(Result result, MissionGroup group) {
        if (result.getStatus() == 1) {
            C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
            Intent intent = new Intent();
            intent.putExtra("moveGroup", group);
            getActivity().setResult(-1, intent);
            getActivity().finish();
            return;
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x9 */
    public void m49882x9(int loaderId, Result result, MissionGroup group, String name) {
        switch (loaderId) {
            case 61328:
                m49881w9(result, group);
                break;
            case 61329:
                m49880v9(result, group, name);
                break;
            case 61330:
                m49879u9(result, group);
                break;
            case 61331:
                m49883y9(result);
                break;
        }
    }

    /* renamed from: y9 */
    private void m49883y9(Result result) {
        if (result.getStatus() == 1) {
            C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
            Intent intent = new Intent();
            intent.putExtra("removeGroup", (ArrayList) this.f44266q);
            intent.putExtra("removeMission", (ArrayList) this.f44265p);
            getActivity().setResult(-1, intent);
            getActivity().finish();
            return;
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* renamed from: z9 */
    private void m49884z9(MissionGroup missionGroup, int position) {
        String str;
        getLoaderManager().destroyLoader(61328);
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        map.put("aids", m49878t9());
        map.put("planId", missionGroup.getId());
        if (this.f44256g == 0) {
            str = String.format(C40492a.m164793k3(), new Object[0]);
        } else {
            str = String.format(C40492a.m164788j3(), new Object[0]);
        }
        bundle.putString("apiUrl", str);
        getLoaderManager().initLoader(61328, bundle, new C12909f(map, missionGroup, ""));
        this.f44257h.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        MissionGroup missionGroup;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61056 && resultCode == -1 && data != null && (missionGroup = (MissionGroup) data.getParcelableExtra("data")) != null) {
            MissionListData missionListData = new MissionListData();
            missionListData.setMissionGroup(missionGroup);
            ArrayList arrayList = new ArrayList();
            arrayList.add(missionListData);
            this.f44259j.addAll(arrayList);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(this.f44268s);
            arrayList2.addAll(this.f44259j);
            C12265d.m47318b().m47322e("data", arrayList2);
            this.f44258i.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            getActivity().finish();
        } else if (id2 == C8207R.id.btnRight) {
            if (this.f44255f == 3) {
                m49886q9();
            } else {
                m49885D9();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        if (C26117w.m106865q(result.getRawData())) {
            return;
        }
        switch (loaderId) {
            case 61328:
            case 61329:
            case 61330:
            case 61331:
                m49866A9(result);
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_misson_group, (ViewGroup) null);
        List list = (List) C12265d.m47318b().m47321d("data");
        if (list != null && !list.isEmpty()) {
            this.f44259j.addAll(list);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f44255f = arguments.getInt("editMode");
            this.f44256g = arguments.getInt("type");
            this.f44264o = (MissionGroup) arguments.getParcelable("group");
            if (this.f44255f == 0) {
                this.f44268s = this.f44259j.remove(0);
            }
            this.f44260k = (List) C12265d.m47318b().m47321d("attachments");
            if (this.f44256g == 0) {
                this.f44261l = (Course) arguments.getParcelable("course");
            } else {
                this.f44262m = (Group) arguments.getParcelable(CreateTopicActivityNew.f51311b1);
            }
        }
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (this.f44255f == 0) {
            m49867B9(this.f44259j.get(position).getMissionGroup(), position);
        } else {
            MissionGroup missionGroup = this.f44259j.get(position).getMissionGroup();
            if (this.f44264o != null && C26117w.m106852d(missionGroup.getId(), this.f44264o.getId())) {
                C6518a.m23606k(getActivity(), "该活动已在此分组").m23623s();
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            m49884z9(missionGroup, position);
        }
        NBSActionInstrumentation.onItemClickExit();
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
