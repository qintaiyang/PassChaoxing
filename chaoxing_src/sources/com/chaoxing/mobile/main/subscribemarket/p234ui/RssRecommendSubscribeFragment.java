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
import com.chaoxing.mobile.main.subscribemarket.p234ui.C17010a;
import com.chaoxing.mobile.resource.C21080a;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceCloudService;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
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
import p1126yl.C41663s;
import p1135yv.InterfaceC41779f;
import p577fg.C33058b;
import sj.C40060a;
import sj.C40061b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RssRecommendSubscribeFragment extends SubscribeMarketBaseFragment implements C17010a.b {

    /* renamed from: v */
    public static final int f60581v = 0;

    /* renamed from: r */
    public String f60582r;

    /* renamed from: s */
    public List<RssChannelInfo> f60583s;

    /* renamed from: t */
    public C17010a f60584t;

    /* renamed from: u */
    public C40061b f60585u = new C17007d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.RssRecommendSubscribeFragment$a */
    public class C17004a extends C26058b {
        public C17004a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            RssRecommendSubscribeFragment.this.f60584t.notifyDataSetChanged();
            C41663s c41663s = (C41663s) obj;
            if (c41663s != null) {
                int iM168784e = c41663s.m168784e();
                RssRecommendSubscribeFragment rssRecommendSubscribeFragment = RssRecommendSubscribeFragment.this;
                if (iM168784e > rssRecommendSubscribeFragment.f60615o) {
                    rssRecommendSubscribeFragment.f60610j = false;
                } else {
                    rssRecommendSubscribeFragment.f60608h.setFooterDividersEnabled(true);
                    RssRecommendSubscribeFragment rssRecommendSubscribeFragment2 = RssRecommendSubscribeFragment.this;
                    rssRecommendSubscribeFragment2.f60608h.removeFooterView(rssRecommendSubscribeFragment2.f60605e);
                }
                RssRecommendSubscribeFragment rssRecommendSubscribeFragment3 = RssRecommendSubscribeFragment.this;
                rssRecommendSubscribeFragment3.f60615o++;
                rssRecommendSubscribeFragment3.f60616p = c41663s.m168784e();
            }
            if (RssRecommendSubscribeFragment.this.f60607g.getVisibility() == 0) {
                RssRecommendSubscribeFragment.this.f60607g.setVisibility(8);
            }
            if (RssRecommendSubscribeFragment.this.f60605e.getVisibility() == 0) {
                RssRecommendSubscribeFragment.this.f60605e.setVisibility(8);
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            RssRecommendSubscribeFragment.this.f60608h.setFooterDividersEnabled(false);
            RssRecommendSubscribeFragment rssRecommendSubscribeFragment = RssRecommendSubscribeFragment.this;
            if (rssRecommendSubscribeFragment.f60617q) {
                rssRecommendSubscribeFragment.f60607g.setVisibility(0);
                RssRecommendSubscribeFragment.this.f60617q = false;
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            RssRecommendSubscribeFragment.this.m65914o9(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.RssRecommendSubscribeFragment$b */
    public class C17005b implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ String f60587a;

        public C17005b(final String val$path) {
            this.f60587a = val$path;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f60587a);
                RssRecommendSubscribeFragment.this.f60584t.notifyDataSetChanged();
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.RssRecommendSubscribeFragment$c */
    public class C17006c implements DialogC21578r.h {

        /* renamed from: a */
        public final /* synthetic */ RssChannelInfo f60589a;

        public C17006c(final RssChannelInfo val$channelInfo) {
            this.f60589a = val$channelInfo;
        }

        @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
        /* renamed from: a */
        public void mo44002a(long folderId, Resource folder) throws Throwable {
            ResourceCloudService.BinderC20952c binderC20952c = RssRecommendSubscribeFragment.this.f60613m;
            if (binderC20952c != null) {
                binderC20952c.m82737c(this.f60589a, folderId);
            }
            C26112r.m106749c(RssRecommendSubscribeFragment.this.f60614n);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.RssRecommendSubscribeFragment$d */
    public class C17007d extends C40061b {
        public C17007d() {
        }

        @Override // sj.C40061b
        /* renamed from: b */
        public void mo65895b(IResourceInfo resourceInfo) {
            if (resourceInfo == null || !(resourceInfo instanceof RssChannelInfo)) {
                return;
            }
            RssChannelInfo rssChannelInfo = (RssChannelInfo) resourceInfo;
            String uuid = rssChannelInfo.getUuid();
            for (RssChannelInfo rssChannelInfo2 : RssRecommendSubscribeFragment.this.f60583s) {
                if (rssChannelInfo2.getUuid().equals(uuid)) {
                    rssChannelInfo2.setAddState(rssChannelInfo.getAddState());
                    RssRecommendSubscribeFragment.this.f60584t.notifyDataSetChanged();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o9 */
    public void m65914o9(Object obj) {
        RssChannelInfo rssChannelInfo = (RssChannelInfo) obj;
        this.f60584t.m65924e(rssChannelInfo);
        if (C26117w.m106865q(rssChannelInfo.getLogoUrl()) || C26117w.m106865q(rssChannelInfo.getUuid())) {
            return;
        }
        String strM4697f = C3030c.m4697f(rssChannelInfo.getLogoUrl());
        if (C26117w.m106865q(strM4697f) || new File(strM4697f).exists()) {
            return;
        }
        this.f60612l.m105607l(rssChannelInfo.getLogoUrl(), new C17005b(strM4697f));
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.C17010a.b
    /* renamed from: d0 */
    public void mo65915d0(RssChannelInfo channelInfo) {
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
        C17010a c17010a = new C17010a(this.f60614n, this.f60583s, C8207R.layout.rss_recommend_channel_list_item);
        this.f60584t = c17010a;
        c17010a.m65932m(this.f60611k);
        this.f60584t.m65935p(this);
        this.f60608h.setAdapter((ListAdapter) this.f60584t);
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.C17010a.b
    /* renamed from: m8 */
    public void mo65916m8(final RssChannelInfo channelInfo) {
        C21080a c21080a = new C21080a(this.f60614n);
        c21080a.m83132d(new C17006c(channelInfo));
        c21080a.m83140l();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != 0 || data == null) {
            return;
        }
        boolean booleanExtra = data.getBooleanExtra("isAdded", false);
        int intExtra = data.getIntExtra("position", -1);
        RssChannelInfo rssChannelInfo = (RssChannelInfo) data.getParcelableExtra("channelInfo");
        if (booleanExtra) {
            if (intExtra > -1) {
                this.f60583s.get(intExtra).setAddState(2);
            } else if (rssChannelInfo != null) {
                String uuid = rssChannelInfo.getUuid();
                Iterator<RssChannelInfo> it = this.f60583s.iterator();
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
            this.f60584t.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketBaseFragment
    /* renamed from: i9 */
    public void mo65892i9(View rootView) {
        super.mo65892i9(rootView);
        this.f60583s = new ArrayList();
        this.f60608h.addFooterView(this.f60605e);
        this.f60608h.setFooterDividersEnabled(true);
        this.f60608h.setOnScrollListener(this);
        C40060a.m162805a().registerObserver(this.f60585u);
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketBaseFragment
    /* renamed from: j9 */
    public void mo65893j9() {
        if (C26117w.m106867s(C21883s.m86662E6())) {
            return;
        }
        C33058b c33058b = new C33058b(this.f60614n);
        c33058b.mo890t(new C17004a());
        c33058b.m134322x(this.f60611k);
        c33058b.m106456f(C21883s.m86648D7());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        C40060a.m162805a().unregisterObserver(this.f60585u);
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketBaseFragment, android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        RssChannelInfo rssChannelInfo = this.f60583s.get(position);
        Intent intent = new Intent(this.f60614n, (Class<?>) RssChannelContentActivity.class);
        intent.putExtra("channelInfo", rssChannelInfo);
        intent.putExtra("from", "contentCenter");
        intent.putExtra("position", position);
        intent.putExtra("cataId", 5);
        getActivity().startActivityForResult(intent, 0);
        this.f60614n.overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
        NBSActionInstrumentation.onItemClickExit();
    }
}
