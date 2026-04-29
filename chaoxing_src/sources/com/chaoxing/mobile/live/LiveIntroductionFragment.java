package com.chaoxing.mobile.live;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import de.C32518b;
import de.C32535s;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p603gj.InterfaceC33361a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveIntroductionFragment extends BaseFragment {

    /* renamed from: e */
    public LiveParams f58773e;

    /* renamed from: f */
    public View f58774f;

    /* renamed from: g */
    public TextView f58775g;

    /* renamed from: h */
    public ScrollView f58776h;

    /* renamed from: i */
    public WebView f58777i;

    /* renamed from: j */
    public TextView f58778j;

    /* renamed from: k9 */
    private void m63793k9() {
        if (this.f58773e == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135220q(this.f58773e.getStreamName(), this.f58773e.getVdoid()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.live.t1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LiveIntroductionFragment.m63792j9(this.f59498a, (C32518b) obj);
            }
        });
    }

    /* renamed from: n9 */
    private void m63794n9() {
        WebView webView = (WebView) this.f58774f.findViewById(C8207R.id.live_introduction);
        this.f58777i = webView;
        webView.setBackgroundColor(0);
        WebSettings settings = this.f58777i.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j9 */
    public static /* synthetic */ void m63792j9(LiveIntroductionFragment liveIntroductionFragment, C32518b c32518b) {
        String liveIntroduceRichText;
        String liveIntroduceRichText2;
        String liveIntroduceRichText3;
        liveIntroductionFragment.getClass();
        if (c32518b != null) {
            if (c32518b.m132376g()) {
                try {
                    LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(new JSONObject((String) c32518b.f125855c).getString("data")).optString("description"), LiveParams.class);
                    liveIntroductionFragment.f58773e.setTransferLogo(liveParams.getTransferLogo());
                    if (TextUtils.isEmpty(liveParams.getLiveIntroduceRichText())) {
                        liveIntroduceRichText2 = liveParams.getLiveIntroduce();
                    } else {
                        liveIntroduceRichText2 = liveParams.getLiveIntroduceRichText();
                    }
                    liveIntroductionFragment.m63795l9(liveParams.getLiveTitle(), liveIntroduceRichText2);
                    return;
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    if (TextUtils.isEmpty(liveIntroductionFragment.f58773e.getLiveIntroduceRichText())) {
                        liveIntroduceRichText = liveIntroductionFragment.f58773e.getLiveIntroduce();
                    } else {
                        liveIntroduceRichText = liveIntroductionFragment.f58773e.getLiveIntroduceRichText();
                    }
                    liveIntroductionFragment.m63795l9(liveIntroductionFragment.f58773e.getLiveTitle(), liveIntroduceRichText);
                    return;
                }
            }
            if (c32518b.m132373d()) {
                if (TextUtils.isEmpty(liveIntroductionFragment.f58773e.getLiveIntroduceRichText())) {
                    liveIntroduceRichText3 = liveIntroductionFragment.f58773e.getLiveIntroduce();
                } else {
                    liveIntroduceRichText3 = liveIntroductionFragment.f58773e.getLiveIntroduceRichText();
                }
                liveIntroductionFragment.m63795l9(liveIntroductionFragment.f58773e.getLiveTitle(), liveIntroduceRichText3);
            }
        }
    }

    /* renamed from: l9 */
    public final void m63795l9(String title, String introduction) {
        if (TextUtils.isEmpty(title) && TextUtils.isEmpty(introduction)) {
            this.f58775g.setText(C8207R.string.attach_live);
            this.f58776h.setVisibility(8);
            this.f58778j.setVisibility(0);
            this.f58778j.setGravity(17);
            this.f58778j.setText("");
            this.f58778j.setVisibility(8);
            return;
        }
        if (TextUtils.isEmpty(title) && !TextUtils.isEmpty(introduction)) {
            this.f58775g.setText(C8207R.string.attach_live);
            this.f58776h.setVisibility(0);
            WebView webView = this.f58777i;
            if (!C0264s.m968a(webView)) {
                webView.loadDataWithBaseURL(null, introduction, "text/html", "utf-8", null);
            } else {
                NBSWebLoadInstrument.loadDataWithBaseURL((View) webView, (String) null, introduction, "text/html", "utf-8", (String) null);
            }
            this.f58778j.setVisibility(8);
            return;
        }
        if (!TextUtils.isEmpty(title) && TextUtils.isEmpty(introduction)) {
            this.f58775g.setText(title);
            this.f58776h.setVisibility(8);
            this.f58778j.setVisibility(0);
            this.f58778j.setGravity(17);
            this.f58778j.setText("");
            this.f58778j.setVisibility(8);
            return;
        }
        this.f58775g.setText(title);
        this.f58776h.setVisibility(0);
        WebView webView2 = this.f58777i;
        if (!C0264s.m968a(webView2)) {
            webView2.loadDataWithBaseURL(null, introduction, "text/html", "utf-8", null);
        } else {
            NBSWebLoadInstrument.loadDataWithBaseURL((View) webView2, (String) null, introduction, "text/html", "utf-8", (String) null);
        }
        this.f58778j.setVisibility(8);
    }

    /* renamed from: m9 */
    public final void m63796m9(LayoutInflater inflater, @Nullable ViewGroup container) {
        if (getArguments() != null) {
            this.f58773e = (LiveParams) getArguments().getParcelable("liveParams");
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_live_introduction, container, false);
        this.f58774f = viewInflate;
        this.f58775g = (TextView) viewInflate.findViewById(C8207R.id.live_title);
        this.f58776h = (ScrollView) this.f58774f.findViewById(C8207R.id.scroll_view);
        m63794n9();
        this.f58778j = (TextView) this.f58774f.findViewById(C8207R.id.live_no_introduction);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m63793k9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        m63796m9(inflater, container);
        View view = this.f58774f;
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
