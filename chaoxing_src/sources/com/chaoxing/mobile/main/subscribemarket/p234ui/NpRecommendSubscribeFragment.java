package com.chaoxing.mobile.main.subscribemarket.p234ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import bw.C3030c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.contentcenter.newspaper.p221ui.C11458a;
import com.chaoxing.mobile.resource.ResourceCloudService;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.p248ui.RssChannelContentActivity;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1135yv.InterfaceC41779f;
import p626hg.C33635c;
import sj.C40060a;
import sj.C40061b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NpRecommendSubscribeFragment extends SubscribeMarketBaseFragment implements C11458a.d {

    /* renamed from: v */
    public static final int f60545v = 0;

    /* renamed from: r */
    public String f60546r;

    /* renamed from: s */
    public ArrayList<RssChannelInfo> f60547s;

    /* renamed from: t */
    public C11458a f60548t;

    /* renamed from: u */
    public C40061b f60549u = new C17000b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.NpRecommendSubscribeFragment$a */
    public class C16999a extends C26058b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.NpRecommendSubscribeFragment$a$a */
        public class a implements InterfaceC41779f {

            /* renamed from: a */
            public final /* synthetic */ String f60551a;

            public a(final String val$path) {
                this.f60551a = val$path;
            }

            @Override // p1135yv.InterfaceC41779f
            public void onComplete(String imageUri, View view, Bitmap loadedImage) {
                if (loadedImage != null) {
                    C26119y.m106935m0(loadedImage, this.f60551a);
                    NpRecommendSubscribeFragment.this.f60548t.notifyDataSetChanged();
                }
            }

            @Override // p1135yv.InterfaceC41779f
            public void onCancelled(String imageUri, View view) {
            }

            @Override // p1135yv.InterfaceC41779f
            public void onStarted(String imageUri, View view) {
            }

            @Override // p1135yv.InterfaceC41779f
            public void onFailed(String imageUri, View view, LoadingException loadingException) {
            }
        }

        public C16999a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            super.onPostExecute(obj);
            if (obj != null) {
                NpRecommendSubscribeFragment.this.f60547s.addAll((List) obj);
                NpRecommendSubscribeFragment.this.f60548t.notifyDataSetChanged();
            }
            if (NpRecommendSubscribeFragment.this.f60607g.getVisibility() == 0) {
                NpRecommendSubscribeFragment.this.f60607g.setVisibility(8);
            }
            NpRecommendSubscribeFragment.this.f60610j = false;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            super.onPreExecute();
            NpRecommendSubscribeFragment npRecommendSubscribeFragment = NpRecommendSubscribeFragment.this;
            if (npRecommendSubscribeFragment.f60617q) {
                npRecommendSubscribeFragment.f60607g.setVisibility(0);
                NpRecommendSubscribeFragment.this.f60617q = false;
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            super.onUpdateProgress(obj);
            if (obj != null) {
                RssChannelInfo rssChannelInfo = (RssChannelInfo) obj;
                if (rssChannelInfo.getImgUrl() != null && !rssChannelInfo.getImgUrl().equals("") && rssChannelInfo.getUuid() != null && !rssChannelInfo.getUuid().equals("")) {
                    String strM4697f = C3030c.m4697f(rssChannelInfo.getImgUrl());
                    if (!C26117w.m106865q(strM4697f) && !new File(strM4697f).exists()) {
                        NpRecommendSubscribeFragment.this.f60612l.m105607l(rssChannelInfo.getImgUrl(), new a(strM4697f));
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.NpRecommendSubscribeFragment$b */
    public class C17000b extends C40061b {
        public C17000b() {
        }

        @Override // sj.C40061b
        /* renamed from: b */
        public void mo65895b(IResourceInfo resourceInfo) {
            if (resourceInfo == null || !(resourceInfo instanceof RssChannelInfo)) {
                return;
            }
            RssChannelInfo rssChannelInfo = (RssChannelInfo) resourceInfo;
            String uuid = rssChannelInfo.getUuid();
            Iterator it = NpRecommendSubscribeFragment.this.f60547s.iterator();
            while (it.hasNext()) {
                RssChannelInfo rssChannelInfo2 = (RssChannelInfo) it.next();
                if (rssChannelInfo2.getUuid().equals(uuid)) {
                    rssChannelInfo2.setAddState(rssChannelInfo.getAddState());
                    NpRecommendSubscribeFragment.this.f60548t.notifyDataSetChanged();
                    return;
                }
            }
        }
    }

    @Override // com.chaoxing.mobile.contentcenter.newspaper.p221ui.C11458a.d
    /* renamed from: B0 */
    public void mo43973B0(RssChannelInfo channelInfo, long folderId) throws Throwable {
        ResourceCloudService.BinderC20952c binderC20952c = this.f60613m;
        if (binderC20952c != null) {
            binderC20952c.m82737c(channelInfo, folderId);
        }
        C26112r.m106749c(this.f60614n);
    }

    @Override // com.chaoxing.mobile.contentcenter.newspaper.p221ui.C11458a.d
    /* renamed from: d0 */
    public void mo43974d0(RssChannelInfo channelInfo) {
        ResourceCloudService.BinderC20952c binderC20952c = this.f60613m;
        if (binderC20952c == null || channelInfo == null) {
            return;
        }
        binderC20952c.m82740f(channelInfo);
        String strM4697f = C3030c.m4697f(channelInfo.getImgUrl());
        if (C26117w.m106867s(strM4697f)) {
            return;
        }
        File file = new File(strM4697f);
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketBaseFragment
    /* renamed from: k9 */
    public void mo65894k9() {
        C11458a c11458a = new C11458a(getActivity(), this.f60547s);
        this.f60548t = c11458a;
        c11458a.m44000k(this.f60611k);
        this.f60548t.m43999j(2);
        this.f60548t.m44001l(this);
        this.f60608h.setAdapter((ListAdapter) this.f60548t);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 0 && data != null && data.getBooleanExtra("isAdded", false)) {
            int intExtra = data.getIntExtra("position", -1);
            if (intExtra > -1) {
                this.f60547s.get(intExtra).setAddState(2);
            } else {
                RssChannelInfo rssChannelInfo = (RssChannelInfo) data.getParcelableExtra("channelInfo");
                if (rssChannelInfo != null) {
                    String uuid = rssChannelInfo.getUuid();
                    Iterator<RssChannelInfo> it = this.f60547s.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        RssChannelInfo next = it.next();
                        if (next.getUuid().equals(uuid)) {
                            next.setAddState(2);
                            break;
                        }
                    }
                }
            }
            this.f60548t.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketBaseFragment
    /* renamed from: i9 */
    public void mo65892i9(View rootView) {
        super.mo65892i9(rootView);
        this.f60547s = new ArrayList<>();
        C40060a.m162805a().registerObserver(this.f60549u);
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketBaseFragment
    /* renamed from: j9 */
    public void mo65893j9() {
        String strM86662E6 = C21883s.m86662E6();
        if (C26117w.m106867s(strM86662E6)) {
            return;
        }
        C33635c c33635c = new C33635c(getActivity(), new C16999a());
        c33635c.m135993D(this.f60611k);
        c33635c.m106456f(strM86662E6);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        C40060a.m162805a().unregisterObserver(this.f60549u);
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketBaseFragment, android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        RssChannelInfo rssChannelInfo = this.f60547s.get(position);
        Intent intent = new Intent(getActivity(), (Class<?>) RssChannelContentActivity.class);
        intent.putExtra("channelInfo", rssChannelInfo);
        intent.putExtra("from", "contentCenter");
        intent.putExtra("position", position);
        intent.putExtra("cataId", "-2");
        getActivity().startActivityForResult(intent, 0);
        this.f60614n.overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
        NBSActionInstrumentation.onItemClickExit();
    }
}
