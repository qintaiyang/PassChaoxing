package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.C0264s;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.player.course.C20537a;
import com.chaoxing.mobile.player.course.CoursePlayerWithNoteActivity;
import com.chaoxing.mobile.player.course.model.CoursePlayerData;
import com.chaoxing.mobile.webapp.C23365x;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebClient;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.tencent.connect.share.QzonePublish;
import ie.C33960f;
import java.io.File;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import p878q9.C39258a;
import p879qb.C39268c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_CHAPTER_VIDEO")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22980c extends AbstractC22898a {

    /* renamed from: k */
    public boolean f84837k;

    /* renamed from: l */
    public String f84838l;

    /* renamed from: m */
    public int f84839m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.c$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f84840a;

        /* renamed from: b */
        public final /* synthetic */ String f84841b;

        public a(final String val$jsonStr, final String val$comeFrom) {
            this.f84840a = val$jsonStr;
            this.f84841b = val$comeFrom;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C22980c.this.m92237L(this.f84840a, this.f84841b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.c$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$jsonString;
        final /* synthetic */ String val$result;

        public b(final String val$jsonString, final String val$result) {
            this.val$jsonString = val$jsonString;
            this.val$result = val$result;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = String.format("javascript:proxy_completed(%s,%s);", this.val$jsonString, this.val$result);
            WebView webViewM106541k = C22980c.this.f84533d.m106541k();
            if (!C0264s.m968a(webViewM106541k)) {
                webViewM106541k.loadUrl(str);
            } else {
                NBSWebLoadInstrument.loadUrl((View) webViewM106541k, str);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void m92237L(String json, String comeFrom) {
        CoursePlayerData coursePlayerData = new CoursePlayerData();
        coursePlayerData.setVideoJson(json);
        coursePlayerData.setComeFrom(comeFrom);
        C12265d.m47318b().m47322e("CoursePlayer", coursePlayerData);
        Intent intent = new Intent(this.f84530a, (Class<?>) CoursePlayerWithNoteActivity.class);
        intent.putExtra("webPageId", C23365x.m93659c().m93663e(m91910k()));
        this.f84530a.startActivity(intent);
    }

    /* renamed from: M */
    private void m92238M(String jsonStr) {
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            if ("video".equals(jSONObject.getString("type"))) {
                String strOptString = jSONObject.optString("objectid");
                String str = ChapterDetailActivity.f21979P;
                int iOptInt = jSONObject.optInt("isfiled");
                int iOptInt2 = jSONObject.optInt("state");
                long jOptLong = jSONObject.optLong(QzonePublish.PUBLISH_TO_QZONE_VIDEO_SIZE, -1L);
                if (TextUtils.isEmpty(jSONObject.optString("clazzId"))) {
                    str = "teacher";
                }
                if (iOptInt == 1 || iOptInt2 == 1) {
                    str = ChapterDetailActivity.f21982S;
                }
                if (new File(C39258a.m159707i(m91909j(), "video", new String[0]).getDirectory(), strOptString + ".mp4").exists()) {
                    m92237L(jsonStr, str);
                    return;
                }
                if (C33960f.m137142r(this.f84530a)) {
                    m92237L(jsonStr, str);
                } else if (jOptLong > C28841g.f108548g) {
                    m92239O(jsonStr, str);
                } else {
                    m92237L(jsonStr, str);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: O */
    private void m92239O(String jsonStr, String comeFrom) {
        CustomerDialog customerDialog = new CustomerDialog(this.f84530a);
        customerDialog.m24883z(C8207R.string.network_not_wifi_hint).m24867L(C25727R.string.dialog_network_allow, new a(jsonStr, comeFrom)).m24862G(C25727R.string.dialog_network_forbid, null);
        customerDialog.show();
    }

    /* renamed from: I */
    public int m92240I() {
        return this.f84839m;
    }

    /* renamed from: J */
    public String m92241J() {
        return this.f84838l;
    }

    /* renamed from: K */
    public boolean m92242K() {
        return this.f84837k;
    }

    /* renamed from: N */
    public void m92243N(int optionType, boolean scroll, String msg) {
        this.f84839m = optionType;
        this.f84837k = scroll;
        this.f84838l = msg;
        if (m91909j() instanceof ChapterDetailActivity) {
            ((ChapterDetailActivity) m91909j()).m25872m6(scroll);
        }
    }

    public C22980c(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84837k = true;
        this.f84839m = -1;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void completeLive(C39268c event) {
        if (!m91910k().isAdded()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (event.m159808a() != null) {
                jSONObject.put("funconfig", new JSONObject(event.m159808a().getFunconfig()));
                jSONObject.put("liveComplete", true);
            }
            m91917r("CLIENT_OPEN_LIVE", jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        m92238M(value);
    }

    @Subscribe
    public void pdateJsReceiver(C20537a dotNotice) {
        m91910k().m22178i9().post(new b(dotNotice.m81325b(), dotNotice.m81324a()));
    }
}
