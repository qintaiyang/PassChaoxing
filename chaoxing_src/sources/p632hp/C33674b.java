package p632hp;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.search.InterfaceC22650b;
import com.chaoxing.mobile.study.home.search.SearchSourceFragment2;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.toolbar.WebToolbar;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.HomeSearchView;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import org.json.JSONException;
import org.json.JSONObject;
import sv.C40097a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_SEARCH_UNIVERSAL")
/* renamed from: hp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33674b extends AbstractC22898a {

    /* renamed from: k */
    public FrameLayout f128758k;

    /* renamed from: l */
    public HomeSearchView f128759l;

    /* renamed from: m */
    public SearchSourceFragment2 f128760m;

    /* renamed from: n */
    public WebToolbar f128761n;

    /* renamed from: o */
    public HomeSearchView.InterfaceC26066a f128762o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hp.b$a */
    public class a implements HomeSearchView.InterfaceC26066a {
        public a() {
        }

        @Override // com.fanzhou.p295ui.HomeSearchView.InterfaceC26066a
        /* renamed from: a */
        public void mo106479a(String kw2) {
            if (C33674b.this.f128760m != null) {
                C33674b.this.f128760m.m90685t9(false, kw2);
            }
            C33674b.this.m136205O();
            C33674b.this.m136206P(kw2);
        }

        @Override // com.fanzhou.p295ui.HomeSearchView.InterfaceC26066a
        /* renamed from: b */
        public void mo106480b(String kw2) {
            if (C33674b.this.f128761n != null) {
                C33674b.this.f128761n.getRightWebAction().setVisibility(8);
                C33674b.this.f128761n.getRightWebAction2().setVisibility(8);
            }
            if (C33674b.this.f128760m != null) {
                C33674b.this.f128760m.m90685t9(!C33960f.m137127c(kw2), kw2);
            }
            C33674b.this.m136207Q();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hp.b$b */
    public class b implements InterfaceC22650b {
        public b() {
        }

        @Override // com.chaoxing.mobile.study.home.search.InterfaceC22650b
        /* renamed from: a */
        public void mo90707a(String kw2) {
            C33674b.this.f128759l.setSearchKey(kw2);
            C33674b.this.m136205O();
            C33674b.this.m136206P(kw2);
        }
    }

    /* renamed from: G */
    public static /* synthetic */ void m136197G(C33674b c33674b, boolean z11) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c33674b.f128759l.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.rightMargin = (int) C6514d.m23592a(c33674b.f84530a, z11 ? 12.0f : 18.0f);
            c33674b.f128759l.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: N */
    public final void m136204N() {
        if (this.f128760m == null) {
            SearchSourceFragment2 searchSourceFragment2M90682s9 = SearchSourceFragment2.m90682s9();
            this.f128760m = searchSourceFragment2M90682s9;
            searchSourceFragment2M90682s9.m90686u9(new b());
        }
        if (this.f128760m.isAdded()) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f128758k.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) C6514d.m23592a(this.f84530a, 48.0f);
        this.f128758k.setLayoutParams(layoutParams);
        this.f128758k.setVisibility(0);
        this.f84531b.getChildFragmentManager().beginTransaction().add(C8207R.id.web_view_fragment_chat_room, this.f128760m).commitAllowingStateLoss();
    }

    /* renamed from: O */
    public final void m136205O() {
        SearchSourceFragment2 searchSourceFragment2 = this.f128760m;
        if (searchSourceFragment2 == null || !searchSourceFragment2.isAdded()) {
            return;
        }
        this.f84531b.getChildFragmentManager().beginTransaction().hide(this.f128760m).commitAllowingStateLoss();
    }

    /* renamed from: Q */
    public final void m136207Q() {
        SearchSourceFragment2 searchSourceFragment2 = this.f128760m;
        if (searchSourceFragment2 == null || !searchSourceFragment2.isAdded()) {
            return;
        }
        this.f84531b.getChildFragmentManager().beginTransaction().show(this.f128760m).commitAllowingStateLoss();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            jSONObject.optString(C40097a.c.f146145g);
            jSONObject.optString("searchTitle");
            String strOptString = jSONObject.optString("searchPlaceholderWord");
            Activity activity = this.f84530a;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            this.f84531b.mo93571s2(false);
            this.f84531b.m93559hb(true);
            if (this.f128759l == null) {
                this.f128759l = new HomeSearchView(this.f84530a);
            }
            this.f128759l.m106478b(strOptString);
            this.f128759l.setHomeSearchCallback(this.f128762o);
            this.f128761n.setLayoutLinear(true);
            this.f128761n.setOnChildLayoutStateListener(new WebToolbar.InterfaceC23362a() { // from class: hp.a
                @Override // com.chaoxing.mobile.webapp.p260ui.toolbar.WebToolbar.InterfaceC23362a
                /* renamed from: a */
                public final void mo93648a(boolean z11) {
                    C33674b.m136197G(this.f128757a, z11);
                }
            });
            this.f128761n.m93645i(this.f128759l, new LinearLayout.LayoutParams(-1, -2));
            m136204N();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C33674b(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f128762o = new a();
    }

    /* renamed from: P */
    public final void m136206P(String keyword) {
        if (!C33960f.m137127c(keyword) && this.f84533d != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("searchWord", keyword);
                this.f84533d.m106555y("CLIENT_OPEN_SEARCH_UNIVERSAL", jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: y */
    public void mo91920y(View rootView) {
        super.mo91920y(rootView);
        FrameLayout frameLayout = (FrameLayout) rootView.findViewById(C8207R.id.web_view_fragment_chat_room);
        this.f128758k = frameLayout;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(rootView.getContext());
            this.f128758k = frameLayout2;
            frameLayout2.setId(C8207R.id.web_view_fragment_chat_room);
            this.f128758k.setClickable(false);
            ((ViewGroup) rootView.findViewById(C8207R.id.web_view_fragment)).addView(this.f128758k, -1, -1);
        }
        this.f128761n = (WebToolbar) rootView.findViewById(C25727R.id.web_view_fragment_toolbar);
    }
}
