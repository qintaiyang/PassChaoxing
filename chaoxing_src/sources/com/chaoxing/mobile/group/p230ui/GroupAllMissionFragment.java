package com.chaoxing.mobile.group.p230ui;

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
import com.android.common.utils.CommonUtils;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.editor.EditorForTaskFragment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.p229ui.EditMissionActivity;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.C15933u0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.refresh.PullToRefreshBase;
import com.fanzhou.refresh.PullToRefreshExpandableListView;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SlideExpandableListView;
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
public class GroupAllMissionFragment extends DefaultFragment implements C15933u0.h {

    /* renamed from: q */
    public static final int f51542q = 33041;

    /* renamed from: r */
    public static final int f51543r = 33042;

    /* renamed from: g */
    public Context f51544g;

    /* renamed from: h */
    public Group f51545h;

    /* renamed from: i */
    public PullToRefreshExpandableListView f51546i;

    /* renamed from: j */
    public View f51547j;

    /* renamed from: k */
    public View f51548k;

    /* renamed from: m */
    public C15933u0 f51550m;

    /* renamed from: n */
    public TextView f51551n;

    /* renamed from: l */
    public ArrayList<MissionListData> f51549l = new ArrayList<>();

    /* renamed from: o */
    public ExpandableListView.OnChildClickListener f51552o = new C14833b();

    /* renamed from: p */
    public AdapterView.OnItemLongClickListener f51553p = new C14834c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupAllMissionFragment$a */
    public class ViewOnClickListenerC14832a implements View.OnClickListener {
        public ViewOnClickListenerC14832a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupAllMissionFragment.this.m57343M9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupAllMissionFragment$b */
    public class C14833b implements ExpandableListView.OnChildClickListener {
        public C14833b() {
        }

        @Override // android.widget.ExpandableListView.OnChildClickListener
        public boolean onChildClick(ExpandableListView parent, View v11, int groupPosition, int childPosition, long id2) {
            if (CommonUtils.isFastClick()) {
                return false;
            }
            GroupAllMissionFragment.this.m57334R9((Attachment) GroupAllMissionFragment.this.f51550m.getChild(groupPosition, childPosition));
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupAllMissionFragment$c */
    public class C14834c implements AdapterView.OnItemLongClickListener {
        public C14834c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            long expandableListPosition = ((ExpandableListView) GroupAllMissionFragment.this.f51546i.getRefreshableView()).getExpandableListPosition(position);
            int packedPositionType = ExpandableListView.getPackedPositionType(expandableListPosition);
            if (packedPositionType == 0) {
                ExpandableListView.getPackedPositionGroup(expandableListPosition);
                GroupAllMissionFragment.this.m57329L9();
                return false;
            }
            if (packedPositionType != 1) {
                return false;
            }
            ExpandableListView.getPackedPositionGroup(expandableListPosition);
            ExpandableListView.getPackedPositionChild(expandableListPosition);
            GroupAllMissionFragment.this.m57328K9(((ExpandableListView) GroupAllMissionFragment.this.f51546i.getRefreshableView()).getItemAtPosition(((ExpandableListView) GroupAllMissionFragment.this.f51546i.getRefreshableView()).getFirstVisiblePosition()));
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupAllMissionFragment$d */
    public class DialogInterfaceOnClickListenerC14835d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f51557a;

        /* renamed from: b */
        public final /* synthetic */ int f51558b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f51559c;

        public DialogInterfaceOnClickListenerC14835d(final int val$groupPositon, final int val$childPosition, final Attachment val$attachment) {
            this.f51557a = val$groupPositon;
            this.f51558b = val$childPosition;
            this.f51559c = val$attachment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupAllMissionFragment.this.m57327J9(this.f51557a, this.f51558b, this.f51559c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupAllMissionFragment$e */
    public class C14836e implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public int f51561a;

        /* renamed from: b */
        public int f51562b;

        public C14836e(int groupPositon, int childPosition) {
            this.f51561a = groupPositon;
            this.f51562b = childPosition;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            GroupAllMissionFragment.this.getLoaderManager().destroyLoader(loader.getId());
            if (data.getStatus() == 1) {
                ((MissionListData) GroupAllMissionFragment.this.f51549l.get(this.f51561a)).getMissionList().remove(this.f51562b);
                GroupAllMissionFragment.this.f51550m.notifyDataSetChanged();
                GroupAllMissionFragment.this.m57335T9();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(GroupAllMissionFragment.this.f20928d, args);
            dataLoader.setOnCompleteListener(new C14838g(GroupAllMissionFragment.this, null));
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupAllMissionFragment$f */
    public class C14837f implements LoaderManager.LoaderCallbacks<Result> {
        public C14837f() {
        }

        public /* synthetic */ C14837f(GroupAllMissionFragment groupAllMissionFragment, ViewOnClickListenerC14832a viewOnClickListenerC14832a) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            GroupAllMissionFragment.this.getLoaderManager().destroyLoader(loader.getId());
            GroupAllMissionFragment.this.f51547j.setVisibility(8);
            GroupAllMissionFragment.this.f51548k.setVisibility(8);
            if (data.getStatus() != 1) {
                GroupAllMissionFragment.this.f51548k.setVisibility(0);
                return;
            }
            List list = (List) data.getData();
            GroupAllMissionFragment.this.f51549l.clear();
            GroupAllMissionFragment.this.f51549l.addAll(list);
            if (GroupAllMissionFragment.this.f51549l != null) {
                for (int i11 = 0; i11 < GroupAllMissionFragment.this.f51549l.size(); i11++) {
                    ((ExpandableListView) GroupAllMissionFragment.this.f51546i.getRefreshableView()).expandGroup(i11);
                }
                GroupAllMissionFragment.this.f51550m.notifyDataSetChanged();
                GroupAllMissionFragment.this.m57335T9();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(GroupAllMissionFragment.this.f20928d, args);
            dataLoader.setOnCompleteListener(new C14839h(GroupAllMissionFragment.this, null));
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupAllMissionFragment$g */
    public class C14838g implements DataLoader.OnCompleteListener {
        public C14838g() {
        }

        public /* synthetic */ C14838g(GroupAllMissionFragment groupAllMissionFragment, ViewOnClickListenerC14832a viewOnClickListenerC14832a) {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupAllMissionFragment$h */
    public class C14839h implements DataLoader.OnCompleteListener {
        public C14839h() {
        }

        public /* synthetic */ C14839h(GroupAllMissionFragment groupAllMissionFragment, ViewOnClickListenerC14832a viewOnClickListenerC14832a) {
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
                    List listM57326I9 = GroupAllMissionFragment.this.m57326I9(arrayList, arrayList2);
                    result.setStatus(iOptInt);
                    result.setData(listM57326I9);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public List<MissionListData> m57326I9(List<Attachment> list, List<MissionGroup> taskList) {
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
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J9 */
    public void m57327J9(int groupPositon, int childPosition, Attachment attachment) {
        ((SlideExpandableListView) this.f51546i.getRefreshableView()).m107161m();
        getLoaderManager().destroyLoader(33042);
        Bundle bundle = new Bundle();
        if (attachment.getAttachmentType() == 15) {
            bundle.putString("apiUrl", String.format(C40492a.m164688N0(), attachment.getAtt_chat_course().getAid(), 1));
            getLoaderManager().initLoader(33042, bundle, new C14836e(groupPositon, childPosition));
        }
    }

    /* renamed from: N9 */
    private int m57330N9(Object object) {
        Attachment attachment;
        MissionGroup missionGroup = null;
        if (object instanceof MissionGroup) {
            missionGroup = (MissionGroup) object;
            attachment = null;
        } else {
            attachment = object instanceof Attachment ? (Attachment) object : null;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f51549l.size() && (missionGroup == null || missionGroup != this.f51549l.get(i12).getMissionGroup()); i12++) {
            i11++;
            List<Attachment> missionList = this.f51549l.get(i12).getMissionList();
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

    /* renamed from: O9 */
    private Intent m57331O9(int mode, int position, MissionGroup missionGroup) {
        Bundle bundle = new Bundle();
        bundle.putInt("editMode", mode);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f51545h);
        bundle.putInt("position", position);
        bundle.putInt("status", 0);
        bundle.putInt("type", 1);
        bundle.putParcelable("group", missionGroup);
        Intent intent = new Intent(getActivity(), (Class<?>) EditMissionActivity.class);
        intent.putExtras(bundle);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: P9 */
    private void m57332P9(MissionGroup missionGroup, Attachment attachment) {
        ((SlideExpandableListView) this.f51546i.getRefreshableView()).m107161m();
        C12265d.m47318b().m47322e("data", this.f51549l);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        C12265d.m47318b().m47322e("attachments", arrayList);
        getActivity().startActivity(m57331O9(3, 0, missionGroup));
    }

    /* renamed from: Q9 */
    public static GroupAllMissionFragment m57333Q9(Bundle args) {
        GroupAllMissionFragment groupAllMissionFragment = new GroupAllMissionFragment();
        groupAllMissionFragment.setArguments(args);
        return groupAllMissionFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m57335T9() {
        if (this.f51549l.isEmpty()) {
            this.f51551n.setVisibility(0);
        } else {
            this.f51551n.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initView(View view) {
        PullToRefreshExpandableListView pullToRefreshExpandableListView = (PullToRefreshExpandableListView) view.findViewById(C8207R.id.lvMission);
        this.f51546i = pullToRefreshExpandableListView;
        ((ExpandableListView) pullToRefreshExpandableListView.getRefreshableView()).setGroupIndicator(null);
        C15933u0 c15933u0 = new C15933u0(this.f51549l, this.f51544g, 3);
        this.f51550m = c15933u0;
        c15933u0.m61559e(this);
        ((ExpandableListView) this.f51546i.getRefreshableView()).setOnItemLongClickListener(this.f51553p);
        ((ExpandableListView) this.f51546i.getRefreshableView()).setOnChildClickListener(this.f51552o);
        ((ExpandableListView) this.f51546i.getRefreshableView()).setAdapter(this.f51550m);
        this.f51546i.setMode(PullToRefreshBase.Mode.DISABLED);
        ((SlideExpandableListView) this.f51546i.getRefreshableView()).m107153e(SlideExpandableListView.f100562p);
        View viewFindViewById = view.findViewById(C8207R.id.viewLoading);
        this.f51547j = viewFindViewById;
        viewFindViewById.setVisibility(0);
        View viewFindViewById2 = view.findViewById(C8207R.id.viewReload);
        this.f51548k = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC14832a());
        this.f51551n = (TextView) view.findViewById(C8207R.id.showEmpty);
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: D1 */
    public void mo57341D1(final int groupPositon, final int childPosition, final Attachment attachment) {
        CustomerDialog customerDialog = new CustomerDialog(this.f51544g);
        customerDialog.m24858C("确定删除此任务？").m24867L(C25727R.string.dialog_confirm_button, new DialogInterfaceOnClickListenerC14835d(groupPositon, childPosition, attachment)).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: S1 */
    public boolean mo57345S1(Attachment attachment) {
        m57328K9(((ExpandableListView) this.f51546i.getRefreshableView()).getItemAtPosition(((ExpandableListView) this.f51546i.getRefreshableView()).getFirstVisiblePosition()));
        return true;
    }

    /* renamed from: S9 */
    public final void m57346S9(AttChatCourse attChatCourse) {
        Intent intent = new Intent(getActivity(), (Class<?>) EditorForTaskFragment.class);
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 1);
        bundle.putInt("from", 0);
        bundle.putString("aid", attChatCourse.getAid() + "");
        intent.putExtras(bundle);
        m24552r9(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m57328K9(Object object) {
        C12265d.m47318b().m47322e("data", this.f51549l);
        getActivity().startActivity(m57331O9(0, m57330N9(object), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m57329L9() {
        C12265d.m47318b().m47322e("data", this.f51549l);
        getActivity().startActivity(m57331O9(0, 0, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m57334R9(Attachment attachment) {
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course.getActiveType() == 35) {
                m57346S9(att_chat_course);
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(att_chat_course.getUrl());
            webViewerParams.setUseClientTool(2);
            Intent intent = new Intent(this.f51544g, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivity(intent);
        }
    }

    /* renamed from: M9 */
    public void m57343M9() {
        getLoaderManager().destroyLoader(33041);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", String.format(C40492a.m164692O0(), this.f51545h.getId(), AccountManager.m97946E().m97969F().getPuid(), "", 0, 0, 0));
        getLoaderManager().initLoader(33041, bundle, new C14837f(this, null));
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: O0 */
    public void mo57344O0(MissionGroup missionGroup, Attachment attachment) {
        m57332P9(missionGroup, attachment);
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: X1 */
    public void mo57347X1(Attachment attachment) {
        m57334R9(attachment);
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f51544g = activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        this.f51545h = (Group) getArguments().getParcelable(CreateTopicActivityNew.f51311b1);
        View viewInflate = inflater.inflate(C8207R.layout.group_mission_list, container, false);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m57343M9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: K1 */
    public void mo57342K1(Attachment attachment) {
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: o0 */
    public void mo57348o0(Attachment attachment) {
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: v0 */
    public void mo57349v0(int groupPosition, int childPosition, Attachment attachment) {
    }
}
