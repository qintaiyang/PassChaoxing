package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ExpandableListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.editor.EditorForTaskFragment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.p229ui.C13223v;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.refresh.PullToRefreshBase;
import com.fanzhou.refresh.PullToRefreshExpandableListView;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import ne.C37914j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseMissionFragment extends BaseFragment implements C13223v.k {

    /* renamed from: m */
    public static final int f43721m = 33041;

    /* renamed from: n */
    public static final int f43722n = 33042;

    /* renamed from: e */
    public Context f43723e;

    /* renamed from: f */
    public Course f43724f;

    /* renamed from: g */
    public PullToRefreshExpandableListView f43725g;

    /* renamed from: h */
    public View f43726h;

    /* renamed from: i */
    public View f43727i;

    /* renamed from: j */
    public ArrayList<MissionListData> f43728j = new ArrayList<>();

    /* renamed from: k */
    public C13223v f43729k;

    /* renamed from: l */
    public TextView f43730l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseMissionFragment$a */
    public class C12752a implements AdapterView.OnItemLongClickListener {
        public C12752a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            long expandableListPosition = ((ExpandableListView) CourseMissionFragment.this.f43725g.getRefreshableView()).getExpandableListPosition(position);
            int packedPositionType = ExpandableListView.getPackedPositionType(expandableListPosition);
            if (packedPositionType == 0) {
                ExpandableListView.getPackedPositionGroup(expandableListPosition);
                CourseMissionFragment.this.m49411w9();
                return false;
            }
            if (packedPositionType != 1) {
                return false;
            }
            ExpandableListView.getPackedPositionGroup(expandableListPosition);
            ExpandableListView.getPackedPositionChild(expandableListPosition);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseMissionFragment$b */
    public class ViewOnClickListenerC12753b implements View.OnClickListener {
        public ViewOnClickListenerC12753b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseMissionFragment.this.m49416x9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseMissionFragment$c */
    public class DialogInterfaceOnClickListenerC12754c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f43733a;

        /* renamed from: b */
        public final /* synthetic */ int f43734b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f43735c;

        public DialogInterfaceOnClickListenerC12754c(final int val$groupPositon, final int val$childPosition, final Attachment val$attachment) {
            this.f43733a = val$groupPositon;
            this.f43734b = val$childPosition;
            this.f43735c = val$attachment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseMissionFragment.this.m49410u9(this.f43733a, this.f43734b, this.f43735c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseMissionFragment$d */
    public class C12755d implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public int f43737a;

        /* renamed from: b */
        public int f43738b;

        public C12755d(int groupPositon, int childPosition) {
            this.f43737a = groupPositon;
            this.f43738b = childPosition;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            CourseMissionFragment.this.getLoaderManager().destroyLoader(loader.getId());
            if (data.getStatus() == 1) {
                ((MissionListData) CourseMissionFragment.this.f43728j.get(this.f43737a)).getMissionList().remove(this.f43738b);
                CourseMissionFragment.this.f43729k.notifyDataSetChanged();
                CourseMissionFragment.this.m49399E9();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(CourseMissionFragment.this.getActivity(), args);
            dataLoader.setOnCompleteListener(new C12757f(CourseMissionFragment.this, null));
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseMissionFragment$e */
    public class C12756e implements LoaderManager.LoaderCallbacks<Result> {
        public C12756e() {
        }

        public /* synthetic */ C12756e(CourseMissionFragment courseMissionFragment, C12752a c12752a) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            CourseMissionFragment.this.getLoaderManager().destroyLoader(loader.getId());
            CourseMissionFragment.this.f43726h.setVisibility(8);
            CourseMissionFragment.this.f43727i.setVisibility(8);
            if (data.getStatus() != 1) {
                CourseMissionFragment.this.f43727i.setVisibility(0);
                return;
            }
            List list = (List) data.getData();
            CourseMissionFragment.this.f43728j.clear();
            CourseMissionFragment.this.f43728j.addAll(list);
            if (CourseMissionFragment.this.f43728j != null) {
                for (int i11 = 0; i11 < CourseMissionFragment.this.f43728j.size(); i11++) {
                    ((ExpandableListView) CourseMissionFragment.this.f43725g.getRefreshableView()).expandGroup(i11);
                }
                CourseMissionFragment.this.f43729k.notifyDataSetChanged();
                CourseMissionFragment.this.m49399E9();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(CourseMissionFragment.this.getActivity(), args);
            dataLoader.setOnCompleteListener(new C12758g(CourseMissionFragment.this, null));
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseMissionFragment$f */
    public class C12757f implements DataLoader.OnCompleteListener {
        public C12757f() {
        }

        public /* synthetic */ C12757f(CourseMissionFragment courseMissionFragment, C12752a c12752a) {
            this();
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            String rawData = result.getRawData();
            if (!C26117w.m106867s(rawData)) {
                try {
                    JSONObject jSONObject = new JSONObject(rawData);
                    int iOptInt = jSONObject.optInt("status");
                    String strOptString = jSONObject.optString("message");
                    result.setStatus(iOptInt);
                    result.setMessage(strOptString);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseMissionFragment$g */
    public class C12758g implements DataLoader.OnCompleteListener {
        public C12758g() {
        }

        public /* synthetic */ C12758g(CourseMissionFragment courseMissionFragment, C12752a c12752a) {
            this();
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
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
                    List listM49409s9 = CourseMissionFragment.this.m49409s9(arrayList, arrayList2);
                    result.setStatus(iOptInt);
                    result.setData(listM49409s9);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* renamed from: B9 */
    public static CourseMissionFragment m49396B9(Bundle args) {
        CourseMissionFragment courseMissionFragment = new CourseMissionFragment();
        courseMissionFragment.setArguments(args);
        return courseMissionFragment;
    }

    /* renamed from: D9 */
    private void m49398D9(AttChatCourse attChatCourse, int from) {
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 1);
        bundle.putInt("from", from);
        bundle.putString("aid", attChatCourse.getAid() + "");
        C8107h.m31046a(getContext(), EditorForTaskFragment.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public void m49399E9() {
        if (this.f43728j.isEmpty()) {
            this.f43730l.setVisibility(0);
        } else {
            this.f43730l.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initView(View view) {
        PullToRefreshExpandableListView pullToRefreshExpandableListView = (PullToRefreshExpandableListView) view.findViewById(C8207R.id.lvMission);
        this.f43725g = pullToRefreshExpandableListView;
        ((ExpandableListView) pullToRefreshExpandableListView.getRefreshableView()).setGroupIndicator(null);
        C13223v c13223v = new C13223v(this.f43728j, this.f43723e, 3);
        this.f43729k = c13223v;
        c13223v.m50855h(this);
        ((ExpandableListView) this.f43725g.getRefreshableView()).setOnItemLongClickListener(new C12752a());
        ((ExpandableListView) this.f43725g.getRefreshableView()).setAdapter(this.f43729k);
        this.f43725g.setMode(PullToRefreshBase.Mode.DISABLED);
        View viewFindViewById = view.findViewById(C8207R.id.viewLoading);
        this.f43726h = viewFindViewById;
        viewFindViewById.setVisibility(0);
        View viewFindViewById2 = view.findViewById(C8207R.id.viewReload);
        this.f43727i = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC12753b());
        this.f43730l = (TextView) view.findViewById(C8207R.id.showEmpty);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s9 */
    public List<MissionListData> m49409s9(List<Attachment> list, List<MissionGroup> taskList) {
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

    /* renamed from: y9 */
    private int m49412y9(Object object) {
        Attachment attachment;
        MissionGroup missionGroup = null;
        if (object instanceof MissionGroup) {
            missionGroup = (MissionGroup) object;
            attachment = null;
        } else {
            attachment = object instanceof Attachment ? (Attachment) object : null;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f43728j.size() && (missionGroup == null || missionGroup != this.f43728j.get(i12).getMissionGroup()); i12++) {
            i11++;
            List<Attachment> missionList = this.f43728j.get(i12).getMissionList();
            if (missionList != null) {
                for (int i13 = 0; i13 < missionList.size(); i13++) {
                    if (attachment != null && C26117w.m106852d(attachment.getAtt_chat_course().getAid(), missionList.get(i13).getAtt_chat_course().getAid())) {
                        return i11;
                    }
                    i11++;
                }
            }
        }
        return i11;
    }

    /* renamed from: z9 */
    private Intent m49413z9(int mode, int position, MissionGroup missionGroup) {
        Bundle bundle = new Bundle();
        bundle.putInt("editMode", mode);
        bundle.putParcelable("course", this.f43724f);
        bundle.putParcelable("group", missionGroup);
        bundle.putInt("position", position);
        bundle.putInt("status", 3);
        bundle.putInt("type", 0);
        Intent intent = new Intent(getActivity(), (Class<?>) EditMissionActivity.class);
        intent.putExtras(bundle);
        return intent;
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: D1 */
    public void mo48288D1(final int groupPositon, final int childPosition, final Attachment attachment) {
        CustomerDialog customerDialog = new CustomerDialog(this.f43723e);
        customerDialog.m24883z(C8207R.string.activity_delete_message).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC12754c(groupPositon, childPosition, attachment)).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: S1 */
    public boolean mo48301S1(Attachment attachment) {
        m49415v9(((ExpandableListView) this.f43725g.getRefreshableView()).getItemAtPosition(((ExpandableListView) this.f43725g.getRefreshableView()).getFirstVisiblePosition()));
        return true;
    }

    /* renamed from: A9 */
    private void m49395A9(MissionGroup missionGroup, Attachment attachment) {
        C12265d.m47318b().m47322e("data", this.f43728j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        C12265d.m47318b().m47322e("attachments", arrayList);
        getActivity().startActivity(m49413z9(3, 0, missionGroup));
    }

    /* renamed from: C9 */
    private void m49397C9(Attachment attachment) {
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course.getActiveType() == 35) {
                m49398D9(att_chat_course, 0);
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(att_chat_course.getUrl());
            webViewerParams.setUseClientTool(2);
            Intent intent = new Intent(this.f43723e, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m49410u9(int groupPositon, int childPosition, Attachment attachment) {
        getLoaderManager().destroyLoader(33042);
        Bundle bundle = new Bundle();
        if (attachment.getAttachmentType() == 15) {
            bundle.putString("apiUrl", String.format(C40492a.m164806n1(), attachment.getAtt_chat_course().getAid(), 1));
            getLoaderManager().initLoader(33042, bundle, new C12755d(groupPositon, childPosition));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w9 */
    public void m49411w9() {
        C12265d.m47318b().m47322e("data", this.f43728j);
        getActivity().startActivity(m49413z9(0, 0, null));
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: O0 */
    public void mo48296O0(MissionGroup missionGroup, Attachment attachment) {
        m49395A9(missionGroup, attachment);
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: X1 */
    public void mo48307X1(Attachment attachment) {
        m49397C9(attachment);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f43723e = activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        this.f43724f = (Course) getArguments().getParcelable("course");
        View viewInflate = inflater.inflate(C8207R.layout.class_mission_list, container, false);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m49416x9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: t9 */
    public final void m49414t9(Attachment attachment) {
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course.getActiveType() == 35) {
                m49398D9(att_chat_course, 2);
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(att_chat_course.getCurl());
            webViewerParams.setUseClientTool(1);
            webViewerParams.setToolbarType(2);
            Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivity(intent);
        }
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: v0 */
    public void mo48315v0(int groupPosition, int childPosition, Attachment attachment) {
        m49414t9(attachment);
    }

    /* renamed from: v9 */
    public final void m49415v9(Object object) {
        C12265d.m47318b().m47322e("data", this.f43728j);
        getActivity().startActivity(m49413z9(1, m49412y9(object), null));
    }

    /* renamed from: x9 */
    public void m49416x9() {
        getLoaderManager().destroyLoader(33041);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C40492a.m164811o1(this.f43724f.f23564id, "", AccountManager.m97946E().m97969F().getPuid(), 3, 1, "", this.f43724f.role));
        getLoaderManager().initLoader(33041, bundle, new C12756e(this, null));
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: K1 */
    public void mo48293K1(Attachment attachment) {
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: o0 */
    public void mo48314o0(Attachment attachment) {
    }
}
