package com.chaoxing.mobile.live;

import ae.C0133a;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.viewpager.widget.ViewPager;
import ax.C2815a;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.LiveCXIMFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.tencent.connect.common.Constants;
import de.C32518b;
import de.C32535s;
import f80.C32994e;
import h80.C33605b;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import k80.C35286a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgeAnchor;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgePagerTitleView;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p603gj.InterfaceC33361a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveChatFragment extends BaseFragment {

    /* renamed from: e */
    public View f58686e;

    /* renamed from: f */
    public LiveChatViewPager f58687f;

    /* renamed from: g */
    public MagicIndicator f58688g;

    /* renamed from: h */
    public LiveParams f58689h;

    /* renamed from: i */
    public int f58690i;

    /* renamed from: j */
    public InterfaceC16453f f58691j;

    /* renamed from: k */
    public boolean f58692k;

    /* renamed from: l */
    public boolean f58693l;

    /* renamed from: m */
    public InputMethodManager f58694m;

    /* renamed from: n */
    public int f58695n = 0;

    /* renamed from: o */
    public final List<Fragment> f58696o = new ArrayList();

    /* renamed from: p */
    public final List<String> f58697p = new ArrayList();

    /* renamed from: q */
    public final AbstractC33877a f58698q = new C16452e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatFragment$a */
    public class C16448a implements Observer<C32518b<String>> {
        public C16448a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) throws Resources.NotFoundException {
            if (stringApiResponse == null) {
                return;
            }
            if (!stringApiResponse.m132376g()) {
                if (stringApiResponse.m132373d()) {
                    LiveChatFragment liveChatFragment = LiveChatFragment.this;
                    liveChatFragment.m63594A9(liveChatFragment.f58689h);
                    return;
                }
                return;
            }
            try {
                LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(new JSONObject(Objects.toString(stringApiResponse.f125855c, "")).getString("data")).optString("description"), LiveParams.class);
                LiveChatFragment.this.f58689h.setTransferLogo(liveParams.getTransferLogo());
                LiveChatFragment.this.m63594A9(liveParams);
            } catch (JSONException e11) {
                e11.printStackTrace();
                LiveChatFragment liveChatFragment2 = LiveChatFragment.this;
                liveChatFragment2.m63594A9(liveChatFragment2.f58689h);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatFragment$b */
    public class C16449b extends C2815a<List<LiveLabel>> {
        public C16449b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatFragment$c */
    public class C16450c implements ViewPager.OnPageChangeListener {
        public C16450c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            LiveChatFragment.this.f58695n = position;
            if (LiveChatFragment.this.f58695n != 0) {
                LiveChatFragment.this.m63592y9();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatFragment$d */
    public class C16451d implements LiveCXIMFragment.InterfaceC16424j0 {
        public C16451d() {
        }

        @Override // com.chaoxing.mobile.live.LiveCXIMFragment.InterfaceC16424j0
        public String getDanMuTime() {
            return LiveChatFragment.this.f58691j != null ? LiveChatFragment.this.f58691j.mo63419a() : "";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatFragment$e */
    public class C16452e extends AbstractC33877a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.live.LiveChatFragment$e$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f58704a;

            public a(final int val$index) {
                this.f58704a = val$index;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) throws Resources.NotFoundException {
                NBSActionInstrumentation.onClickEventEnter(v11);
                LiveChatFragment.this.f58687f.setCurrentItem(this.f58704a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C16452e() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            return LiveChatFragment.this.f58696o.size();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(LiveChatFragment.this.getResources().getColor(C8207R.color.tab_live_chat)));
            linePagerIndicator.setMode(1);
            linePagerIndicator.setLineHeight(C33605b.m135900a(context, 4.0d));
            return linePagerIndicator;
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, int index) {
            BadgePagerTitleView badgePagerTitleView = new BadgePagerTitleView(context);
            SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
            simplePagerTitleView.setText((CharSequence) LiveChatFragment.this.f58697p.get(index));
            simplePagerTitleView.setTextSize(15.0f);
            simplePagerTitleView.setNormalColor(LiveChatFragment.this.getResources().getColor(C8207R.color.color_333333));
            simplePagerTitleView.setSelectedColor(LiveChatFragment.this.getResources().getColor(C8207R.color.tab_live_chat));
            simplePagerTitleView.setOnClickListener(new a(index));
            badgePagerTitleView.setInnerPagerTitleView(simplePagerTitleView);
            badgePagerTitleView.setXBadgeRule(new C35286a(BadgeAnchor.CONTENT_RIGHT, -C33605b.m135900a(context, -4.0d)));
            badgePagerTitleView.setYBadgeRule(new C35286a(BadgeAnchor.CONTENT_TOP, -20));
            badgePagerTitleView.setAutoCancelBadge(false);
            return badgePagerTitleView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatFragment$f */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface InterfaceC16453f {
        /* renamed from: a */
        String mo63419a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatFragment$g */
    public static class C16454g extends FragmentStatePagerAdapter {

        /* renamed from: a */
        public final List<Fragment> f58706a;

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f58706a.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            return this.f58706a.get(position);
        }

        public C16454g(FragmentManager fm2, List<Fragment> fragmentList) {
            super(fm2);
            this.f58706a = fragmentList;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
        }
    }

    /* renamed from: C9 */
    private void m63579C9() {
        this.f58687f = (LiveChatViewPager) this.f58686e.findViewById(C8207R.id.live_viewpager);
        this.f58688g = (MagicIndicator) this.f58686e.findViewById(C8207R.id.indicator);
    }

    /* renamed from: s9 */
    private void m63590s9(Fragment fragment, String title) {
        if (this.f58696o.size() < 5) {
            this.f58696o.add(fragment);
            this.f58697p.add(title);
        }
    }

    /* renamed from: x9 */
    private void m63591x9() {
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135220q(this.f58689h.getStreamName(), this.f58689h.getVdoid()).observe(getViewLifecycleOwner(), new C16448a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y9 */
    public void m63592y9() {
        this.f58694m.hideSoftInputFromWindow(this.f58686e.getWindowToken(), 2);
    }

    /* renamed from: B9 */
    public final void m63595B9() {
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdapter(this.f58698q);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setIndicatorOnTop(true);
        this.f58688g.setNavigator(commonNavigator);
        C32994e.m134097a(this.f58688g, this.f58687f);
        this.f58688g.m156238c(this.f58695n);
    }

    /* renamed from: E9 */
    public void m63596E9(InterfaceC16453f onLiveChatListener) {
        this.f58691j = onLiveChatListener;
    }

    /* renamed from: t9 */
    public final LiveCXIMFragment m63597t9(int showUserCount) {
        LiveCXIMFragment liveCXIMFragment = new LiveCXIMFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("liveParams", this.f58689h);
        bundle.putInt("type", this.f58690i);
        bundle.putBoolean(LiveActivity.f58546F, showUserCount == 1);
        liveCXIMFragment.setArguments(bundle);
        liveCXIMFragment.m63544pb(new C16451d());
        return liveCXIMFragment;
    }

    /* renamed from: u9 */
    public final WebAppViewerFragment m63598u9() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(0);
        webViewerParams.setUrl(C21883s.m86952Y9(this.f58689h.getStreamName()));
        return WebAppViewerFragment.m93488qa(webViewerParams);
    }

    /* renamed from: v9 */
    public final LiveIntroductionFragment m63599v9() {
        LiveIntroductionFragment liveIntroductionFragment = new LiveIntroductionFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("liveParams", this.f58689h);
        liveIntroductionFragment.setArguments(bundle);
        return liveIntroductionFragment;
    }

    /* renamed from: w9 */
    public final WebAppViewerFragment m63600w9(String labelUrl) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(0);
        webViewerParams.setUrl(labelUrl);
        return WebAppViewerFragment.m93488qa(webViewerParams);
    }

    /* renamed from: D9 */
    private boolean m63580D9(LiveParams params) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (params != null) {
            if (TextUtils.equals(params.getPuid() + "", puid)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: z9 */
    private void m63593z9() {
        boolean z11;
        if (getArguments() != null) {
            this.f58689h = (LiveParams) getArguments().getParcelable("liveParams");
            this.f58690i = getArguments().getInt("type");
        }
        String liveTitle = this.f58689h.getLiveTitle();
        String liveIntroduce = this.f58689h.getLiveIntroduce();
        boolean z12 = false;
        if (TextUtils.isEmpty(liveTitle) && TextUtils.isEmpty(liveIntroduce)) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.f58692k = z11;
        if (Constants.VIA_ACT_TYPE_NINETEEN.equals(this.f58689h.getSource()) && this.f58689h.getModeType() == 1 && !m63580D9(this.f58689h)) {
            z12 = true;
        }
        this.f58693l = z12;
        if (getContext() != null) {
            this.f58694m = (InputMethodManager) getContext().getSystemService("input_method");
        }
    }

    /* renamed from: A9 */
    public final void m63594A9(LiveParams liveParams) throws Resources.NotFoundException {
        List<LiveLabel> list;
        String string = getResources().getString(C8207R.string.live_chat);
        if (!TextUtils.isEmpty(liveParams.getChatName())) {
            string = liveParams.getChatName();
        }
        m63590s9(m63597t9(liveParams.getShowUserCountInLivingRoom()), string);
        if (this.f58693l) {
            m63590s9(m63598u9(), getResources().getString(C8207R.string.course_lesson));
        }
        if (this.f58692k) {
            String string2 = getResources().getString(C8207R.string.live_introduction);
            if (!TextUtils.isEmpty(liveParams.getIntroductionName())) {
                string2 = liveParams.getIntroductionName();
            }
            m63590s9(m63599v9(), string2);
        }
        if (!TextUtils.isEmpty(liveParams.getLabelURL()) && (list = (List) C0133a.m638c(new String(Base64.decode(liveParams.getLabelURL(), 0), StandardCharsets.UTF_8), new C16449b().m2969g())) != null) {
            for (LiveLabel liveLabel : list) {
                if (!TextUtils.isEmpty(liveLabel.getLabelUrl())) {
                    m63590s9(m63600w9(liveLabel.getLabelUrl()), liveLabel.getLabelName());
                }
            }
        }
        if (this.f58696o.size() == 1) {
            this.f58688g.setVisibility(8);
        }
        this.f58687f.setAdapter(new C16454g(getChildFragmentManager(), this.f58696o));
        this.f58687f.addOnPageChangeListener(new C16450c());
        m63595B9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f58686e = inflater.inflate(C8207R.layout.fragment_live_chat, container, false);
        m63593z9();
        m63579C9();
        m63591x9();
        View view = this.f58686e;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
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
