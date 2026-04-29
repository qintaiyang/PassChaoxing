package com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.KnowledgeCard;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.viewmodel.ChapterDetailViewModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.player.course.C20537a;
import com.chaoxing.mobile.player.course.CoursePlayerWithNoteActivity;
import com.chaoxing.mobile.player.course.model.CoursePlayerData;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.C23365x;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.AbstractC26089e;
import com.fanzhou.util.C26117w;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.tencent.connect.share.QzonePublish;
import de.C32518b;
import ie.C33960f;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Objects;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import p502d2.C32378c;
import p664iw.C34984t;
import p878q9.C39258a;
import p879qb.C39267b;
import p879qb.C39268c;
import p963tb.C40267b;
import p963tb.C40268c;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChapterCardFragment extends WebAppViewerFragment {

    /* renamed from: f1 */
    public ChapterDetailViewModel f21956f1;

    /* renamed from: g1 */
    public String f21957g1;

    /* renamed from: h1 */
    public String f21958h1;

    /* renamed from: i1 */
    public int f21959i1;

    /* renamed from: j1 */
    public KnowledgeCard f21960j1;

    /* renamed from: k1 */
    public boolean f21961k1;

    /* renamed from: m1 */
    public String f21963m1;

    /* renamed from: l1 */
    public boolean f21962l1 = true;

    /* renamed from: n1 */
    public int f21964n1 = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterCardFragment$a */
    public class C6959a extends C34984t {
        public C6959a(AbstractC26089e webClientCallback) {
            super(webClientCallback);
        }

        @Override // p664iw.C34984t, com.fanzhou.p295ui.AbstractC26089e
        public boolean onOverridUrlLoading(WebView webView, String url) throws UnsupportedEncodingException {
            if (C26117w.m106865q(url)) {
                return true;
            }
            if (url.startsWith("nativeapi:")) {
                String strReplace = url.replace("nativeapi:", "");
                if (C32378c.f125361d.equals(strReplace)) {
                    ChapterCardFragment.this.f21956f1.m25977N(1);
                    return true;
                }
                try {
                    ChapterCardFragment.this.m25793Cb(URLDecoder.decode(strReplace, "utf-8"));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                return true;
            }
            return super.onOverridUrlLoading(webView, url);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterCardFragment$b */
    public class C6960b implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f21966a;

        public C6960b(final String val$content) {
            this.f21966a = val$content;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response == null || !response.m132376g()) {
                return;
            }
            String str = response.f125855c;
            String strReplace = this.f21966a.replace("{javascript}", str == null ? "" : str);
            try {
                WebView webViewM106541k = ChapterCardFragment.this.m93541Z9().m106541k();
                String strM25808sb = ChapterCardFragment.this.m25808sb();
                if (C0264s.m968a(webViewM106541k)) {
                    NBSWebLoadInstrument.loadDataWithBaseURL((View) webViewM106541k, strM25808sb, strReplace, "text/html", "UTF-8", (String) null);
                } else {
                    webViewM106541k.loadDataWithBaseURL(strM25808sb, strReplace, "text/html", "UTF-8", null);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterCardFragment$c */
    public class C6961c implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f21968a;

        public C6961c(final String val$html) {
            this.f21968a = val$html;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ChapterCardFragment.this.m25803Eb(this.f21968a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterCardFragment$d */
    public class DialogInterfaceOnClickListenerC6962d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f21970a;

        /* renamed from: b */
        public final /* synthetic */ String f21971b;

        public DialogInterfaceOnClickListenerC6962d(final String val$jsonStr, final String val$comeFrom) {
            this.f21970a = val$jsonStr;
            this.f21971b = val$comeFrom;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChapterCardFragment.this.f21961k1 = true;
            ChapterCardFragment.this.m25801Bb(this.f21970a, this.f21971b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.ChapterCardFragment$e */
    public class RunnableC6963e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$jsonString;
        final /* synthetic */ String val$result;

        public RunnableC6963e(final String val$jsonString, final String val$result) {
            this.val$jsonString = val$jsonString;
            this.val$result = val$result;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = String.format("javascript:proxy_completed(%s,%s);", this.val$jsonString, this.val$result);
            WebView webViewM106541k = ChapterCardFragment.this.m93541Z9().m106541k();
            if (!C0264s.m968a(webViewM106541k)) {
                webViewM106541k.loadUrl(str);
            } else {
                NBSWebLoadInstrument.loadUrl((View) webViewM106541k, str);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0023: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:36), block:B:9:0x0023 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: tb */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m25809tb(int rawid) throws Throwable {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        InputStreamReader inputStreamReader3 = null;
        try {
            try {
                inputStreamReader = new InputStreamReader(getResources().openRawResource(rawid));
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String string = sb2.toString();
                            try {
                                inputStreamReader.close();
                                return string;
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                return string;
                            }
                        }
                        sb2.append(line);
                    }
                } catch (Exception e12) {
                    e = e12;
                    C6335d.m22919d().mo22955z(null, e);
                    if (inputStreamReader == null) {
                        return "";
                    }
                    try {
                        inputStreamReader.close();
                        return "";
                    } catch (Exception e13) {
                        e13.printStackTrace();
                        return "";
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader3 = inputStreamReader2;
                if (inputStreamReader3 != null) {
                    try {
                        inputStreamReader3.close();
                    } catch (Exception e14) {
                        e14.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e15) {
            e = e15;
            inputStreamReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (inputStreamReader3 != null) {
            }
            throw th;
        }
    }

    /* renamed from: Ab */
    public static ChapterCardFragment m25792Ab(String KnowledgeId, String cardId, int usetp) {
        ChapterCardFragment chapterCardFragment = new ChapterCardFragment();
        Bundle bundle = new Bundle();
        bundle.putString("knowledgeid", KnowledgeId);
        bundle.putString("cardid", cardId);
        bundle.putInt("usetp", usetp);
        chapterCardFragment.setArguments(bundle);
        return chapterCardFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Cb */
    public void m25793Cb(String jsonStr) {
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            if ("video".equals(jSONObject.getString("type"))) {
                String strOptString = jSONObject.optString("objectid");
                String strM159793l = this.f21956f1.m25970G().m159793l();
                long jOptLong = jSONObject.optLong(QzonePublish.PUBLISH_TO_QZONE_VIDEO_SIZE, -1L);
                if (new File(C39258a.m159707i(getContext(), "video", new String[0]).getDirectory(), strOptString + ".mp4").exists()) {
                    m25801Bb(jsonStr, strM159793l);
                    return;
                }
                if (C33960f.m137142r(this.f86062i) || this.f21961k1) {
                    m25801Bb(jsonStr, strM159793l);
                } else if (jOptLong > C28841g.f108548g) {
                    m25804Fb(jsonStr, strM159793l);
                } else {
                    m25801Bb(jsonStr, strM159793l);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: wb */
    private String m25799wb() {
        KnowledgeCard knowledgeCard = this.f21960j1;
        return knowledgeCard != null ? C26117w.m106865q(knowledgeCard.title) ? this.f21960j1.knowledgeTitile : this.f21960j1.title : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* renamed from: xb */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m25800xb() {
        int i11;
        C39267b c39267bM25970G = this.f21956f1.m25970G();
        String str = c39267bM25970G.m159802u() + "";
        KnowledgeCard knowledgeCard = this.f21960j1;
        int i12 = knowledgeCard == null ? 0 : knowledgeCard.position;
        if (Objects.equals(str, c39267bM25970G.m159800s())) {
            i11 = i12 == 0 ? -1 : 0;
        } else if (Objects.equals(str, c39267bM25970G.m159803v()) && c39267bM25970G.m159785d().cardList != null && i12 == c39267bM25970G.m159785d().cardList.size() - 1) {
            i11 = 1;
        }
        return C40492a.m164728X0(c39267bM25970G.m159792k(), c39267bM25970G.m159796o(), str, i12, 1, c39267bM25970G.m159794m(), c39267bM25970G.m159804w(), i11);
    }

    /* renamed from: Bb */
    public final void m25801Bb(String json, String comeFrom) {
        CoursePlayerData coursePlayerData = new CoursePlayerData();
        coursePlayerData.setVideoJson(json);
        coursePlayerData.setVideoTitle(m25799wb());
        coursePlayerData.setComeFrom(comeFrom);
        C12265d.m47318b().m47322e("CoursePlayer", coursePlayerData);
        Intent intent = new Intent(this.f86062i, (Class<?>) CoursePlayerWithNoteActivity.class);
        intent.putExtra("webPageId", C23365x.m93659c().m93663e(this));
        this.f86062i.startActivity(intent);
    }

    /* renamed from: Db */
    public void m25802Db(int optionType, boolean scroll, String msg) {
        this.f21964n1 = optionType;
        this.f21962l1 = scroll;
        this.f21963m1 = msg;
        if (getActivity() instanceof ChapterDetailActivity) {
            ((ChapterDetailActivity) getActivity()).m25872m6(scroll);
        }
    }

    /* renamed from: Eb */
    public void m25803Eb(String html) {
        String strReplace = m25809tb(C8207R.raw.template).replace("{domain}", C40267b.f146626p).replace("{content}", html).replace("{date}", DateUtils.getDateTimeByDay(System.currentTimeMillis()));
        if (C26117w.m106867s(strReplace)) {
            return;
        }
        m25807rb(new C6961c(html)).observe(this, new C6960b(strReplace));
    }

    /* renamed from: Fb */
    public final void m25804Fb(String jsonStr, String comeFrom) {
        CustomerDialog customerDialog = new CustomerDialog(this.f86062i);
        customerDialog.m24883z(C8207R.string.network_not_wifi_hint).m24867L(C25727R.string.dialog_network_allow, new DialogInterfaceOnClickListenerC6962d(jsonStr, comeFrom)).m24862G(C25727R.string.dialog_network_forbid, null);
        customerDialog.show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle outState) {
        outState.putString("knowledgeid", this.f21957g1);
        outState.putString("cardid", this.f21958h1);
        outState.putInt("usetp", this.f21959i1);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: pa */
    public void mo25806pa(String html) {
        KnowledgeCard knowledgeCard;
        if (!m25813zb(this.f21956f1.m25970G()) || (knowledgeCard = this.f21960j1) == null) {
            return;
        }
        m25803Eb(knowledgeCard.description);
    }

    /* renamed from: rb */
    public final LiveData<C32518b<String>> m25807rb(InterfaceC22118e callback) {
        C39267b c39267bM25970G = this.f21956f1.m25970G();
        String strM159792k = c39267bM25970G.m159792k();
        String strM159796o = c39267bM25970G.m159796o();
        String strM159802u = c39267bM25970G.m159802u();
        String str = "";
        if (this.f21960j1 != null) {
            str = this.f21960j1.f21930id + "";
        }
        String strReplace = String.format(C40492a.m164841u1(), strM159792k, strM159796o, strM159802u, str, AccountManager.m97946E().m97969F().getPuid(), c39267bM25970G.m159794m());
        if (C40268c.f146635b) {
            strReplace = strReplace.replace(C40267b.f146611a, C40267b.f146614d);
        }
        return this.f21956f1.m25972I().m25773e(m25808sb(), strReplace, this, callback);
    }

    /* renamed from: sb */
    public final String m25808sb() {
        return C40268c.f146635b ? C40267b.f146614d : C40267b.f146611a;
    }

    /* renamed from: ub */
    public int m25810ub() {
        return this.f21964n1;
    }

    /* renamed from: vb */
    public String m25811vb() {
        return this.f21963m1;
    }

    /* renamed from: yb */
    public boolean m25812yb() {
        return this.f21962l1;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void completeLive(C39268c event) {
        if (!isAdded()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (event.m159808a() != null) {
                jSONObject.put("funconfig", new JSONObject(event.m159808a().getFunconfig()));
                jSONObject.put("liveComplete", true);
            }
            m93507Ha("CLIENT_OPEN_LIVE", jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: ha */
    public void mo25805ha() {
        super.mo25805ha();
        this.f86071r.m106525H(new C6959a(this.f86057X));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        String strM25800xb;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.f21957g1 = arguments.getString("knowledgeid");
        this.f21958h1 = arguments.getString("cardid");
        this.f21959i1 = arguments.getInt("usetp");
        if (this.f21958h1 == null && savedInstanceState != null) {
            this.f21957g1 = savedInstanceState.getString("knowledgeid");
            this.f21958h1 = savedInstanceState.getString("cardid");
            this.f21959i1 = savedInstanceState.getInt("usetp");
        }
        ChapterDetailViewModel chapterDetailViewModel = (ChapterDetailViewModel) new ViewModelProvider(this.f86062i).get(ChapterDetailViewModel.class);
        this.f21956f1 = chapterDetailViewModel;
        this.f21960j1 = chapterDetailViewModel.m25971H(this.f21957g1, this.f21958h1, this.f21959i1);
        WebViewerParams webViewerParams = new WebViewerParams();
        if (m25813zb(this.f21956f1.m25970G())) {
            strM25800xb = "";
        } else {
            strM25800xb = m25800xb();
        }
        webViewerParams.setUrl(strM25800xb);
        getArguments().putString(WebAppViewerFragment.f86021C0, null);
        getArguments().putParcelable("webViewerParams", webViewerParams);
        if (getActivity() instanceof ChapterDetailActivity) {
            ((ChapterDetailActivity) getActivity()).m25871k6();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Subscribe
    public void pdateJsReceiver(C20537a dotNotice) {
        this.f86069p.post(new RunnableC6963e(dotNotice.m81325b(), dotNotice.m81324a()));
    }

    /* renamed from: zb */
    public final boolean m25813zb(C39267b dataSource) {
        KnowledgeCard knowledgeCard;
        if (dataSource.m159801t() == 1 && (knowledgeCard = this.f21960j1) != null && knowledgeCard.getUsetp() <= 0) {
            return true;
        }
        return false;
    }
}
