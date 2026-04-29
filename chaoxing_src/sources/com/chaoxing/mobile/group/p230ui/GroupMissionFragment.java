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
import bf.C2970w;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.chat.manager.C8722h0;
import com.chaoxing.mobile.editor.EditorForTaskFragment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.p229ui.EditMissionActivity;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.C15933u0;
import com.chaoxing.mobile.live.C16622e;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.live.LiveException;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.rklive.C21727k1;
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
import com.umeng.analytics.AnalyticsConfig;
import hk.C33668q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ne.C37914j;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1017vh.C40753p;
import p1063wv.C41243d;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupMissionFragment extends DefaultFragment implements C15933u0.h {

    /* renamed from: t */
    public static final int f52051t = 33041;

    /* renamed from: u */
    public static final int f52052u = 33042;

    /* renamed from: v */
    public static final int f52053v = 33043;

    /* renamed from: w */
    public static final int f52054w = 37136;

    /* renamed from: x */
    public static final int f52055x = 37137;

    /* renamed from: g */
    public Context f52056g;

    /* renamed from: h */
    public int f52057h;

    /* renamed from: i */
    public Group f52058i;

    /* renamed from: j */
    public PullToRefreshExpandableListView f52059j;

    /* renamed from: k */
    public View f52060k;

    /* renamed from: l */
    public View f52061l;

    /* renamed from: n */
    public C15933u0 f52063n;

    /* renamed from: o */
    public Attachment f52064o;

    /* renamed from: p */
    public TextView f52065p;

    /* renamed from: m */
    public ArrayList<MissionListData> f52062m = new ArrayList<>();

    /* renamed from: q */
    public ExpandableListView.OnChildClickListener f52066q = new C14918b();

    /* renamed from: r */
    public AdapterView.OnItemLongClickListener f52067r = new C14919c();

    /* renamed from: s */
    public PullToRefreshBase.InterfaceC25858h f52068s = new C14920d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$a */
    public class ViewOnClickListenerC14917a implements View.OnClickListener {
        public ViewOnClickListenerC14917a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupMissionFragment.this.m57852V9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$b */
    public class C14918b implements ExpandableListView.OnChildClickListener {
        public C14918b() {
        }

        @Override // android.widget.ExpandableListView.OnChildClickListener
        public boolean onChildClick(ExpandableListView parent, View v11, int groupPosition, int childPosition, long id2) {
            if (CommonUtils.isFastClick()) {
                return false;
            }
            GroupMissionFragment.this.m57843X9((Attachment) GroupMissionFragment.this.f52063n.getChild(groupPosition, childPosition));
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$c */
    public class C14919c implements AdapterView.OnItemLongClickListener {
        public C14919c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            long expandableListPosition = ((ExpandableListView) GroupMissionFragment.this.f52059j.getRefreshableView()).getExpandableListPosition(position);
            int packedPositionType = ExpandableListView.getPackedPositionType(expandableListPosition);
            if (packedPositionType == 0) {
                ExpandableListView.getPackedPositionGroup(expandableListPosition);
                GroupMissionFragment.this.m57838R9();
                return false;
            }
            if (packedPositionType != 1) {
                return false;
            }
            ExpandableListView.getPackedPositionGroup(expandableListPosition);
            ExpandableListView.getPackedPositionChild(expandableListPosition);
            if (GroupMissionFragment.this.f52057h != 0) {
                return false;
            }
            GroupMissionFragment.this.m57837Q9(((ExpandableListView) GroupMissionFragment.this.f52059j.getRefreshableView()).getItemAtPosition(((ExpandableListView) GroupMissionFragment.this.f52059j.getRefreshableView()).getFirstVisiblePosition()));
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$d */
    public class C14920d implements PullToRefreshBase.InterfaceC25858h {
        public C14920d() {
        }

        @Override // com.fanzhou.refresh.PullToRefreshBase.InterfaceC25858h
        /* renamed from: a */
        public void mo48316a(PullToRefreshBase refreshView) {
            if (GroupMissionFragment.this.getActivity() instanceof GroupMissionActivity) {
                ((GroupMissionActivity) GroupMissionFragment.this.getActivity()).m57818W5(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$e */
    public class DialogInterfaceOnClickListenerC14921e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14921e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$f */
    public class DialogInterfaceOnClickListenerC14922f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14922f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$g */
    public class DialogInterfaceOnClickListenerC14923g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f52075a;

        /* renamed from: b */
        public final /* synthetic */ int f52076b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f52077c;

        public DialogInterfaceOnClickListenerC14923g(final int val$groupPositon, final int val$childPosition, final Attachment val$attachment) {
            this.f52075a = val$groupPositon;
            this.f52076b = val$childPosition;
            this.f52077c = val$attachment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupMissionFragment.this.m57836P9(this.f52075a, this.f52076b, this.f52077c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$h */
    public class DialogInterfaceOnClickListenerC14924h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f52079a;

        public DialogInterfaceOnClickListenerC14924h(final Attachment val$attachment) {
            this.f52079a = val$attachment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupMissionFragment.this.m57834N9(this.f52079a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$i */
    public class C14925i implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f52081a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$i$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        public C14925i(HashMap<String, String> fields) {
            this.f52081a = fields;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            GroupMissionFragment.this.getLoaderManager().destroyLoader(loader.getId());
            if (data.getStatus() != 1) {
                C6518a.m23606k(GroupMissionFragment.this.f52056g, data.getMessage()).m23623s();
                return;
            }
            EventBus.getDefault().post(new C40753p());
            ((GroupMissionActivity) GroupMissionFragment.this.getActivity()).m57819a6(GroupMissionFragment.this.f52057h);
            if (GroupMissionFragment.this.f52057h == 0) {
                if (GroupMissionFragment.this.m57846aa()) {
                    GroupMissionFragment.this.m57852V9();
                    ((GroupMissionActivity) GroupMissionFragment.this.getActivity()).m57819a6(1);
                }
                new C8722h0(GroupMissionFragment.this.f52056g);
                AttChatCourse att_chat_course = GroupMissionFragment.this.f52064o.getAtt_chat_course();
                ArrayList arrayList = new ArrayList();
                if (att_chat_course.getActiveType() == 27) {
                    String str = (String) data.getData();
                    WebViewerParams webViewerParams = new WebViewerParams();
                    webViewerParams.setUrl(str);
                    webViewerParams.setUseClientTool(1);
                    webViewerParams.setToolbarType(2);
                    Intent intent = new Intent(GroupMissionFragment.this.f52056g, (Class<?>) WebAppViewerActivity.class);
                    intent.putExtra("webViewerParams", webViewerParams);
                    GroupMissionFragment.this.startActivity(intent);
                } else {
                    if (att_chat_course.getActiveType() == 17) {
                        att_chat_course.setDescription((HashMap) C41243d.m166798a().m107935r((String) data.getData(), HashMap.class));
                    } else if (att_chat_course.getActiveType() == 5 || att_chat_course.getActiveType() == 31) {
                        att_chat_course.setSubTitle(att_chat_course.getSubTitle());
                    } else {
                        String subTitle = att_chat_course.getSubTitle();
                        if (C26117w.m106865q(subTitle)) {
                            subTitle = subTitle + data.getData();
                        }
                        att_chat_course.setSubTitle(subTitle);
                    }
                    try {
                        if (new JSONObject(att_chat_course.getExtraInfo()).optInt("ifSendMessage") == 1) {
                            GroupMissionFragment.this.f52064o.setAtt_chat_course(att_chat_course);
                            arrayList.add(GroupMissionFragment.this.f52064o);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
                if (att_chat_course.getActiveType() == 17) {
                    if (!C16689r1.m64771c()) {
                        try {
                            LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject((String) data.getData()).toString(), LiveParams.class);
                            if (liveParams != null) {
                                if (liveParams.getIsYunShi() == 1) {
                                    C21727k1.m86033i(GroupMissionFragment.this.f52056g, liveParams, att_chat_course.getSubTitle());
                                } else {
                                    C16651j3.m64722p(GroupMissionFragment.this.f52056g, (String) data.getData(), att_chat_course.getSubTitle());
                                }
                            }
                            return;
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            return;
                        }
                    }
                    if (C16689r1.m64770b() != 1) {
                        C16689r1.m64774f(GroupMissionFragment.this.f52056g);
                        return;
                    }
                    LiveParams liveParams2 = (LiveParams) att_chat_course.getLiveParams(LiveParams.class);
                    if (liveParams2 == null) {
                        return;
                    }
                    if (liveParams2.equals(C16622e.m64612a().m64616c().getLiveParams())) {
                        CustomerDialog customerDialog = new CustomerDialog(GroupMissionFragment.this.getContext());
                        customerDialog.m24879v("此直播正在观看").m24869N(C7649b.f24733I, new a());
                        customerDialog.show();
                    } else {
                        try {
                            C16622e.m64612a().m64616c().m63987C(liveParams2, att_chat_course.getSubTitle());
                        } catch (LiveException e13) {
                            C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e13);
                        }
                    }
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            args.putSerializable("fieldsMap", this.f52081a);
            DataLoader dataLoader = new DataLoader(GroupMissionFragment.this.f52056g, args);
            dataLoader.setOnCompleteListener(new C14926j(GroupMissionFragment.this, null));
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$j */
    public class C14926j implements DataLoader.OnCompleteListener {
        public C14926j() {
        }

        public /* synthetic */ C14926j(GroupMissionFragment groupMissionFragment, ViewOnClickListenerC14917a viewOnClickListenerC14917a) {
            this();
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            String rawData = result.getRawData();
            if (!C26117w.m106867s(rawData)) {
                try {
                    AttChatCourse att_chat_course = GroupMissionFragment.this.f52064o.getAtt_chat_course();
                    JSONObject jSONObject = new JSONObject(rawData);
                    int iOptInt = jSONObject.optInt("status");
                    String strOptString = jSONObject.optString("messages");
                    String strOptString2 = jSONObject.optString(AnalyticsConfig.RTD_START_TIME);
                    result.setStatus(iOptInt);
                    result.setMessage(strOptString);
                    if (att_chat_course.getActiveType() == 17) {
                        result.setData(jSONObject.optJSONObject("description").toString());
                        return;
                    }
                    if (att_chat_course.getActiveType() != 5 && att_chat_course.getActiveType() != 31) {
                        if (att_chat_course.getActiveType() == 27) {
                            result.setData(jSONObject.optString("jurl"));
                            return;
                        } else {
                            result.setData(strOptString2);
                            return;
                        }
                    }
                    result.setData(C37914j.m156010b(jSONObject.optJSONObject("infos")));
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$k */
    public class C14927k implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public int f52085a;

        /* renamed from: b */
        public int f52086b;

        public C14927k(int groupPositon, int childPosition) {
            this.f52085a = groupPositon;
            this.f52086b = childPosition;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            GroupMissionFragment.this.getLoaderManager().destroyLoader(loader.getId());
            if (data.getStatus() == 1) {
                if (GroupMissionFragment.this.f52057h == 1 || GroupMissionFragment.this.f52057h == 2) {
                    EventBus.getDefault().post(new C40753p());
                }
                ((MissionListData) GroupMissionFragment.this.f52062m.get(this.f52085a)).getMissionList().remove(this.f52086b);
                GroupMissionFragment.this.f52063n.notifyDataSetChanged();
                GroupMissionFragment.this.m57845Z9();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(GroupMissionFragment.this.f20928d, args);
            dataLoader.setOnCompleteListener(new C14929m(GroupMissionFragment.this, null));
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$l */
    public class C14928l implements LoaderManager.LoaderCallbacks<Result> {
        public C14928l() {
        }

        public /* synthetic */ C14928l(GroupMissionFragment groupMissionFragment, ViewOnClickListenerC14917a viewOnClickListenerC14917a) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            GroupMissionFragment.this.f52059j.mo105658j();
            GroupMissionFragment.this.getLoaderManager().destroyLoader(loader.getId());
            GroupMissionFragment.this.f52060k.setVisibility(8);
            GroupMissionFragment.this.f52061l.setVisibility(8);
            if (data.getStatus() != 1) {
                GroupMissionFragment.this.f52061l.setVisibility(0);
                return;
            }
            List list = (List) data.getData();
            GroupMissionFragment.this.f52062m.clear();
            GroupMissionFragment.this.f52062m.addAll(list);
            if (GroupMissionFragment.this.f52062m != null) {
                for (int i11 = 0; i11 < GroupMissionFragment.this.f52062m.size(); i11++) {
                    ((ExpandableListView) GroupMissionFragment.this.f52059j.getRefreshableView()).expandGroup(i11);
                }
                GroupMissionFragment.this.m57845Z9();
                GroupMissionFragment.this.f52063n.notifyDataSetChanged();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(GroupMissionFragment.this.f52056g, args);
            dataLoader.setOnCompleteListener(new C14930n(GroupMissionFragment.this, null));
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$m */
    public class C14929m implements DataLoader.OnCompleteListener {
        public C14929m() {
        }

        public /* synthetic */ C14929m(GroupMissionFragment groupMissionFragment, ViewOnClickListenerC14917a viewOnClickListenerC14917a) {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionFragment$n */
    public class C14930n implements DataLoader.OnCompleteListener {
        public C14930n() {
        }

        public /* synthetic */ C14930n(GroupMissionFragment groupMissionFragment, ViewOnClickListenerC14917a viewOnClickListenerC14917a) {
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
                    List listM57833M9 = GroupMissionFragment.this.m57833M9(arrayList, arrayList2);
                    result.setStatus(iOptInt);
                    result.setData(listM57833M9);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public List<MissionListData> m57833M9(List<Attachment> list, List<MissionGroup> taskList) {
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
    /* renamed from: P9 */
    public void m57836P9(int groupPositon, int childPosition, Attachment attachment) {
        ((SlideExpandableListView) this.f52059j.getRefreshableView()).m107161m();
        getLoaderManager().destroyLoader(33042);
        Bundle bundle = new Bundle();
        if (attachment.getAttachmentType() == 15) {
            bundle.putString("apiUrl", String.format(C40492a.m164688N0(), attachment.getAtt_chat_course().getAid(), 1));
            getLoaderManager().initLoader(33042, bundle, new C14927k(groupPositon, childPosition));
        }
    }

    /* renamed from: S9 */
    public static GroupMissionFragment m57839S9(Bundle bundle) {
        GroupMissionFragment groupMissionFragment = new GroupMissionFragment();
        groupMissionFragment.setArguments(bundle);
        return groupMissionFragment;
    }

    /* renamed from: T9 */
    private int m57840T9(Object object) {
        Attachment attachment;
        MissionGroup missionGroup = null;
        if (object instanceof MissionGroup) {
            missionGroup = (MissionGroup) object;
            attachment = null;
        } else {
            attachment = object instanceof Attachment ? (Attachment) object : null;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f52062m.size() && (missionGroup == null || missionGroup != this.f52062m.get(i12).getMissionGroup()); i12++) {
            i11++;
            List<Attachment> missionList = this.f52062m.get(i12).getMissionList();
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

    /* renamed from: U9 */
    private Intent m57841U9(int mode, int position, MissionGroup missionGroup) {
        Bundle bundle = new Bundle();
        bundle.putInt("editMode", mode);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f52058i);
        bundle.putInt("position", position);
        bundle.putInt("status", 0);
        bundle.putParcelable("group", missionGroup);
        bundle.putInt("type", 1);
        Intent intent = new Intent(getActivity(), (Class<?>) EditMissionActivity.class);
        intent.putExtras(bundle);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: W9 */
    private void m57842W9(MissionGroup missionGroup, Attachment attachment) {
        ((SlideExpandableListView) this.f52059j.getRefreshableView()).m107161m();
        C12265d.m47318b().m47322e("data", this.f52062m);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        C12265d.m47318b().m47322e("attachments", arrayList);
        startActivityForResult(m57841U9(3, 0, missionGroup), f52054w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m57843X9(Attachment attachment) {
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            int iOptInt = 0;
            if (att_chat_course.getActiveType() == 35 && this.f52057h == 0) {
                m57844Y9(att_chat_course, 0);
                return;
            }
            if (att_chat_course.getActiveType() != 17 || this.f52057h == 0) {
                if (att_chat_course.getActiveType() == 5 && this.f52057h != 0) {
                    try {
                        String extraInfo = att_chat_course.getExtraInfo();
                        if (C26117w.m106865q(extraInfo)) {
                            return;
                        }
                        JSONObject jSONObject = new JSONObject(extraInfo);
                        String strOptString = jSONObject.optString("topicId");
                        String strOptString2 = jSONObject.optString("groupId");
                        if (C26117w.m106867s(strOptString) && C26117w.m106867s(strOptString2)) {
                            C6518a.m23606k(getActivity(), "小组id不能为空").m23623s();
                            return;
                        } else {
                            TopicBodyFragment.m59469zd(getActivity(), strOptString2, "", "", Integer.valueOf(strOptString).intValue());
                            return;
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                if (att_chat_course.getActiveType() != 34) {
                    WebViewerParams webViewerParams = new WebViewerParams();
                    webViewerParams.setUrl(att_chat_course.getUrl());
                    webViewerParams.setUseClientTool(2);
                    Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
                    intent.putExtra("webViewerParams", webViewerParams);
                    startActivity(intent);
                    return;
                }
                String extraInfo2 = att_chat_course.getExtraInfo();
                if (C26117w.m106865q(extraInfo2)) {
                    return;
                }
                try {
                    int iOptInt2 = new JSONObject(extraInfo2).optInt(C33668q.f128738h);
                    if (iOptInt2 != 0) {
                        Intent intent2 = new Intent(getActivity(), (Class<?>) NoticeBodyActivity.class);
                        Bundle bundle = new Bundle();
                        bundle.putInt(C33668q.f128738h, iOptInt2);
                        intent2.putExtras(bundle);
                        getActivity().startActivity(intent2);
                        return;
                    }
                    return;
                } catch (JSONException e12) {
                    e12.printStackTrace();
                    return;
                }
            }
            try {
                iOptInt = new JSONObject(att_chat_course.getExtraInfo()).optInt("status");
            } catch (JSONException e13) {
                e13.printStackTrace();
            }
            String strM107913D = C41243d.m166798a().m107913D(att_chat_course.getDescription());
            if (iOptInt != 1 && iOptInt != 3) {
                if (att_chat_course.getIfReview() == 1) {
                    CustomerDialog customerDialog = new CustomerDialog(getActivity());
                    customerDialog.m24879v("此直播不支持回看").m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC14922f());
                    customerDialog.show();
                    return;
                } else {
                    if (C16689r1.m64771c()) {
                        C16689r1.m64774f(this.f52056g);
                        return;
                    }
                    try {
                        LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(strM107913D).toString(), LiveParams.class);
                        if (liveParams != null) {
                            if (liveParams.getIsYunShi() == 1) {
                                C21727k1.m86033i(this.f52056g, liveParams, att_chat_course.getSubTitle());
                            } else {
                                C16651j3.m64717k(this.f52056g, strM107913D, att_chat_course.getSubTitle());
                            }
                        }
                        return;
                    } catch (Exception e14) {
                        e14.printStackTrace();
                        return;
                    }
                }
            }
            if (!C16689r1.m64771c()) {
                try {
                    LiveParams liveParams2 = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(strM107913D).toString(), LiveParams.class);
                    if (liveParams2 != null) {
                        if (liveParams2.getIsYunShi() == 1) {
                            C21727k1.m86033i(this.f52056g, liveParams2, att_chat_course.getSubTitle());
                        } else {
                            C16651j3.m64722p(this.f52056g, strM107913D, att_chat_course.getSubTitle());
                        }
                    }
                    return;
                } catch (Exception e15) {
                    e15.printStackTrace();
                    return;
                }
            }
            if (C16689r1.m64770b() != 1) {
                C16689r1.m64774f(this.f52056g);
                return;
            }
            LiveParams liveParams3 = (LiveParams) att_chat_course.getLiveParams(LiveParams.class);
            if (liveParams3 == null) {
                return;
            }
            if (liveParams3.equals(C16622e.m64612a().m64616c().getLiveParams())) {
                CustomerDialog customerDialog2 = new CustomerDialog(getContext());
                customerDialog2.m24879v("此直播正在观看").m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC14921e());
                customerDialog2.show();
            } else {
                try {
                    C16622e.m64612a().m64616c().m63987C(liveParams3, att_chat_course.getSubTitle());
                } catch (LiveException e16) {
                    C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e16);
                }
            }
        }
    }

    /* renamed from: Y9 */
    private void m57844Y9(AttChatCourse attChatCourse, int from) {
        Intent intent = new Intent(getActivity(), (Class<?>) EditorForTaskFragment.class);
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 1);
        bundle.putInt("from", from);
        bundle.putString("aid", attChatCourse.getAid() + "");
        intent.putExtras(bundle);
        m24552r9(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m57845Z9() {
        if (this.f52062m.isEmpty()) {
            this.f52065p.setVisibility(0);
            return;
        }
        Iterator<MissionListData> it = this.f52062m.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            List<Attachment> missionList = it.next().getMissionList();
            if (missionList != null && missionList.size() > 0) {
                i11++;
            }
        }
        if (i11 > 0) {
            this.f52065p.setVisibility(8);
        } else {
            this.f52065p.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public boolean m57846aa() {
        List<Attachment> missionList = this.f52062m.get(0).getMissionList();
        return missionList != null && missionList.size() == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initView(View view) {
        PullToRefreshExpandableListView pullToRefreshExpandableListView = (PullToRefreshExpandableListView) view.findViewById(C8207R.id.lvMission);
        this.f52059j = pullToRefreshExpandableListView;
        ((ExpandableListView) pullToRefreshExpandableListView.getRefreshableView()).setGroupIndicator(null);
        this.f52059j.setOnRefreshListener(this.f52068s);
        this.f52059j.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        ((ExpandableListView) this.f52059j.getRefreshableView()).setOnItemLongClickListener(this.f52067r);
        ((ExpandableListView) this.f52059j.getRefreshableView()).setOnChildClickListener(this.f52066q);
        this.f52063n = new C15933u0(this.f52062m, this.f52056g, this.f52057h);
        ((SlideExpandableListView) this.f52059j.getRefreshableView()).m107153e(SlideExpandableListView.f100562p);
        this.f52063n.m61559e(this);
        ((ExpandableListView) this.f52059j.getRefreshableView()).setAdapter(this.f52063n);
        View viewFindViewById = view.findViewById(C8207R.id.viewLoading);
        this.f52060k = viewFindViewById;
        viewFindViewById.setVisibility(0);
        View viewFindViewById2 = view.findViewById(C8207R.id.viewReload);
        this.f52061l = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC14917a());
        this.f52065p = (TextView) view.findViewById(C8207R.id.showEmpty);
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: D1 */
    public void mo57341D1(final int groupPositon, final int childPosition, final Attachment attachment) {
        CustomerDialog customerDialog = new CustomerDialog(this.f20928d);
        customerDialog.m24858C("确定删除此活动？").m24867L(C25727R.string.dialog_confirm_button, new DialogInterfaceOnClickListenerC14923g(groupPositon, childPosition, attachment)).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: S1 */
    public boolean mo57345S1(Attachment attachment) {
        if (this.f52057h != 0) {
            return false;
        }
        m57837Q9(((ExpandableListView) this.f52059j.getRefreshableView()).getItemAtPosition(((ExpandableListView) this.f52059j.getRefreshableView()).getFirstVisiblePosition()));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: v0 */
    public void mo57349v0(int groupPosition, int childPosition, Attachment attachment) {
        ((SlideExpandableListView) this.f52059j.getRefreshableView()).m107161m();
        m57835O9(attachment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m57834N9(Attachment attachment) {
        getLoaderManager().destroyLoader(33043);
        Bundle bundle = new Bundle();
        if (attachment.getAttachmentType() == 15) {
            this.f52064o = attachment;
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            HashMap map = new HashMap();
            map.put("aid", att_chat_course.getAid() + "");
            map.put("uid", AccountManager.m97946E().m97969F().getPuid());
            map.put(C2970w.f3128i, AccountManager.m97946E().m97969F().getUid());
            map.put("status", (this.f52057h + 1) + "");
            map.put("jurl", att_chat_course.getUrl());
            map.put("title", att_chat_course.getTitle());
            map.put("circleId", this.f52058i.getId());
            map.put("alogo", att_chat_course.getLogo());
            bundle.putString("apiUrl", C40492a.m164676K0());
            getLoaderManager().initLoader(33043, bundle, new C14925i(map));
        }
    }

    /* renamed from: O9 */
    private void m57835O9(Attachment attachment) {
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course.getActiveType() == 35) {
                m57844Y9(att_chat_course, 2);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m57837Q9(Object object) {
        C12265d.m47318b().m47322e("data", this.f52062m);
        getActivity().startActivity(m57841U9(1, m57840T9(object), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m57838R9() {
        C12265d.m47318b().m47322e("data", this.f52062m);
        startActivityForResult(m57841U9(0, 0, null), 37137);
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: O0 */
    public void mo57344O0(MissionGroup missionGroup, Attachment attachment) {
        m57842W9(missionGroup, attachment);
    }

    /* renamed from: V9 */
    public void m57852V9() {
        getLoaderManager().destroyLoader(33041);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", String.format(C40492a.m164692O0(), this.f52058i.getId(), AccountManager.m97946E().m97969F().getPuid(), Integer.valueOf(this.f52057h), 0, 0, 0));
        getLoaderManager().initLoader(33041, bundle, new C14928l(this, null));
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: X1 */
    public void mo57347X1(Attachment attachment) {
        m57843X9(attachment);
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: o0 */
    public void mo57348o0(final Attachment attachment) {
        String str;
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course.getIshtml() == 1 && this.f52057h == 0) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(att_chat_course.getSendurl());
                webViewerParams.setUseClientTool(1);
                webViewerParams.setToolbarType(2);
                Intent intent = new Intent(this.f52056g, (Class<?>) WebAppViewerActivity.class);
                intent.putExtra("webViewerParams", webViewerParams);
                startActivity(intent);
                return;
            }
            if (this.f52057h == 0) {
                str = "确认开始此活动？\n" + att_chat_course.getTimeLongch();
            } else {
                str = "确认结束此活动？";
            }
            CustomerDialog customerDialog = new CustomerDialog(this.f20928d);
            customerDialog.m24858C(str).m24867L(C25727R.string.dialog_confirm_button, new DialogInterfaceOnClickListenerC14924h(attachment)).m24862G(C25727R.string.dialog_cancel_button, null);
            customerDialog.show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if ((requestCode == 37136 || requestCode == 37137) && resultCode == -1) {
            m57852V9();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f52056g = activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        Bundle arguments = getArguments();
        this.f52058i = (Group) arguments.getParcelable(CreateTopicActivityNew.f51311b1);
        this.f52057h = arguments.getInt("status");
        View viewInflate = inflater.inflate(C8207R.layout.group_mission_list, container, false);
        initView(viewInflate);
        m57852V9();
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

    @Override // com.chaoxing.mobile.group.p230ui.C15933u0.h
    /* renamed from: K1 */
    public void mo57342K1(Attachment attachment) {
    }
}
