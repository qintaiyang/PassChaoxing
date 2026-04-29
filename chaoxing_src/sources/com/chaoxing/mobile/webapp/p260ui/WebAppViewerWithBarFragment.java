package com.chaoxing.mobile.webapp.p260ui;

import android.content.Intent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.webkit.WebView;
import android.widget.ImageView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cw.C32307c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebAppViewerWithBarFragment extends WebAppViewerFragment implements View.OnClickListener {

    /* renamed from: n1 */
    public static final String f86086n1 = "WebAppViewerWithBarFragment";

    /* renamed from: f1 */
    public C32307c f86087f1;

    /* renamed from: g1 */
    public boolean f86088g1;

    /* renamed from: h1 */
    public View f86089h1;

    /* renamed from: i1 */
    public ImageView f86090i1;

    /* renamed from: j1 */
    public ImageView f86091j1;

    /* renamed from: k1 */
    public ImageView f86092k1;

    /* renamed from: l1 */
    public ImageView f86093l1;

    /* renamed from: m1 */
    public ImageView f86094m1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppViewerWithBarFragment$a */
    public class ViewOnClickListenerC23337a implements View.OnClickListener {
        public ViewOnClickListenerC23337a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            WebAppViewerWithBarFragment.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppViewerWithBarFragment$b */
    public class ViewOnClickListenerC23338b implements View.OnClickListener {
        public ViewOnClickListenerC23338b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(WebAppViewerWithBarFragment.this.f86070q.getHomeAction());
            intent.setFlags(67108864);
            intent.addFlags(536870912);
            WebAppViewerWithBarFragment.this.startActivity(intent);
            String homeBroadcastAction = WebAppViewerWithBarFragment.this.f86070q.getHomeBroadcastAction();
            if (!C26115u.m106829l(homeBroadcastAction)) {
                WebAppViewerWithBarFragment.this.getActivity().sendBroadcast(new Intent(homeBroadcastAction));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: nb */
    public static WebAppViewerWithBarFragment m93588nb(WebViewerParams webViewerParams) {
        WebAppViewerWithBarFragment webAppViewerWithBarFragment = new WebAppViewerWithBarFragment();
        WebAppViewerFragment.m93482ea(webAppViewerWithBarFragment, webViewerParams);
        return webAppViewerWithBarFragment;
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: S9 */
    public int mo46778S9() {
        return C8207R.layout.fragment_web_app_viewer_with_bar;
    }

    /* renamed from: mb */
    public RssFavoriteInfo m93589mb() {
        if (this.f86070q.getUrl() == null) {
            return null;
        }
        RssFavoriteInfo rssFavoriteInfo = new RssFavoriteInfo();
        rssFavoriteInfo.setNewsId(Math.abs(this.f86070q.getUrl().hashCode()) + "");
        rssFavoriteInfo.setTitle(this.f86070q.getTitle());
        rssFavoriteInfo.setDetailUrl(this.f86070q.getUrl());
        rssFavoriteInfo.setResourceType(this.f86070q.getFavoritesType());
        return rssFavoriteInfo;
    }

    /* renamed from: ob */
    public void m93590ob(boolean favorite) {
        if (favorite) {
            this.f86088g1 = true;
            this.f86092k1.setImageResource(C8207R.drawable.rss_collected);
            C6518a.m23606k(getActivity(), getActivity().getString(C8207R.string.message_add_to_favorite)).m23623s();
        } else {
            this.f86088g1 = false;
            this.f86092k1.setImageResource(C8207R.drawable.rss_uncollected);
            C6518a.m23606k(getActivity(), getActivity().getString(C8207R.string.message_remove_from_favorite)).m23623s();
        }
    }

    /* renamed from: pb */
    public void m93591pb() {
        View view;
        if (this.f86070q.getUrl() == null || this.f86070q.getUrl().trim().equals("") || (view = this.f86063j) == null) {
            return;
        }
        if (this.f86089h1 == null) {
            View viewFindViewById = view.findViewById(C8207R.id.bottom_bar);
            this.f86089h1 = viewFindViewById;
            if (viewFindViewById == null) {
                return;
            }
            ImageView imageView = (ImageView) viewFindViewById.findViewById(C8207R.id.ivTextSize);
            this.f86090i1 = imageView;
            imageView.setOnClickListener(this);
            ImageView imageView2 = (ImageView) this.f86089h1.findViewById(C8207R.id.ivShare);
            this.f86091j1 = imageView2;
            imageView2.setOnClickListener(this);
            ImageView imageView3 = (ImageView) this.f86089h1.findViewById(C8207R.id.ivFavourites);
            this.f86092k1 = imageView3;
            imageView3.setOnClickListener(this);
            this.f86093l1 = (ImageView) this.f86089h1.findViewById(C8207R.id.ivBarBack);
            this.f86094m1 = (ImageView) this.f86089h1.findViewById(C8207R.id.ivBarHome);
            String str = Math.abs(this.f86070q.getUrl().hashCode()) + "";
            C32307c c32307cM131657h = C32307c.m131657h();
            this.f86087f1 = c32307cM131657h;
            if (c32307cM131657h.m131670n(str)) {
                this.f86088g1 = true;
                this.f86092k1.setImageResource(C8207R.drawable.rss_collected);
            } else {
                this.f86088g1 = false;
                this.f86092k1.setImageResource(C8207R.drawable.rss_uncollected);
            }
        }
        this.f86093l1.setOnClickListener(new ViewOnClickListenerC23337a());
        this.f86094m1.setOnClickListener(new ViewOnClickListenerC23338b());
        this.f86089h1.setVisibility(0);
        View view2 = this.f86089h1;
        view2.startAnimation(AnimationUtils.loadAnimation(view2.getContext(), C8207R.anim.slide_in_bottom));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() != C8207R.id.ivTextSize && v11.getId() == C8207R.id.ivFavourites) {
            if (this.f86088g1) {
                this.f86087f1.m131661d(m93589mb());
                m93590ob(false);
            } else if (!C26115u.m106829l(this.f86070q.getUrl())) {
                this.f86087f1.m131658a(m93589mb());
                m93590ob(true);
            } else {
                C6518a.m23606k(getActivity(), "内容为空，暂不支持收藏").m23623s();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: ya */
    public void mo46330ya(WebView view, String url) {
        super.mo46330ya(view, url);
        m93591pb();
    }
}
