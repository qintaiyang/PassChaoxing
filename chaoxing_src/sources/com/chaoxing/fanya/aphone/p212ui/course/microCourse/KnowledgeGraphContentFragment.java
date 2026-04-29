package com.chaoxing.fanya.aphone.p212ui.course.microCourse;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.C0264s;
import androidx.annotation.Nullable;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.player.course.C20537a;
import com.chaoxing.mobile.player.course.CoursePlayerWithNoteActivity;
import com.chaoxing.mobile.player.course.model.CoursePlayerData;
import com.chaoxing.mobile.webapp.C23365x;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.AbstractC26089e;
import com.fanzhou.util.C26117w;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.tencent.connect.share.QzonePublish;
import ie.C33960f;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import p502d2.C32378c;
import p664iw.C34984t;
import p878q9.C39258a;
import p879qb.C39268c;
import p963tb.C40267b;
import p963tb.C40268c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class KnowledgeGraphContentFragment extends WebAppViewerFragment {

    /* renamed from: g1 */
    public String f23374g1;

    /* renamed from: f1 */
    public boolean f23373f1 = true;

    /* renamed from: h1 */
    public int f23375h1 = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.KnowledgeGraphContentFragment$a */
    public class C7334a extends C34984t {
        public C7334a(AbstractC26089e webClientCallback) {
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
                    return true;
                }
                try {
                    KnowledgeGraphContentFragment.this.m27307vb(URLDecoder.decode(strReplace, "utf-8"));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                return true;
            }
            return super.onOverridUrlLoading(webView, url);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.KnowledgeGraphContentFragment$b */
    public class DialogInterfaceOnClickListenerC7335b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f23377a;

        /* renamed from: b */
        public final /* synthetic */ String f23378b;

        public DialogInterfaceOnClickListenerC7335b(final String val$jsonStr, final String val$comeFrom) {
            this.f23377a = val$jsonStr;
            this.f23378b = val$comeFrom;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            KnowledgeGraphContentFragment.this.m27306ub(this.f23377a, this.f23378b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.KnowledgeGraphContentFragment$c */
    public class RunnableC7336c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$jsonString;
        final /* synthetic */ String val$result;

        public RunnableC7336c(final String val$jsonString, final String val$result) {
            this.val$jsonString = val$jsonString;
            this.val$result = val$result;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = String.format("javascript:proxy_completed(%s,%s);", this.val$jsonString, this.val$result);
            WebView webViewM106541k = KnowledgeGraphContentFragment.this.m93541Z9().m106541k();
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
    /* renamed from: pb */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m27304pb(int rawid) throws Throwable {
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

    /* renamed from: ob */
    private String m27303ob() {
        return C40268c.f146635b ? C40267b.f146614d : C40267b.f146611a;
    }

    /* renamed from: tb */
    public static KnowledgeGraphContentFragment m27305tb(String urlGraphNode) {
        KnowledgeGraphContentFragment knowledgeGraphContentFragment = new KnowledgeGraphContentFragment();
        Bundle bundle = new Bundle();
        bundle.putString("url", urlGraphNode);
        knowledgeGraphContentFragment.setArguments(bundle);
        return knowledgeGraphContentFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ub */
    public void m27306ub(String json, String comeFrom) {
        CoursePlayerData coursePlayerData = new CoursePlayerData();
        coursePlayerData.setVideoJson(json);
        coursePlayerData.setComeFrom(comeFrom);
        C12265d.m47318b().m47322e("CoursePlayer", coursePlayerData);
        Intent intent = new Intent(this.f86062i, (Class<?>) CoursePlayerWithNoteActivity.class);
        intent.putExtra("webPageId", C23365x.m93659c().m93663e(this));
        this.f86062i.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: vb */
    public void m27307vb(String jsonStr) {
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            if ("video".equals(jSONObject.getString("type"))) {
                String strOptString = jSONObject.optString("objectid");
                long jOptLong = jSONObject.optLong(QzonePublish.PUBLISH_TO_QZONE_VIDEO_SIZE, -1L);
                if (new File(C39258a.m159707i(getContext(), "video", new String[0]).getDirectory(), strOptString + ".mp4").exists()) {
                    m27306ub(jsonStr, ChapterDetailActivity.f21979P);
                    return;
                }
                if (C33960f.m137142r(this.f86062i)) {
                    m27306ub(jsonStr, ChapterDetailActivity.f21979P);
                } else if (jOptLong > C28841g.f108548g) {
                    m27308yb(jsonStr, ChapterDetailActivity.f21979P);
                } else {
                    m27306ub(jsonStr, ChapterDetailActivity.f21979P);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: yb */
    private void m27308yb(String jsonStr, String comeFrom) {
        CustomerDialog customerDialog = new CustomerDialog(this.f86062i);
        customerDialog.m24883z(C8207R.string.network_not_wifi_hint).m24867L(C25727R.string.dialog_network_allow, new DialogInterfaceOnClickListenerC7335b(jsonStr, comeFrom)).m24862G(C25727R.string.dialog_network_forbid, null);
        customerDialog.show();
    }

    /* renamed from: qb */
    public int m27309qb() {
        return this.f23375h1;
    }

    /* renamed from: rb */
    public String m27310rb() {
        return this.f23374g1;
    }

    /* renamed from: sb */
    public boolean m27311sb() {
        return this.f23373f1;
    }

    /* renamed from: wb */
    public void m27312wb(int optionType, boolean scroll, String msg) {
        this.f23375h1 = optionType;
        this.f23373f1 = scroll;
        this.f23374g1 = msg;
        if (getActivity() instanceof ChapterDetailActivity) {
            ((ChapterDetailActivity) getActivity()).m25872m6(scroll);
        }
    }

    /* renamed from: xb */
    public void m27313xb(String html) {
        C26117w.m106867s(m27304pb(C8207R.raw.template).replace("{domain}", C40267b.f146626p).replace("{content}", html).replace("{date}", DateUtils.getDateTimeByDay(System.currentTimeMillis())));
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
        this.f86071r.m106525H(new C7334a(this.f86057X));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String string = getArguments().getString("url");
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(string);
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
        this.f86069p.post(new RunnableC7336c(dotNotice.m81325b(), dotNotice.m81324a()));
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: pa */
    public void mo25806pa(String html) {
    }
}
