package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.common.model.LiveStatus;
import com.chaoxing.fanya.common.model.MoocLiveParams;
import com.chaoxing.fanya.common.model.OpenClassInfo;
import com.chaoxing.fanya.common.model.StudentMission;
import com.chaoxing.fanya.common.model.StudentMissionData;
import com.chaoxing.fanya.common.model.StudentMissionGroup;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.MissionStatusBean;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.live.C16622e;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.live.LiveException;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshListView;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p963tb.C40267b;
import p983ub.C40492a;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseMissionListFragment extends DefaultFragment implements View.OnClickListener, DataLoader.OnCompleteListener {

    /* renamed from: u */
    public static final String f32063u = "type";

    /* renamed from: v */
    public static final String f32064v = "titlebarHeight";

    /* renamed from: w */
    public static final int f32065w = 1;

    /* renamed from: x */
    public static final int f32066x = 2;

    /* renamed from: y */
    public static final int f32067y = 20;

    /* renamed from: z */
    public static final int f32068z = 1;

    /* renamed from: g */
    public Activity f32069g;

    /* renamed from: h */
    public InterfaceC9613g f32070h;

    /* renamed from: j */
    public PullToRefreshListView f32072j;

    /* renamed from: n */
    public C9977v2 f32076n;

    /* renamed from: o */
    public ViewTopicListFooter f32077o;

    /* renamed from: p */
    public View f32078p;

    /* renamed from: q */
    public View f32079q;

    /* renamed from: r */
    public int f32080r;

    /* renamed from: s */
    public C6934g f32081s;

    /* renamed from: t */
    public int f32082t;

    /* renamed from: i */
    public int f32071i = 1;

    /* renamed from: k */
    public int f32073k = 1;

    /* renamed from: l */
    public int f32074l = 0;

    /* renamed from: m */
    public List<MissionStatusBean.MissionItem> f32075m = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseMissionListFragment$a */
    public class C9607a implements PullToRefreshListView.InterfaceC26152c {
        public C9607a() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            CourseMissionListFragment.this.f32073k = 1;
            CourseMissionListFragment.this.m37043U9(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseMissionListFragment$b */
    public class C9608b implements ViewTopicListFooter.InterfaceC15833c {
        public C9608b() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            if (CourseMissionListFragment.this.f32074l > CourseMissionListFragment.this.f32073k) {
                CourseMissionListFragment.m37047x9(CourseMissionListFragment.this);
                CourseMissionListFragment.this.m37043U9(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseMissionListFragment$c */
    public class C9609c implements AbsListView.OnScrollListener {
        public C9609c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && CourseMissionListFragment.this.f32077o.getState() == 0 && CourseMissionListFragment.this.f32077o.m61057f()) {
                CourseMissionListFragment.this.f32077o.m61060i();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseMissionListFragment$d */
    public class C9610d implements AdapterView.OnItemClickListener {
        public C9610d() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            MissionStatusBean.MissionItem missionItem = (MissionStatusBean.MissionItem) CourseMissionListFragment.this.f32075m.get(position - CourseMissionListFragment.this.f32072j.getHeaderViewsCount());
            if (missionItem == null) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            CourseMissionListFragment courseMissionListFragment = CourseMissionListFragment.this;
            courseMissionListFragment.m37058da(position + courseMissionListFragment.f32072j.getHeaderViewsCount(), missionItem);
            if (missionItem.getActiveType() == 5) {
                CourseMissionListFragment.this.m37054Z9(missionItem);
            } else if (missionItem.getActiveType() == 17) {
                CourseMissionListFragment.this.m37051W9(missionItem);
            } else if (missionItem.getActiveType() == 34) {
                CourseMissionListFragment.this.m37053Y9(missionItem);
            } else {
                CourseMissionListFragment.this.m37055aa(missionItem);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseMissionListFragment$e */
    public class C9611e implements Observer<C32518b<MissionStatusBean>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f32087a;

        public C9611e(final boolean val$isClearItems) {
            this.f32087a = val$isClearItems;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<MissionStatusBean> response) {
            if (response.m132376g()) {
                if (!CourseMissionListFragment.this.m24547l9()) {
                    CourseMissionListFragment.this.f32077o.m61058g();
                    if (CourseMissionListFragment.this.f32072j.m107122f()) {
                        CourseMissionListFragment.this.f32072j.m107125i();
                    }
                    MissionStatusBean missionStatusBean = response.f125855c;
                    if (missionStatusBean != null && missionStatusBean.getStatus() == 1) {
                        CourseMissionListFragment.this.m37050Q9(missionStatusBean);
                        if (this.f32087a) {
                            CourseMissionListFragment.this.f32075m.clear();
                        }
                        if (missionStatusBean.getData() != null && !missionStatusBean.getData().isEmpty()) {
                            CourseMissionListFragment.this.f32075m.addAll(missionStatusBean.getData());
                        }
                        if (CourseMissionListFragment.this.f32070h != null) {
                            CourseMissionListFragment.this.f32070h.mo37023s1(missionStatusBean);
                        }
                        if (CourseMissionListFragment.this.f32074l > CourseMissionListFragment.this.f32073k) {
                            CourseMissionListFragment.this.f32077o.m61059h(true, false);
                        } else if (CourseMissionListFragment.this.f32075m == null || CourseMissionListFragment.this.f32075m.size() == 0 || CourseMissionListFragment.this.m37042T9()) {
                            CourseMissionListFragment.this.f32077o.m61059h(false, false);
                        } else {
                            CourseMissionListFragment.this.f32077o.m61059h(false, true);
                        }
                        CourseMissionListFragment.this.f32076n.notifyDataSetChanged();
                        return;
                    }
                    CourseMissionListFragment.this.f32079q.setVisibility(0);
                    C6518a.m23606k(CourseMissionListFragment.this.f32069g, "访问网络出错").m23623s();
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                CourseMissionListFragment.this.f32077o.m61058g();
                if (CourseMissionListFragment.this.f32072j.m107122f()) {
                    CourseMissionListFragment.this.f32072j.m107125i();
                }
                CourseMissionListFragment.this.f32079q.setVisibility(0);
                C6518a.m23606k(CourseMissionListFragment.this.f32069g, "访问网络出错").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseMissionListFragment$f */
    public class C9612f implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public MissionStatusBean.MissionItem f32089a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.CourseMissionListFragment$f$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.CourseMissionListFragment$f$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        public C9612f(MissionStatusBean.MissionItem mission) {
            this.f32089a = mission;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, final Result data) {
            CourseMissionListFragment.this.getLoaderManager().destroyLoader(loader.getId());
            if (data.getStatus() == 1) {
                LiveStatus liveStatus = (LiveStatus) data.getData();
                String strM107913D = C41243d.m166798a().m107913D(this.f32089a.getDescription());
                if (liveStatus.getLivestatus() == 4) {
                    if (liveStatus.getIfreview() == 1) {
                        CustomerDialog customerDialog = new CustomerDialog(CourseMissionListFragment.this.f32069g);
                        customerDialog.m24879v("此直播不支持回看").m24869N(CourseMissionListFragment.this.getString(C8207R.string.comment_ok), new a());
                        customerDialog.show();
                        return;
                    } else if (C16689r1.m64771c()) {
                        C16689r1.m64774f(CourseMissionListFragment.this.f32069g);
                        return;
                    } else {
                        CourseMissionListFragment.this.f32081s.m25679v(CourseMissionListFragment.this.getActivity(), strM107913D, 4, this.f32089a.getNameTwo());
                        return;
                    }
                }
                if (!C16689r1.m64771c()) {
                    CourseMissionListFragment.this.f32081s.m25679v(CourseMissionListFragment.this.getActivity(), strM107913D, liveStatus.getLivestatus(), this.f32089a.getNameTwo());
                    return;
                }
                if (C16689r1.m64770b() != 1) {
                    C16689r1.m64774f(CourseMissionListFragment.this.getContext());
                    return;
                }
                if (TextUtils.isEmpty(strM107913D)) {
                    return;
                }
                LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(strM107913D, LiveParams.class);
                if (liveParams.equals(C16622e.m64612a().m64616c().getLiveParams())) {
                    CustomerDialog customerDialog2 = new CustomerDialog(CourseMissionListFragment.this.getContext());
                    customerDialog2.m24879v("此直播正在观看").m24869N(C7649b.f24733I, new b());
                    customerDialog2.show();
                } else {
                    try {
                        C16622e.m64612a().m64616c().m63987C(liveParams, this.f32089a.getNameTwo());
                    } catch (LiveException e11) {
                        C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
                    }
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(CourseMissionListFragment.this.f32069g, args);
            dataLoader.setOnCompleteListener(CourseMissionListFragment.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseMissionListFragment$g */
    public interface InterfaceC9613g {
        /* renamed from: s1 */
        void mo37023s1(MissionStatusBean bean);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseMissionListFragment$h */
    public class C9614h implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public MissionStatusBean.MissionItem f32093a;

        public C9614h(MissionStatusBean.MissionItem missionItem) {
            this.f32093a = missionItem;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            CourseMissionListFragment.this.getLoaderManager().destroyLoader(loader.getId());
            if (data.getStatus() == 1 && ((OpenClassInfo) data.getData()) == null) {
                CourseMissionListFragment.this.f32081s.m25674q(CourseMissionListFragment.this.f32069g, "", 2, this.f32093a.getUrl());
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(CourseMissionListFragment.this.f32069g, args);
            dataLoader.setOnCompleteListener(CourseMissionListFragment.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public boolean m37042T9() {
        return false;
    }

    /* renamed from: P9 */
    private List<StudentMissionData> m37039P9(List<StudentMission> missions, List<StudentMissionGroup> groups) {
        ArrayList arrayList = new ArrayList();
        if (missions != null && missions.size() > 0) {
            for (StudentMissionGroup studentMissionGroup : groups) {
                StudentMissionData studentMissionData = new StudentMissionData();
                studentMissionData.setGroup(studentMissionGroup);
                ArrayList arrayList2 = new ArrayList();
                for (StudentMission studentMission : missions) {
                    if (studentMissionGroup.getId() == studentMission.getGroupId()) {
                        arrayList2.add(studentMission);
                    }
                }
                studentMissionData.setChildList(arrayList2);
                arrayList.add(studentMissionData);
            }
        }
        return arrayList;
    }

    /* renamed from: S9 */
    private void m37041S9() {
        this.f32079q.setOnClickListener(this);
        this.f32072j.setOnRefreshListener(new C9607a());
        this.f32077o.setTopicListFooterListener(new C9608b());
        this.f32072j.setOnScrollListener(new C9609c());
        this.f32072j.setOnItemClickListener(new C9610d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m37043U9(final boolean isClearItems) {
        ((InterfaceC41629a) C32535s.m132431c(C40267b.f146621k).m160426g(InterfaceC41629a.class)).m168559V(AccountManager.m97946E().m97969F().getPuid(), this.f32071i + "", this.f32073k + "", "20").observe(this, new C9611e(isClearItems));
    }

    /* renamed from: V9 */
    public static CourseMissionListFragment m37044V9(Bundle data) {
        CourseMissionListFragment courseMissionListFragment = new CourseMissionListFragment();
        courseMissionListFragment.setArguments(data);
        return courseMissionListFragment;
    }

    private void initView(View rootView) {
        this.f32078p = m24545j9(C8207R.id.viewLoading2);
        this.f32079q = rootView.findViewById(C8207R.id.viewReload);
        PullToRefreshListView pullToRefreshListView = (PullToRefreshListView) rootView.findViewById(C8207R.id.listView);
        this.f32072j = pullToRefreshListView;
        pullToRefreshListView.mo107119c();
        this.f32072j.m107127k();
        ViewTopicListFooter viewTopicListFooter = new ViewTopicListFooter(getActivity());
        this.f32077o = viewTopicListFooter;
        viewTopicListFooter.m61059h(true, false);
        this.f32077o.m61055d(this.f32069g.getResources().getString(C8207R.string.list_end));
        this.f32072j.addFooterView(this.f32077o);
    }

    /* renamed from: x9 */
    public static /* synthetic */ int m37047x9(CourseMissionListFragment courseMissionListFragment) {
        int i11 = courseMissionListFragment.f32073k;
        courseMissionListFragment.f32073k = i11 + 1;
        return i11;
    }

    /* renamed from: Q9 */
    public final void m37050Q9(MissionStatusBean bean) {
        int underWayCount = this.f32071i == 1 ? bean.getUnderWayCount() : bean.getFinishCount();
        if (underWayCount != 0) {
            if (underWayCount % 20 == 0) {
                this.f32074l = underWayCount / 20;
            } else {
                this.f32074l = (underWayCount / 20) + 1;
            }
        }
    }

    /* renamed from: ba */
    public void m37056ba() {
        this.f32072j.m107127k();
    }

    /* renamed from: ca */
    public void m37057ca(InterfaceC9613g onLoadFinishListener) {
        this.f32070h = onLoadFinishListener;
    }

    /* renamed from: R9 */
    private void m37040R9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.f32071i = arguments.getInt("type", 1);
        this.f32080r = arguments.getInt(f32064v);
        C9977v2 c9977v2 = new C9977v2(getActivity(), this.f32075m);
        this.f32076n = c9977v2;
        this.f32072j.setAdapter((BaseAdapter) c9977v2);
        this.f32081s = C6934g.m25647g();
        m37043U9(true);
    }

    /* renamed from: W9 */
    public final void m37051W9(MissionStatusBean.MissionItem mission) {
        getLoaderManager().destroyLoader(1);
        Bundle bundle = new Bundle();
        MoocLiveParams moocLiveParams = (MoocLiveParams) C41243d.m166798a().m107935r(C41243d.m166798a().m107913D(mission.getDescription()), MoocLiveParams.class);
        bundle.putString("apiUrl", C40492a.m164787j2(moocLiveParams.getStreamName(), moocLiveParams.getVdoid()));
        getLoaderManager().initLoader(1, bundle, new C9612f(mission));
    }

    /* renamed from: X9 */
    public final void m37052X9(MissionStatusBean.MissionItem missionItem) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(missionItem.getExtraInfo());
        } catch (JSONException e11) {
            e11.printStackTrace();
            jSONObject = null;
        }
        String strOptString = jSONObject.optString("chatId");
        getLoaderManager().destroyLoader(this.f32082t);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", String.format(C40492a.m164720V0(), "", strOptString));
        getLoaderManager().initLoader(this.f32082t, bundle, new C9614h(missionItem));
    }

    /* renamed from: Y9 */
    public final void m37053Y9(MissionStatusBean.MissionItem missionItem) {
        String extraInfo = missionItem.getExtraInfo();
        if (!C26117w.m106865q(extraInfo)) {
            this.f32081s.m25682y(this.f32069g, extraInfo);
        }
    }

    /* renamed from: Z9 */
    public final void m37054Z9(MissionStatusBean.MissionItem missionItem) {
        try {
            this.f32081s.m25673p(this.f32069g, "", new JSONObject(missionItem.getExtraInfo()).optString("groupId"), Integer.valueOf(r0.optString("topicId")).intValue());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: aa */
    public final void m37055aa(MissionStatusBean.MissionItem missionItem) {
        this.f32081s.m25674q(this.f32069g, "", 2, missionItem.getUrl());
    }

    /* renamed from: da */
    public final void m37058da(int position, MissionStatusBean.MissionItem missionItem) {
        if (missionItem.getIsLook() == 0) {
            missionItem.setIsLook(1);
            this.f32076n.m38097c(position - this.f32072j.getHeaderViewsCount(), this.f32072j);
        }
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f32069g = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.viewReload) {
            m37043U9(false);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        String rawData = result.getRawData();
        if (!C26117w.m106867s(rawData)) {
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                int iOptInt = jSONObject.optInt("status");
                if (iOptInt == 1) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("activeList");
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("groupList");
                    Gson gsonM166798a = C41243d.m166798a();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        arrayList.add((StudentMission) gsonM166798a.m107935r(jSONArrayOptJSONArray.optJSONObject(i11).toString(), StudentMission.class));
                    }
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                            arrayList2.add((StudentMissionGroup) C41243d.m166798a().m107935r(jSONArrayOptJSONArray2.optJSONObject(i12).toString(), StudentMissionGroup.class));
                        }
                    }
                    List<StudentMissionData> listM37039P9 = m37039P9(arrayList, arrayList2);
                    result.setStatus(iOptInt);
                    result.setData(listM37039P9);
                    return;
                }
                result.setStatus(iOptInt);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_message_mission_list, (ViewGroup) null);
        initView(viewInflate);
        m37040R9();
        m37041S9();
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
