package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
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
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCourseActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.chat.manager.C8722h0;
import com.chaoxing.mobile.editor.EditorForTaskFragment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.p229ui.C13223v;
import com.chaoxing.mobile.group.p230ui.TopicBodyFragment;
import com.chaoxing.mobile.live.C16622e;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.live.LiveException;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.resource.C21097f;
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
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.AnalyticsConfig;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ne.C37914j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassMissionFragment extends BaseFragment implements C13223v.k {

    /* renamed from: A */
    public static final int f42850A = 33045;

    /* renamed from: B */
    public static final int f42851B = 37137;

    /* renamed from: C */
    public static final int f42852C = 37138;

    /* renamed from: D */
    public static final int f42853D = 37139;

    /* renamed from: E */
    public static Set<String> f42854E = new HashSet();

    /* renamed from: x */
    public static final int f42855x = 33042;

    /* renamed from: y */
    public static final int f42856y = 33043;

    /* renamed from: z */
    public static final int f42857z = 33044;

    /* renamed from: i */
    public Context f42862i;

    /* renamed from: j */
    public int f42863j;

    /* renamed from: k */
    public Course f42864k;

    /* renamed from: l */
    public Clazz f42865l;

    /* renamed from: m */
    public PullToRefreshExpandableListView f42866m;

    /* renamed from: n */
    public View f42867n;

    /* renamed from: o */
    public View f42868o;

    /* renamed from: q */
    public C13223v f42870q;

    /* renamed from: r */
    public Attachment f42871r;

    /* renamed from: s */
    public TextView f42872s;

    /* renamed from: u */
    public int f42874u;

    /* renamed from: e */
    public String f42858e = "";

    /* renamed from: f */
    public String f42859f = "";

    /* renamed from: g */
    public String f42860g = "";

    /* renamed from: h */
    public int f42861h = 33041;

    /* renamed from: p */
    public ArrayList<MissionListData> f42869p = new ArrayList<>();

    /* renamed from: t */
    public boolean f42873t = false;

    /* renamed from: v */
    public List<String> f42875v = new ArrayList();

    /* renamed from: w */
    public PullToRefreshBase.InterfaceC25858h f42876w = new C12469c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$a */
    public class C12467a implements AdapterView.OnItemLongClickListener {
        public C12467a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            long expandableListPosition = ((ExpandableListView) ClassMissionFragment.this.f42866m.getRefreshableView()).getExpandableListPosition(position);
            int packedPositionType = ExpandableListView.getPackedPositionType(expandableListPosition);
            if (packedPositionType == 0) {
                ExpandableListView.getPackedPositionGroup(expandableListPosition);
                ClassMissionFragment.this.m48267J9();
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
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$b */
    public class ViewOnClickListenerC12468b implements View.OnClickListener {
        public ViewOnClickListenerC12468b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassMissionFragment.this.m48302S9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$c */
    public class C12469c implements PullToRefreshBase.InterfaceC25858h {
        public C12469c() {
        }

        @Override // com.fanzhou.refresh.PullToRefreshBase.InterfaceC25858h
        /* renamed from: a */
        public void mo48316a(PullToRefreshBase refreshView) {
            if (ClassMissionFragment.this.getActivity() instanceof ClassMissionActivity) {
                ((ClassMissionActivity) ClassMissionFragment.this.getActivity()).m48244E6(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$d */
    public class DialogInterfaceOnClickListenerC12470d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12470d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$e */
    public class DialogInterfaceOnClickListenerC12471e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12471e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$f */
    public class DialogInterfaceOnClickListenerC12472f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f42882a;

        /* renamed from: b */
        public final /* synthetic */ int f42883b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f42884c;

        public DialogInterfaceOnClickListenerC12472f(final int val$groupPositon, final int val$childPosition, final Attachment val$attachment) {
            this.f42882a = val$groupPositon;
            this.f42883b = val$childPosition;
            this.f42884c = val$attachment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassMissionFragment.this.m48291H9(this.f42882a, this.f42883b, this.f42884c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$g */
    public class DialogInterfaceOnClickListenerC12473g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f42886a;

        public DialogInterfaceOnClickListenerC12473g(final Attachment val$attachment) {
            this.f42886a = val$attachment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws UnsupportedEncodingException {
            ClassMissionFragment.this.m48289F9(this.f42886a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$h */
    public class ViewOnClickListenerC12474h implements View.OnClickListener {
        public ViewOnClickListenerC12474h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassMissionFragment.this.m48306W9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$i */
    public class C12475i implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public AttChatCourse f42889a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$i$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        public C12475i(AttChatCourse chatCourse) {
            this.f42889a = chatCourse;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            ClassMissionFragment.this.getLoaderManager().destroyLoader(loader.getId());
            if (data.getStatus() != 1) {
                C6518a.m23606k(ClassMissionFragment.this.f42862i, data.getMessage()).m23623s();
                if (ClassMissionFragment.f42854E.contains(this.f42889a.getAid())) {
                    ClassMissionFragment.f42854E.remove(this.f42889a.getAid());
                    return;
                }
                return;
            }
            ClassMissionFragment.this.m48302S9();
            ((ClassMissionActivity) ClassMissionFragment.this.getActivity()).m48247S6(ClassMissionFragment.this.f42863j, true);
            if (ClassMissionFragment.this.f42863j == 0) {
                if (ClassMissionFragment.this.m48312ca()) {
                    ClassMissionFragment.this.m48302S9();
                    ((ClassMissionActivity) ClassMissionFragment.this.getActivity()).m48247S6(1, true);
                }
                try {
                    C8722h0 c8722h0 = new C8722h0(ClassMissionFragment.this.f42862i);
                    String str = ClassMissionFragment.this.f42865l.chatid;
                    AttChatCourse att_chat_course = ClassMissionFragment.this.f42871r.getAtt_chat_course();
                    String extraInfo = att_chat_course.getExtraInfo();
                    ArrayList arrayList = new ArrayList();
                    int iOptInt = new JSONObject(extraInfo).optInt("ifSendMessage");
                    if (att_chat_course.getActiveType() == 27) {
                        String str2 = (String) data.getData();
                        WebViewerParams webViewerParams = new WebViewerParams();
                        webViewerParams.setUrl(str2);
                        webViewerParams.setUseClientTool(1);
                        webViewerParams.setToolbarType(2);
                        Intent intent = new Intent(ClassMissionFragment.this.f42862i, (Class<?>) WebAppViewerActivity.class);
                        intent.putExtra("webViewerParams", webViewerParams);
                        ClassMissionFragment.this.startActivity(intent);
                    } else if (att_chat_course.getActiveType() == 5 || att_chat_course.getActiveType() == 31) {
                        arrayList.add((Attachment) data.getData());
                    } else if (att_chat_course.getActiveType() == 17) {
                        att_chat_course.setDescription((HashMap) C41243d.m166798a().m107935r((String) data.getData(), HashMap.class));
                        ClassMissionFragment.this.f42871r.setAtt_chat_course(att_chat_course);
                        arrayList.add(ClassMissionFragment.this.f42871r);
                    } else {
                        String subTitle = att_chat_course.getSubTitle();
                        if (!C26117w.m106865q(subTitle)) {
                            att_chat_course.setTitle(subTitle);
                        }
                        String str3 = (String) data.getData();
                        if (C26117w.m106865q(str3)) {
                            att_chat_course.setSubTitle("");
                        } else {
                            att_chat_course.setSubTitle(str3);
                        }
                        ClassMissionFragment.this.f42871r.setAtt_chat_course(att_chat_course);
                        arrayList.add(ClassMissionFragment.this.f42871r);
                    }
                    if (iOptInt == 1) {
                        c8722h0.m33446g(str, true, arrayList);
                    }
                    if (att_chat_course.getActiveType() == 17) {
                        if (!C16689r1.m64771c()) {
                            try {
                                LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject((String) data.getData()).toString(), LiveParams.class);
                                if (liveParams == null) {
                                    return;
                                }
                                if (liveParams.getIsYunShi() == 1) {
                                    C21727k1.m86033i(ClassMissionFragment.this.f42862i, liveParams, att_chat_course.getSubTitle());
                                } else {
                                    C16651j3.m64722p(ClassMissionFragment.this.f42862i, (String) data.getData(), att_chat_course.getSubTitle());
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        } else if (C16689r1.m64770b() == 1) {
                            LiveParams liveParams2 = (LiveParams) att_chat_course.getLiveParams(LiveParams.class);
                            if (liveParams2 == null) {
                                return;
                            }
                            if (liveParams2.equals(C16622e.m64612a().m64616c().getLiveParams())) {
                                CustomerDialog customerDialog = new CustomerDialog(ClassMissionFragment.this.getContext());
                                customerDialog.m24879v("此直播正在观看").m24869N(C7649b.f24733I, new a());
                                customerDialog.show();
                                return;
                            } else {
                                try {
                                    C16622e.m64612a().m64616c().m63987C(liveParams2, att_chat_course.getSubTitle());
                                } catch (LiveException e12) {
                                    C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e12);
                                }
                            }
                        } else {
                            C16689r1.m64774f(ClassMissionFragment.this.f42862i);
                        }
                    }
                    JSONObject jSONObject = new JSONObject(data.getRawData());
                    if (jSONObject.optInt("type") == 1) {
                        String strOptString = jSONObject.optJSONObject("extraInfo").optString("url");
                        WebViewerParams webViewerParams2 = new WebViewerParams();
                        webViewerParams2.setUrl(strOptString);
                        webViewerParams2.setUseClientTool(1);
                        webViewerParams2.setToolbarType(2);
                        Intent intent2 = new Intent(ClassMissionFragment.this.f42862i, (Class<?>) WebAppViewerActivity.class);
                        intent2.putExtra("webViewerParams", webViewerParams2);
                        ClassMissionFragment.this.startActivity(intent2);
                    }
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(ClassMissionFragment.this.f42862i, args);
            dataLoader.setOnCompleteListener(new C12476j(ClassMissionFragment.this, null));
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$j */
    public class C12476j implements DataLoader.OnCompleteListener {
        public C12476j() {
        }

        public /* synthetic */ C12476j(ClassMissionFragment classMissionFragment, C12467a c12467a) {
            this();
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            String rawData = result.getRawData();
            if (!C26117w.m106867s(rawData)) {
                try {
                    AttChatCourse att_chat_course = ClassMissionFragment.this.f42871r.getAtt_chat_course();
                    JSONObject jSONObject = new JSONObject(rawData);
                    int iOptInt = jSONObject.optInt("status");
                    String strOptString = jSONObject.optString("messages");
                    String strOptString2 = jSONObject.optString(AnalyticsConfig.RTD_START_TIME);
                    result.setStatus(iOptInt);
                    result.setMessage(strOptString);
                    if (att_chat_course.getActiveType() == 17) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("description");
                        String subTitle = att_chat_course.getSubTitle();
                        if (!C26117w.m106865q(subTitle)) {
                            att_chat_course.setTitle(subTitle);
                        }
                        if (!C26117w.m106865q(strOptString2)) {
                            att_chat_course.setSubTitle(strOptString2);
                        } else {
                            att_chat_course.setSubTitle("");
                        }
                        result.setData(jSONObjectOptJSONObject.toString());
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
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$k */
    public class C12477k implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public int f42893a;

        /* renamed from: b */
        public int f42894b;

        public C12477k(int groupPositon, int childPosition) {
            this.f42893a = groupPositon;
            this.f42894b = childPosition;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            ClassMissionFragment.this.getLoaderManager().destroyLoader(loader.getId());
            if (data.getStatus() == 1) {
                ((ClassMissionActivity) ClassMissionFragment.this.getActivity()).m48247S6(ClassMissionFragment.this.f42863j, true);
                ((MissionListData) ClassMissionFragment.this.f42869p.get(this.f42893a)).getMissionList().remove(this.f42894b);
                ClassMissionFragment.this.f42870q.notifyDataSetChanged();
                ClassMissionFragment.this.m48270Z9();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(ClassMissionFragment.this.getActivity(), args);
            dataLoader.setOnCompleteListener(new C12480n(ClassMissionFragment.this, null));
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$l */
    public class C12478l implements LoaderManager.LoaderCallbacks<Result> {
        public C12478l() {
        }

        public /* synthetic */ C12478l(ClassMissionFragment classMissionFragment, C12467a c12467a) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            ClassMissionFragment.this.f42866m.mo105658j();
            ClassMissionFragment.this.getLoaderManager().destroyLoader(loader.getId());
            ClassMissionFragment.this.f42867n.setVisibility(8);
            ClassMissionFragment.this.f42868o.setVisibility(8);
            if (data.getStatus() == 1) {
                List list = (List) data.getData();
                if (ClassMissionFragment.this.m48295N9(data) == 1) {
                    ClassMissionFragment.this.f42869p.clear();
                }
                ClassMissionFragment.this.f42869p.addAll(list);
                if (ClassMissionFragment.this.f42869p != null && !ClassMissionFragment.this.f42869p.isEmpty()) {
                    for (int i11 = 0; i11 < ClassMissionFragment.this.f42869p.size(); i11++) {
                        ((ExpandableListView) ClassMissionFragment.this.f42866m.getRefreshableView()).expandGroup(i11);
                    }
                    ClassMissionFragment.this.m48270Z9();
                    ClassMissionFragment.this.f42870q.notifyDataSetChanged();
                }
            } else {
                ClassMissionFragment.this.f42868o.setVisibility(0);
            }
            ClassMissionFragment.f42854E.clear();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(ClassMissionFragment.this.f42862i, args);
            dataLoader.setOnCompleteListener(new C12481o(ClassMissionFragment.this, null));
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$m */
    public class C12479m implements DataLoader.OnCompleteListener {
        public C12479m() {
        }

        public /* synthetic */ C12479m(ClassMissionFragment classMissionFragment, C12467a c12467a) {
            this();
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            switch (loaderId) {
                case ClassMissionFragment.f42857z /* 33044 */:
                    ClassMissionFragment.this.m48309Y9(result);
                    break;
                case ClassMissionFragment.f42850A /* 33045 */:
                    ClassMissionFragment.this.m48308X9(result);
                    break;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$n */
    public class C12480n implements DataLoader.OnCompleteListener {
        public C12480n() {
        }

        public /* synthetic */ C12480n(ClassMissionFragment classMissionFragment, C12467a c12467a) {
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
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$o */
    public class C12481o implements DataLoader.OnCompleteListener {
        public C12481o() {
        }

        public /* synthetic */ C12481o(ClassMissionFragment classMissionFragment, C12467a c12467a) {
            this();
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            String rawData = result.getRawData();
            if (!C26117w.m106867s(rawData)) {
                try {
                    JSONObject jSONObject = new JSONObject(rawData);
                    int iOptInt = jSONObject.optInt("status");
                    ArrayList arrayList = new ArrayList();
                    if (iOptInt == 1) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("message");
                        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("taskList");
                        ArrayList<Attachment> arrayList2 = new ArrayList<>();
                        ArrayList arrayList3 = new ArrayList();
                        if (jSONArrayOptJSONArray != null) {
                            arrayList2 = C37914j.m156011c(jSONArrayOptJSONArray.toString());
                        }
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                                arrayList3.add((MissionGroup) C41243d.m166798a().m107935r(jSONArrayOptJSONArray2.getJSONObject(i11).toString(), MissionGroup.class));
                            }
                        }
                        List listM48266E9 = ClassMissionFragment.this.m48266E9(arrayList2, arrayList3);
                        result.setStatus(iOptInt);
                        result.setData(listM48266E9);
                        return;
                    }
                    result.setStatus(iOptInt);
                    result.setData(arrayList);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassMissionFragment$p */
    public class C12482p implements LoaderManager.LoaderCallbacks<Result> {
        public C12482p() {
        }

        public /* synthetic */ C12482p(ClassMissionFragment classMissionFragment, C12467a c12467a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            ClassMissionFragment.this.getLoaderManager().destroyLoader(loader.getId());
            ClassMissionFragment.this.f42867n.setVisibility(8);
            ClassMissionFragment.this.m48297O9(loader.getId(), data);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(ClassMissionFragment.this.getActivity(), args);
            dataLoader.setOnCompleteListener(new C12479m(ClassMissionFragment.this, null));
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: S1 */
    public boolean mo48301S1(Attachment attachment) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public List<MissionListData> m48266E9(List<Attachment> list, List<MissionGroup> taskList) {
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

    /* renamed from: K9 */
    public static ClassMissionFragment m48268K9(Bundle bundle) {
        ClassMissionFragment classMissionFragment = new ClassMissionFragment();
        classMissionFragment.setArguments(bundle);
        return classMissionFragment;
    }

    /* renamed from: M9 */
    private int m48269M9(Object object) {
        Attachment attachment;
        MissionGroup missionGroup = null;
        if (object instanceof MissionGroup) {
            missionGroup = (MissionGroup) object;
            attachment = null;
        } else {
            attachment = object instanceof Attachment ? (Attachment) object : null;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f42869p.size() && (missionGroup == null || missionGroup != this.f42869p.get(i12).getMissionGroup()); i12++) {
            i11++;
            List<Attachment> missionList = this.f42869p.get(i12).getMissionList();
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

    /* JADX WARN: Multi-variable type inference failed */
    private void initView(View view) {
        PullToRefreshExpandableListView pullToRefreshExpandableListView = (PullToRefreshExpandableListView) view.findViewById(C8207R.id.lvMission);
        this.f42866m = pullToRefreshExpandableListView;
        ((ExpandableListView) pullToRefreshExpandableListView.getRefreshableView()).setGroupIndicator(null);
        this.f42866m.setOnRefreshListener(this.f42876w);
        this.f42866m.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        ((ExpandableListView) this.f42866m.getRefreshableView()).setOnItemLongClickListener(new C12467a());
        C13223v c13223v = new C13223v(this.f42869p, this.f42862i, this.f42863j);
        this.f42870q = c13223v;
        c13223v.m50855h(this);
        ((ExpandableListView) this.f42866m.getRefreshableView()).setAdapter(this.f42870q);
        View viewFindViewById = view.findViewById(C8207R.id.viewLoading);
        this.f42867n = viewFindViewById;
        viewFindViewById.setVisibility(0);
        View viewFindViewById2 = view.findViewById(C8207R.id.viewReload);
        this.f42868o = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC12468b());
        this.f42872s = (TextView) view.findViewById(C8207R.id.showEmpty);
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: D1 */
    public void mo48288D1(final int groupPositon, final int childPosition, final Attachment attachment) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24883z(C8207R.string.activity_delete_message).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC12472f(groupPositon, childPosition, attachment)).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: F9 */
    public final void m48289F9(Attachment attachment) throws UnsupportedEncodingException {
        getLoaderManager().destroyLoader(33043);
        Bundle bundle = new Bundle();
        if (attachment.getAttachmentType() == 15) {
            this.f42871r = attachment;
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course == null) {
                return;
            }
            f42854E.add(att_chat_course.getAid());
            String url = att_chat_course.getUrl();
            if (att_chat_course.getActiveType() == 27) {
                url = url + "&startflag=1";
            }
            try {
                bundle.putString("apiUrl", String.format(C40492a.m164649E(), att_chat_course.getAid(), this.f42865l.f23564id, Integer.valueOf(this.f42863j + 1), AccountManager.m97946E().m97969F().getPuid(), URLEncoder.encode(att_chat_course.getTypeTitle(), "utf-8"), URLEncoder.encode(url, "utf-8"), this.f42864k.f23564id));
                getLoaderManager().initLoader(33043, bundle, new C12475i(att_chat_course));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: G9 */
    public final void m48290G9(Attachment attachment, int childPosition) {
        if (this.f42863j == 0) {
            m48292I9(m48269M9(attachment));
        }
    }

    /* renamed from: I9 */
    public void m48292I9(int position) {
        Bundle bundle = new Bundle();
        C12265d.m47318b().m47322e("data", this.f42869p);
        Intent intentM48300R9 = m48300R9(1, position, null);
        intentM48300R9.putExtras(bundle);
        getActivity().startActivityForResult(intentM48300R9, 37139);
    }

    /* renamed from: L9 */
    public final String m48294L9(int status) {
        return status == 0 ? this.f42858e : status == 1 ? this.f42859f : this.f42860g;
    }

    /* renamed from: P9 */
    public final void m48298P9(Result result) {
        this.f42875v.clear();
        if (result.getStatus() == 1) {
            AttChatCourse attChatCourse = (AttChatCourse) result.getData();
            Iterator<MissionListData> it = this.f42869p.iterator();
            while (it.hasNext()) {
                MissionListData next = it.next();
                if (next != null) {
                    Iterator<Attachment> it2 = next.getMissionList().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Attachment next2 = it2.next();
                            if (C26117w.m106852d(attChatCourse.getAid(), next2.getAtt_chat_course().getAid())) {
                                next2.setAtt_chat_course(attChatCourse);
                                break;
                            }
                        }
                    }
                }
            }
            this.f42870q.notifyDataSetChanged();
        }
    }

    /* renamed from: R9 */
    public final Intent m48300R9(int mode, int position, MissionGroup missionGroup) {
        Bundle bundle = new Bundle();
        bundle.putInt("editMode", mode);
        bundle.putParcelable("course", this.f42864k);
        bundle.putParcelable("clazz", this.f42865l);
        bundle.putInt("position", position);
        bundle.putParcelable("group", missionGroup);
        bundle.putInt("status", 0);
        bundle.putInt("type", 0);
        Intent intent = new Intent(getActivity(), (Class<?>) EditMissionActivity.class);
        intent.putExtras(bundle);
        return intent;
    }

    /* renamed from: V9 */
    public final void m48305V9(AttChatCourse attChatCourse, int from) {
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 1);
        bundle.putInt("from", from);
        bundle.putString("aid", attChatCourse.getAid() + "");
        C8107h.m31046a(getContext(), EditorForTaskFragment.class, bundle);
    }

    /* renamed from: W9 */
    public final void m48306W9() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C40492a.m164739a(this.f42864k.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f42865l.f23564id));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this.f42862i, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: ca */
    public final boolean m48312ca() {
        List<Attachment> missionList = this.f42869p.get(0).getMissionList();
        return missionList != null && missionList.size() == 1;
    }

    /* renamed from: da */
    public final void m48313da(String mCode, int status) {
        if (status == 0) {
            this.f42858e = mCode;
        } else if (status == 1) {
            this.f42859f = mCode;
        } else {
            this.f42860g = mCode;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m48267J9() {
        C12265d.m47318b().m47322e("data", this.f42869p);
        getActivity().startActivityForResult(m48300R9(0, 0, null), 37138);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m48270Z9() {
        if (getActivity() instanceof ClassMissionActivity) {
            this.f42873t = ((ClassMissionActivity) getActivity()).m48246M6();
        }
        if (this.f42863j == 0 && this.f42873t) {
            this.f42872s.setVisibility(0);
            String string = getString(C8207R.string.course_no_activity_tag1);
            String string2 = getString(C8207R.string.course_no_activity_tag2);
            int iIndexOf = string.indexOf(string2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iIndexOf, string2.length() + iIndexOf, 33);
            this.f42872s.setText(spannableStringBuilder);
            this.f42872s.setOnClickListener(new ViewOnClickListenerC12474h());
            return;
        }
        this.f42872s.setText(C8207R.string.course_no_activity);
        if (!this.f42869p.isEmpty()) {
            Iterator<MissionListData> it = this.f42869p.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                List<Attachment> missionList = it.next().getMissionList();
                if (missionList != null && missionList.size() > 0) {
                    i11++;
                }
            }
            if (i11 > 0) {
                this.f42872s.setVisibility(8);
                return;
            } else {
                this.f42872s.setVisibility(0);
                return;
            }
        }
        this.f42872s.setVisibility(0);
    }

    /* renamed from: H9 */
    public final void m48291H9(int groupPositon, int childPosition, Attachment attachment) {
        getLoaderManager().destroyLoader(33042);
        Bundle bundle = new Bundle();
        if (attachment.getAttachmentType() == 15) {
            bundle.putString("apiUrl", String.format(C40492a.m164806n1(), attachment.getAtt_chat_course().getAid(), 1));
            getLoaderManager().initLoader(33042, bundle, new C12477k(groupPositon, childPosition));
        }
    }

    /* renamed from: N9 */
    public final int m48295N9(Result result) {
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            int iOptInt = jSONObject.optInt("cresult");
            if (iOptInt == 1) {
                m48313da(jSONObject.optString(C21097f.f77402m), this.f42863j);
                return iOptInt;
            }
            return iOptInt;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: O0 */
    public void mo48296O0(MissionGroup missionGroup, Attachment attachment) {
        m48303T9(missionGroup, attachment);
    }

    /* renamed from: O9 */
    public final void m48297O9(int id2, Result result) {
        switch (id2) {
            case f42857z /* 33044 */:
                m48299Q9(result);
                break;
            case f42850A /* 33045 */:
                m48298P9(result);
                break;
        }
    }

    /* renamed from: Q9 */
    public final void m48299Q9(Result result) {
        if (result.getStatus() == 1) {
            this.f42873t = false;
            this.f42876w.mo48316a(this.f42866m);
        } else {
            C6518a.m23606k(getActivity(), "同步数据出错").m23623s();
            this.f42873t = true;
        }
    }

    /* renamed from: S9 */
    public void m48302S9() {
        if (!isAdded()) {
            return;
        }
        getLoaderManager().destroyLoader(this.f42861h);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C40492a.m164811o1(this.f42864k.f23564id, this.f42865l.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f42863j, 0, m48294L9(this.f42863j), this.f42864k.role));
        getLoaderManager().initLoader(this.f42861h, bundle, new C12478l(this, null));
    }

    /* renamed from: T9 */
    public final void m48303T9(MissionGroup missionGroup, Attachment attachment) {
        C12265d.m47318b().m47322e("data", this.f42869p);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        C12265d.m47318b().m47322e("attachments", arrayList);
        getActivity().startActivityForResult(m48300R9(3, 0, missionGroup), 37137);
    }

    /* renamed from: U9 */
    public final void m48304U9(Attachment attachment) {
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            String aid = att_chat_course.getAid();
            if (!"0".equals(aid) && this.f42863j != 2) {
                this.f42875v.add(aid);
            }
            int iOptInt = 0;
            if (att_chat_course.getActiveType() == 35 && this.f42863j == 0) {
                m48305V9(att_chat_course, 0);
                return;
            }
            if (att_chat_course.getActiveType() == 17 && this.f42863j != 0) {
                try {
                    iOptInt = new JSONObject(att_chat_course.getExtraInfo()).optInt("status");
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                String strM107913D = C41243d.m166798a().m107913D(att_chat_course.getDescription());
                if (iOptInt != 1 && iOptInt != 3) {
                    if (att_chat_course.getIfReview() == 1) {
                        CustomerDialog customerDialog = new CustomerDialog(this.f42862i);
                        customerDialog.m24879v("此直播不支持回看").m24869N(getString(C8207R.string.comment_done), new DialogInterfaceOnClickListenerC12471e());
                        customerDialog.show();
                        return;
                    } else {
                        if (C16689r1.m64771c()) {
                            C16689r1.m64774f(this.f42862i);
                            return;
                        }
                        try {
                            LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(strM107913D).toString(), LiveParams.class);
                            if (liveParams != null) {
                                if (liveParams.getIsYunShi() == 1) {
                                    C21727k1.m86033i(this.f42862i, liveParams, att_chat_course.getSubTitle());
                                } else {
                                    C16651j3.m64717k(this.f42862i, strM107913D, att_chat_course.getSubTitle());
                                }
                            }
                            return;
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            return;
                        }
                    }
                }
                if (C16689r1.m64771c()) {
                    if (C16689r1.m64770b() == 1) {
                        LiveParams liveParams2 = (LiveParams) att_chat_course.getLiveParams(LiveParams.class);
                        if (liveParams2 != null) {
                            if (liveParams2.equals(C16622e.m64612a().m64616c().getLiveParams())) {
                                CustomerDialog customerDialog2 = new CustomerDialog(getContext());
                                customerDialog2.m24879v("此直播正在观看").m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC12470d());
                                customerDialog2.show();
                                return;
                            } else {
                                try {
                                    C16622e.m64612a().m64616c().m63987C(liveParams2, att_chat_course.getSubTitle());
                                    return;
                                } catch (LiveException e13) {
                                    C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e13);
                                    return;
                                }
                            }
                        }
                        return;
                    }
                    C16689r1.m64774f(this.f42862i);
                    return;
                }
                try {
                    LiveParams liveParams3 = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(strM107913D).toString(), LiveParams.class);
                    if (liveParams3 != null) {
                        if (liveParams3.getIsYunShi() == 1) {
                            C21727k1.m86033i(this.f42862i, liveParams3, att_chat_course.getSubTitle());
                        } else {
                            C16651j3.m64722p(this.f42862i, strM107913D, att_chat_course.getSubTitle());
                        }
                    }
                    return;
                } catch (Exception e14) {
                    e14.printStackTrace();
                    return;
                }
            }
            if (att_chat_course.getActiveType() == 5 && this.f42863j != 0) {
                try {
                    String extraInfo = att_chat_course.getExtraInfo();
                    if (!C26117w.m106865q(extraInfo)) {
                        JSONObject jSONObject = new JSONObject(extraInfo);
                        String strOptString = jSONObject.optString("topicId");
                        String strOptString2 = jSONObject.optString("groupId");
                        if (C26117w.m106867s(strOptString) && C26117w.m106867s(strOptString2)) {
                            C6518a.m23606k(getActivity(), "小组id不能为空").m23623s();
                            return;
                        } else {
                            TopicBodyFragment.m59469zd(this.f42862i, strOptString2, "", "", Integer.valueOf(strOptString).intValue());
                            return;
                        }
                    }
                    return;
                } catch (JSONException e15) {
                    e15.printStackTrace();
                    return;
                }
            }
            if (att_chat_course.getActiveType() == 27 && this.f42863j == 1) {
                C6934g c6934gM25647g = C6934g.m25647g();
                Clazz clazz = this.f42865l;
                clazz.course = this.f42864k;
                c6934gM25647g.m25668k(this.f42862i, clazz, true);
                return;
            }
            if (att_chat_course.getActiveType() == 31 && this.f42863j != 0) {
                try {
                    this.f42865l.course = this.f42864k;
                    String extraInfo2 = att_chat_course.getExtraInfo();
                    if (!C26117w.m106865q(extraInfo2)) {
                        String strOptString3 = new JSONObject(extraInfo2).optString("zjid");
                        Intent intent = new Intent(this.f42862i, (Class<?>) StudentCourseActivity.class);
                        intent.putExtra("clazz", this.f42865l);
                        intent.putExtra("knowledgeId", strOptString3);
                        intent.putExtra("from", 2);
                        startActivity(intent);
                        return;
                    }
                    return;
                } catch (JSONException e16) {
                    e16.printStackTrace();
                    return;
                }
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(att_chat_course.getUrl());
            webViewerParams.setUseClientTool(2);
            Intent intent2 = new Intent(this.f42862i, (Class<?>) WebAppViewerActivity.class);
            intent2.putExtra("webViewerParams", webViewerParams);
            startActivity(intent2);
        }
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: X1 */
    public void mo48307X1(Attachment attachment) {
        m48304U9(attachment);
    }

    /* renamed from: X9 */
    public final void m48308X9(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106867s(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optInt("result") == 1) {
                result.setStatus(1);
                result.setData((AttChatCourse) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), AttChatCourse.class));
            } else {
                String strOptString = jSONObject.optString("msg");
                result.setStatus(0);
                result.setMessage(strOptString);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Y9 */
    public final void m48309Y9(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106867s(rawData)) {
            return;
        }
        try {
            if (new JSONObject(rawData).optInt("status") == 1) {
                result.setStatus(1);
            } else {
                result.setStatus(0);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: aa */
    public final void m48310aa() {
        if (!isAdded()) {
            return;
        }
        getLoaderManager().destroyLoader(f42850A);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C40492a.m164665H1(this.f42875v.get(0)));
        getLoaderManager().initLoader(f42850A, bundle, new C12482p(this, null));
    }

    /* renamed from: ba */
    public final void m48311ba() {
        getLoaderManager().destroyLoader(f42857z);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C40492a.m164827r2(this.f42864k.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f42865l.f23564id));
        getLoaderManager().initLoader(f42857z, bundle, new C12482p(this, null));
        this.f42867n.setVisibility(0);
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: o0 */
    public void mo48314o0(final Attachment attachment) {
        String str;
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course.getIshtml() == 1 && this.f42863j == 0) {
                int activeType = att_chat_course.getActiveType();
                String url = att_chat_course.getUrl();
                if (activeType == 27) {
                    url = url + "&startflag=1";
                }
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(url);
                webViewerParams.setUseClientTool(1);
                webViewerParams.setToolbarType(2);
                Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
                intent.putExtra("webViewerParams", webViewerParams);
                startActivity(intent);
                return;
            }
            if (f42854E.contains(att_chat_course.getAid())) {
                C6518a.m23606k(getActivity(), "正在提交...").m23623s();
                return;
            }
            if (this.f42863j == 0) {
                str = "确认开始此活动？\n" + att_chat_course.getTimeLongch();
            } else {
                str = "确认结束此活动？";
            }
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            customerDialog.m24858C(str).m24867L(C25727R.string.dialog_confirm_button, new DialogInterfaceOnClickListenerC12473g(attachment)).m24862G(C25727R.string.dialog_cancel_button, null);
            customerDialog.show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != 37137 && requestCode != 37138) {
            if (requestCode == 37139 && resultCode == -1) {
                this.f42866m.mo105657i();
                this.f42873t = false;
            }
        } else if (resultCode == -1) {
            m48302S9();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f42862i = activity;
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
        this.f42865l = (Clazz) arguments.getParcelable("clazz");
        this.f42864k = (Course) arguments.getParcelable("course");
        this.f42863j = arguments.getInt("status");
        this.f42874u = arguments.getInt("index");
        View viewInflate = inflater.inflate(C8207R.layout.class_mission_list, container, false);
        initView(viewInflate);
        if (getActivity() instanceof ClassMissionActivity) {
            this.f42873t = ((ClassMissionActivity) getActivity()).m48246M6();
        }
        if (this.f42863j == this.f42874u) {
            m48302S9();
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (!this.f42875v.isEmpty()) {
            m48310aa();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: v0 */
    public void mo48315v0(int groupPosition, int childPosition, Attachment attachment) {
        m48290G9(attachment, childPosition);
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13223v.k
    /* renamed from: K1 */
    public void mo48293K1(Attachment attachment) {
    }
}
