package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import ax.C2815a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewerFragment;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import ne.C37914j;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p514df.C32550g;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FanYaLessonWebFragment extends WebAppCommonViewerFragment {

    /* renamed from: m1 */
    public static final int f44039m1 = 32770;

    /* renamed from: g1 */
    public List<Attachment> f44040g1 = new ArrayList();

    /* renamed from: h1 */
    public WebViewerParams f44041h1;

    /* renamed from: i1 */
    public String f44042i1;

    /* renamed from: j1 */
    public String f44043j1;

    /* renamed from: k1 */
    public String f44044k1;

    /* renamed from: l1 */
    public boolean f44045l1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.FanYaLessonWebFragment$c */
    public final class C12856c implements LoaderManager.LoaderCallbacks<Result> {
        public C12856c() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            Attachment attachment;
            FanYaLessonWebFragment.this.f86071r.m106547q();
            if (data.getStatus() == 1) {
                FanYaLessonWebFragment.this.f44040g1.addAll((List) data.getData());
                if (FanYaLessonWebFragment.this.f44040g1.size() > 0 && (attachment = (Attachment) FanYaLessonWebFragment.this.f44040g1.get(0)) != null && FanYaLessonWebFragment.this.f44045l1) {
                    FanYaLessonWebFragment.this.f44040g1.remove(0);
                    FanYaLessonWebFragment.this.m49706ub(attachment);
                }
            }
            FanYaLessonWebFragment.this.getLoaderManager().destroyLoader(32770);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(FanYaLessonWebFragment.this.getActivity(), args);
            dataLoader.setOnCompleteListener(new C12855b());
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        this.f44045l1 = false;
        super.onPause();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.FanYaLessonWebFragment$b */
    public class C12855b implements DataLoader.OnCompleteListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.FanYaLessonWebFragment$b$a */
        public class a extends C2815a<ArrayList<Attachment>> {
            public a() {
            }
        }

        public C12855b() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            try {
                JSONObject jSONObject = new JSONObject(result.getRawData());
                Gson gsonM166798a = C41243d.m166798a();
                ArrayList arrayList = new ArrayList();
                result.setStatus(jSONObject.optInt("result"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    arrayList.addAll((ArrayList) gsonM166798a.m107936s(jSONObjectOptJSONObject.optJSONArray("message").toString(), new a().m2969g()));
                }
                result.setData(arrayList);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: tb */
    public static FanYaLessonWebFragment m49704tb(WebViewerParams webViewerParams) {
        FanYaLessonWebFragment fanYaLessonWebFragment = new FanYaLessonWebFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        fanYaLessonWebFragment.setArguments(bundle);
        return fanYaLessonWebFragment;
    }

    /* renamed from: sb */
    public final void m49705sb() {
        WebViewerParams webViewerParams = this.f44041h1;
        if (webViewerParams != null) {
            try {
                JSONObject jSONObject = new JSONObject(webViewerParams.getExtras());
                this.f44042i1 = jSONObject.optString("clazzId");
                this.f44043j1 = jSONObject.optString("courseId");
                this.f44044k1 = jSONObject.optString("chatId");
                getLoaderManager().destroyLoader(32770);
                Bundle bundle = new Bundle();
                bundle.putString("apiUrl", String.format(C40492a.m164761e1(), this.f44044k1, AccountManager.m97946E().m97969F().getUid(), this.f44043j1, this.f44042i1));
                getLoaderManager().initLoader(32770, bundle, new C12856c());
                this.f86071r.m106528K();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        EventBus.getDefault().register(this);
        this.f44041h1 = (WebViewerParams) getArguments().get("webViewerParams");
        m49705sb();
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        this.f44045l1 = true;
        if (this.f44040g1.size() > 0) {
            Attachment attachment = this.f44040g1.get(0);
            this.f44040g1.remove(0);
            m49706ub(attachment);
        }
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUserEvent(C32550g event) {
        if (C26117w.m106852d(event.m132452b(), this.f44044k1)) {
            Attachment attachmentM156009a = C37914j.m156009a(event.m132451a());
            if (this.f44045l1) {
                m49706ub(attachmentM156009a);
            } else {
                this.f44040g1.add(attachmentM156009a);
            }
        }
    }

    /* renamed from: ub */
    public final void m49706ub(Attachment attachment) {
        String str;
        if (attachment.getAtt_chat_course() != null) {
            String uid = AccountManager.m97946E().m97969F().getUid();
            String puid = AccountManager.m97946E().m97969F().getPuid();
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUseClientTool(2);
            String url = att_chat_course.getUrl();
            if (!C26117w.m106867s(url)) {
                if (url.contains("?")) {
                    str = url + "&";
                } else {
                    str = url + "?";
                }
                webViewerParams.setUrl(str + "tid=" + uid + "&uid=" + puid + "&appTypeSk=9");
                webViewerParams.setTitle("");
                Intent intent = new Intent(getActivity(), (Class<?>) WebAppCommonViewer.class);
                intent.putExtra("webViewerParams", webViewerParams);
                getActivity().startActivity(intent);
            }
        }
    }
}
