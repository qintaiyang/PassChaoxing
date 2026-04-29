package com.chaoxing.mobile.resource.p246ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bi.C2979d;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttStudyRoom;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.redpaper.ViewReward;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.TalentData;
import com.chaoxing.mobile.resource.flower.C21121d;
import com.chaoxing.mobile.resource.p246ui.C21561a;
import com.chaoxing.mobile.resource.p246ui.C21580t;
import com.chaoxing.mobile.resource.p246ui.C21584x;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HisSubscripeFragment extends BaseFragment implements View.OnClickListener, AdapterView.OnItemClickListener, DataLoader.OnCompleteListener {

    /* renamed from: B */
    public static final int f78695B = 16188;

    /* renamed from: C */
    public static final int f78696C = 65376;

    /* renamed from: D */
    public static final int f78697D = 32818;

    /* renamed from: E */
    public static final int f78698E = 32819;

    /* renamed from: F */
    public static final String f78699F = "com.chaoxing.mobile.resource.ui.refresh.talent";

    /* renamed from: e */
    public Activity f78701e;

    /* renamed from: f */
    public SwipeListView f78702f;

    /* renamed from: g */
    public C21584x f78703g;

    /* renamed from: h */
    public TextView f78704h;

    /* renamed from: i */
    public View f78705i;

    /* renamed from: j */
    public Button f78706j;

    /* renamed from: k */
    public List<Resource> f78707k;

    /* renamed from: m */
    public SearchBar f78709m;

    /* renamed from: n */
    public C21580t f78710n;

    /* renamed from: o */
    public View f78711o;

    /* renamed from: p */
    public Button f78712p;

    /* renamed from: q */
    public TextView f78713q;

    /* renamed from: r */
    public Button f78714r;

    /* renamed from: u */
    public TalentData f78717u;

    /* renamed from: v */
    public String f78718v;

    /* renamed from: w */
    public String f78719w;

    /* renamed from: x */
    public String f78720x;

    /* renamed from: y */
    public RedPaperParam f78721y;

    /* renamed from: z */
    public ViewReward f78722z;

    /* renamed from: l */
    public C21234p f78708l = new C21234p();

    /* renamed from: s */
    public int f78715s = 0;

    /* renamed from: t */
    public boolean f78716t = false;

    /* renamed from: A */
    public C21584x.b0 f78700A = new C21412e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.HisSubscripeFragment$a */
    public class C21408a implements C21580t.g {
        public C21408a() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21580t.g
        /* renamed from: a */
        public void mo84453a(TMsgList<Resource> result) {
            if (HisSubscripeFragment.this.isAdded()) {
                if (result.getResult() != 1) {
                    C6518a.m23606k(HisSubscripeFragment.this.f78701e, result.getErrorMsg()).m23623s();
                } else if (result.getMsg() != null && !result.getMsg().isEmpty()) {
                    HisSubscripeFragment.this.f78707k.addAll(HisSubscripeFragment.this.m84506v9(-1, 0));
                    HisSubscripeFragment.this.f78703g.notifyDataSetChanged();
                    HisSubscripeFragment.this.m84486F9();
                }
                HisSubscripeFragment.this.f78705i.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.HisSubscripeFragment$b */
    public class C21409b implements ViewReward.InterfaceC20768e {
        public C21409b() {
        }

        @Override // com.chaoxing.mobile.redpaper.ViewReward.InterfaceC20768e
        /* renamed from: a */
        public void mo82154a() {
            if (C26117w.m106865q(HisSubscripeFragment.this.f78718v)) {
                return;
            }
            try {
                Intent intent = new Intent(HisSubscripeFragment.this.f78701e, (Class<?>) WebAppViewerActivity.class);
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setTitle(HisSubscripeFragment.this.getString(C8207R.string.common_reward));
                webViewerParams.setUrl(C21883s.m87342yb());
                webViewerParams.setUseClientTool(1);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("category", "10");
                linkedHashMap.put("inUid", HisSubscripeFragment.this.f78718v);
                linkedHashMap.put("sid", HisSubscripeFragment.this.f78718v);
                linkedHashMap.put(Constants.SEND_TYPE_RES, C41243d.m166798a().m107913D(HisSubscripeFragment.this.f78721y));
                webViewerParams.setPostFields(linkedHashMap);
                intent.putExtra("webViewerParams", webViewerParams);
                HisSubscripeFragment.this.startActivityForResult(intent, HisSubscripeFragment.f78695B);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.HisSubscripeFragment$c */
    public class C21410c implements C21584x.i0 {
        public C21410c() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.i0
        /* renamed from: a */
        public boolean mo84455a() {
            if (HisSubscripeFragment.this.getArguments() == null) {
                return false;
            }
            return AccountManager.m97946E().m97969F().getUid().equals(HisSubscripeFragment.this.getArguments().getString("uid"));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.HisSubscripeFragment$d */
    public class C21411d implements C21584x.c0 {
        public C21411d() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.c0
        /* renamed from: a */
        public int mo84457a(long cfId) {
            return HisSubscripeFragment.this.f78710n.m85143p(cfId);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.HisSubscripeFragment$e */
    public class C21412e implements C21584x.b0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.HisSubscripeFragment$e$a */
        public class a implements C21586v.c0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: b */
            public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
                HisSubscripeFragment.this.f78703g.notifyDataSetChanged();
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            public void onStart() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: a */
            public void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message) {
            }
        }

        public C21412e() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: f */
        public void mo84463f(final Resource resource) {
            if (C16758f.m64957a(HisSubscripeFragment.this.getContext(), false)) {
                C21586v.m85230F().m85280i0(HisSubscripeFragment.this.getActivity(), resource, new a());
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: i */
        public void mo84466i(Resource item) {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: a */
        public void mo84458a() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: c */
        public void mo84460c() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: d */
        public void mo84461d() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: b */
        public void mo84459b(int position, Resource item) {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: e */
        public void mo84462e(int position, Resource item) {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: g */
        public void mo84464g(int position, Resource item) {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: h */
        public void mo84465h(int position, Resource item) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.HisSubscripeFragment$f */
    public class C21413f implements C21561a.b {

        /* renamed from: a */
        public final /* synthetic */ Resource f78729a;

        public C21413f(final Resource val$resource) {
            this.f78729a = val$resource;
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21561a.b
        /* renamed from: a */
        public void mo84451a(boolean isHasRights) {
            HisSubscripeFragment.this.f78705i.setVisibility(8);
            if (isHasRights) {
                HisSubscripeFragment.this.f78708l.m83857i(HisSubscripeFragment.this.getContext(), HisSubscripeFragment.this, this.f78729a);
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21561a.b
        /* renamed from: b */
        public void mo84452b() {
            HisSubscripeFragment.this.f78705i.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.HisSubscripeFragment$g */
    public class C21414g implements LoaderManager.LoaderCallbacks<Result> {
        public C21414g() {
        }

        public /* synthetic */ C21414g(HisSubscripeFragment hisSubscripeFragment, C21408a c21408a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            HisSubscripeFragment.this.getLoaderManager().destroyLoader(loader.getId());
            HisSubscripeFragment.this.m84500z9(loader.getId(), data);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(HisSubscripeFragment.this.f78701e, args);
            dataLoader.setOnCompleteListener(HisSubscripeFragment.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: A9 */
    private void m84482A9() {
        this.f78707k = new ArrayList();
        C21584x c21584x = new C21584x(this.f78701e, this.f78707k);
        this.f78703g = c21584x;
        c21584x.m85180H(true);
        this.f78703g.m85196X(new C21410c());
        this.f78703g.m85185M(new C21411d());
        this.f78703g.m85181I(true);
        this.f78703g.m85188P(this.f78700A);
        this.f78702f.setAdapter((BaseAdapter) this.f78703g);
        this.f78710n = C21580t.m85134m();
    }

    /* renamed from: B9 */
    private void m84483B9() {
        RedPaperParam redPaperParam = new RedPaperParam();
        this.f78721y = redPaperParam;
        redPaperParam.setAppid("1");
        this.f78721y.setName(this.f78720x);
        this.f78721y.setDiscription(getString(C8207R.string.subscrip_reward));
        this.f78721y.setStype("6");
        this.f78721y.setSid(this.f78718v);
        ViewReward viewReward = new ViewReward(this.f78701e);
        this.f78722z = viewReward;
        viewReward.m82150j(this.f78718v, this.f78719w, 10, this.f78721y);
        this.f78722z.setOnRewardListener(new C21409b());
    }

    /* renamed from: C9 */
    private void m84484C9(View rootView) {
        SwipeListView swipeListView = (SwipeListView) rootView.findViewById(C8207R.id.listView);
        this.f78702f = swipeListView;
        swipeListView.setFooterDividersEnabled(false);
        this.f78704h = (TextView) rootView.findViewById(C8207R.id.tvAppTitle);
        if (C26117w.m106865q(this.f78720x)) {
            this.f78704h.setText(getString(C8207R.string.bookCollections_hisCollection) + getString(C8207R.string.common_show_title));
        } else {
            this.f78704h.setText(this.f78720x + getActivity().getString(C8207R.string.bookCollections_some) + getString(C8207R.string.common_show_title));
        }
        this.f78705i = rootView.findViewById(C8207R.id.pbWait);
        Button button = (Button) rootView.findViewById(C8207R.id.btnBack);
        this.f78706j = button;
        button.setOnClickListener(this);
        this.f78711o = rootView.findViewById(C8207R.id.rl_praise);
        Button button2 = (Button) rootView.findViewById(C8207R.id.btnPraise);
        this.f78712p = button2;
        button2.setOnClickListener(this);
        this.f78713q = (TextView) rootView.findViewById(C8207R.id.tv_praise_count);
        Button button3 = (Button) rootView.findViewById(C8207R.id.btnForward);
        this.f78714r = button3;
        button3.setOnClickListener(this);
        TextView textView = (TextView) LayoutInflater.from(this.f78701e).inflate(C8207R.layout.view_suject_num_tip, (ViewGroup) null);
        textView.setText(C8207R.string.his_subscrip_data_gone);
        textView.setVisibility(0);
        this.f78702f.addHeaderView(textView);
        SearchBar searchBar = new SearchBar(this.f78701e);
        this.f78709m = searchBar;
        searchBar.setSearchText(C8207R.string.chaoxing_finding);
        this.f78709m.setOnClickListener(this);
        this.f78702f.addHeaderView(this.f78709m);
        this.f78702f.m107073x(false);
        this.f78702f.m107217F(SwipeListView.f100639C0);
        this.f78702f.setOpenLongClickMod(false);
        this.f78702f.setOnItemClickListener(this);
    }

    /* renamed from: E9 */
    private void m84485E9() {
        if (C26117w.m106865q(this.f78718v) && C26117w.m106865q(this.f78719w)) {
            return;
        }
        this.f78710n.m85147t(this.f78718v, this.f78719w, this.f78701e, new C21408a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m84486F9() {
        this.f78710n.m85148u(getContext(), this, null);
    }

    /* renamed from: G9 */
    public final void m84502G9() {
        char c11 = !C26117w.m106865q(this.f78719w) ? (char) 2 : (char) 1;
        getLoaderManager().destroyLoader(32818);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", c11 == 2 ? C21883s.m86863S4(this.f78719w, 2) : C21883s.m86863S4(this.f78718v, 1));
        getLoaderManager().initLoader(32818, bundle, new C21414g(this, null));
    }

    /* renamed from: u9 */
    public final void m84505u9() {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(22);
        if (getArguments() == null) {
            return;
        }
        String string = getArguments().getString("uid");
        String string2 = getArguments().getString("puid");
        AttStudyRoom attStudyRoom = new AttStudyRoom();
        attStudyRoom.setUid(string);
        attStudyRoom.setpUid(string2);
        attStudyRoom.setUserName(this.f78720x);
        sourceData.setAttStudyRoom(attStudyRoom);
        C13449m.m51823M(this.f78701e, sourceData);
    }

    /* renamed from: v9 */
    public final ArrayList<Resource> m84506v9(long... folders) {
        ArrayList<Resource> arrayList = new ArrayList<>();
        ArrayList<Resource> arrayListM85146s = this.f78710n.m85146s();
        if (arrayListM85146s != null) {
            for (Resource resource : arrayListM85146s) {
                boolean z11 = false;
                for (long j11 : folders) {
                    if (resource.getCfid() == j11) {
                        z11 = true;
                    }
                }
                if (z11) {
                    arrayList.add(resource);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: y9 */
    public final void m84508y9(Result result) {
        this.f78712p.setEnabled(true);
        String message = result.getMessage();
        this.f78711o.setVisibility(0);
        if (result.getStatus() != 1) {
            C6518a.m23606k(this.f78701e, message).m23623s();
            return;
        }
        if (this.f78716t) {
            this.f78715s--;
            this.f78712p.setCompoundDrawablesWithIntrinsicBounds(this.f78701e.getResources().getDrawable(C8207R.drawable.bar_unpraised), (Drawable) null, (Drawable) null, (Drawable) null);
            this.f78713q.setVisibility(0);
            int i11 = this.f78715s;
            if (i11 <= 0) {
                this.f78713q.setVisibility(8);
            } else {
                this.f78713q.setText(C2979d.m4410a(i11));
            }
            this.f78716t = false;
            TalentData talentData = this.f78717u;
            if (talentData != null) {
                talentData.setPraised(0);
                this.f78717u.setPraiseCnt(this.f78715s);
            }
        } else {
            int i12 = this.f78715s + 1;
            this.f78715s = i12;
            if (i12 > 0) {
                this.f78713q.setVisibility(0);
                this.f78712p.setCompoundDrawablesWithIntrinsicBounds(this.f78701e.getResources().getDrawable(C8207R.drawable.bar_praised), (Drawable) null, (Drawable) null, (Drawable) null);
            }
            this.f78713q.setText(C2979d.m4410a(this.f78715s));
            this.f78716t = true;
            TalentData talentData2 = this.f78717u;
            if (talentData2 != null) {
                talentData2.setPraised(1);
                this.f78717u.setPraiseCnt(this.f78715s);
            }
        }
        C6518a.m23606k(this.f78701e, message).m23623s();
    }

    /* renamed from: I9 */
    private void m84487I9(Context context, int loaderId, Result result) {
        DataParser.parseResultStatus(context, result);
    }

    /* renamed from: w9 */
    private void m84499w9() {
        if (getArguments() == null) {
            return;
        }
        String string = getArguments().getString("uid");
        String string2 = getArguments().getString("puid");
        Intent intent = new Intent(this.f78701e, (Class<?>) SearchHisSubscripeActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", string);
        bundle.putString("puid", string2);
        intent.putExtra("args", bundle);
        intent.putExtra("isShowSearchButton", false);
        this.f78701e.startActivityForResult(intent, 65376);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z9 */
    public void m84500z9(int id2, Result data) {
        switch (id2) {
            case 32818:
                m84507x9(data);
                break;
            case f78698E /* 32819 */:
                m84508y9(data);
                break;
        }
    }

    /* renamed from: D9 */
    public final boolean m84501D9() {
        if (getArguments() == null) {
            return false;
        }
        String string = getArguments().getString("uid");
        String string2 = getArguments().getString("puid");
        if (!C26117w.m106852d(string, AccountManager.m97946E().m97969F().getUid()) && !C26117w.m106852d(string2, AccountManager.m97946E().m97969F().getPuid())) {
            return false;
        }
        return true;
    }

    /* renamed from: H9 */
    public final void m84503H9(Result result) {
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            if (jSONObject.optInt("result") == 1) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
                this.f78715s = jSONObjectOptJSONObject.optInt("count");
                this.f78716t = jSONObjectOptJSONObject.optBoolean("praised");
                result.setStatus(1);
                return;
            }
            result.setMessage(jSONObject.optString("errorMsg"));
            result.setStatus(0);
        } catch (JSONException e11) {
            e11.printStackTrace();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: J9 */
    public final void m84504J9() {
        char c11;
        String strM86849R4;
        if (getArguments() == null) {
            return;
        }
        String string = getArguments().getString("uid");
        String string2 = getArguments().getString("puid");
        if (!C26117w.m106865q(string2)) {
            c11 = 2;
        } else {
            c11 = 1;
        }
        this.f78712p.setEnabled(false);
        getLoaderManager().destroyLoader(f78698E);
        Bundle bundle = new Bundle();
        if (this.f78716t) {
            if (c11 == 2) {
                strM86849R4 = C21883s.m86835Q4(string2, 2);
            } else {
                strM86849R4 = C21883s.m86835Q4(string, 1);
            }
        } else if (c11 == 2) {
            strM86849R4 = C21883s.m86849R4(string2, 2);
        } else {
            strM86849R4 = C21883s.m86849R4(string, 1);
        }
        bundle.putString("apiUrl", strM86849R4);
        getLoaderManager().initLoader(f78698E, bundle, new C21414g(this, null));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65376 && resultCode == -1 && (bundleExtra = data.getBundleExtra("args")) != null && bundleExtra.getBoolean("dataChange")) {
            this.f78703g.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f78701e = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11.equals(this.f78706j)) {
            getActivity().onBackPressed();
        } else if (v11 == this.f78709m) {
            m84499w9();
        } else if (v11 == this.f78712p) {
            m84504J9();
        } else if (v11 == this.f78714r) {
            m84505u9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        if (C26117w.m106865q(result.getRawData())) {
            return;
        }
        switch (loaderId) {
            case 32818:
                m84503H9(result);
                break;
            case f78698E /* 32819 */:
                m84487I9(context, loaderId, result);
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View view = getView();
        this.f78718v = getArguments().getString("uid");
        this.f78719w = getArguments().getString("puid");
        this.f78720x = getArguments().getString("name");
        this.f78717u = (TalentData) getArguments().getParcelable("talentData");
        if (view == null) {
            view = inflater.inflate(C8207R.layout.subsription_data_other, container, false);
            m84502G9();
            m84484C9(view);
            m84482A9();
            m84485E9();
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C21580t c21580t = this.f78710n;
        if (c21580t != null) {
            c21580t.m85135g();
        }
        C21121d.m83436d().m83438b();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Object itemAtPosition = parent.getItemAtPosition(position);
        if (!(itemAtPosition instanceof Resource)) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        Resource resource = (Resource) itemAtPosition;
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            FolderShelfFragment folderShelfFragment = new FolderShelfFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("folder", ResourceClassBridge.m82692k(resource));
            bundle.putBoolean("isCanOperate", false);
            bundle.putBoolean("isHisSubscripe", true);
            bundle.putBoolean("isCurUser", m84501D9());
            folderShelfFragment.setArguments(bundle);
            HubFragment hubFragment = (HubFragment) getParentFragment();
            if (hubFragment != null) {
                hubFragment.m22179j9(folderShelfFragment);
            }
        } else {
            C21561a c21561a = new C21561a(this.f78701e, getLoaderManager(), C21883s.m86613B2(resource.getKey(), resource.getCataid()));
            c21561a.m85057e(new C21413f(resource));
            c21561a.m85056d();
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        ViewReward viewReward = this.f78722z;
        if (viewReward != null) {
            viewReward.m82153m();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: x9 */
    public final void m84507x9(Result result) {
        if (result.getStatus() == 1) {
            this.f78711o.setVisibility(0);
            this.f78714r.setVisibility(0);
            if (this.f78715s > 0) {
                this.f78713q.setVisibility(0);
                if (this.f78716t) {
                    this.f78712p.setCompoundDrawablesWithIntrinsicBounds(this.f78701e.getResources().getDrawable(C8207R.drawable.bar_praised), (Drawable) null, (Drawable) null, (Drawable) null);
                    if (this.f78715s <= 9999) {
                        this.f78713q.setText(this.f78715s + "");
                        return;
                    }
                    this.f78713q.setText("9999+");
                    return;
                }
                this.f78712p.setCompoundDrawablesWithIntrinsicBounds(this.f78701e.getResources().getDrawable(C8207R.drawable.bar_unpraised), (Drawable) null, (Drawable) null, (Drawable) null);
                if (this.f78715s <= 9999) {
                    this.f78713q.setText(this.f78715s + "");
                    return;
                }
                this.f78713q.setText("9999+");
                return;
            }
            this.f78713q.setVisibility(8);
            this.f78712p.setCompoundDrawablesWithIntrinsicBounds(this.f78701e.getResources().getDrawable(C8207R.drawable.bar_unpraised), (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        C6518a.m23606k(this.f78701e, result.getMessage()).m23623s();
    }
}
