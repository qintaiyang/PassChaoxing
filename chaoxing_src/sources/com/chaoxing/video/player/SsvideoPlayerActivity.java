package com.chaoxing.video.player;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.fanzhou.util.C26104j;
import com.iflytek.cloud.SpeechConstant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ht.C33688c;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import lt.C37558b;
import lt.C37561e;
import lt.InterfaceC37559c;
import mt.C37814d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p694jt.AbstractC35199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SsvideoPlayerActivity extends AbstractSsvideoPlayActivity {

    /* renamed from: Q1 */
    public static final String f94941Q1 = "opencource";

    /* renamed from: R1 */
    public static final String f94942R1 = "tittlevideo";

    /* renamed from: S1 */
    public static final String f94943S1 = "webapp";

    /* renamed from: J1 */
    public final String f94944J1 = SsvideoPlayerActivity.class.getSimpleName();

    /* renamed from: K1 */
    public String f94945K1 = "https://pro.superlib.com/wx/lecture/video/list?enc=%s&sid=";

    /* renamed from: L1 */
    public C24929b f94946L1;

    /* renamed from: M1 */
    public C24930c f94947M1;

    /* renamed from: N1 */
    public C24928a f94948N1;

    /* renamed from: O1 */
    public String f94949O1;

    /* renamed from: P1 */
    public AbstractC24940j f94950P1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.SsvideoPlayerActivity$a */
    public class C24928a extends Thread {
        private boolean finished = false;
        private String seriesId;

        public C24928a(String seriesJsonUrl, int resourceType) {
            this.seriesId = seriesJsonUrl;
        }

        public boolean isFinished() {
            return this.finished;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList();
            if ("gydzjc".equals(SsvideoPlayerActivity.this.f94949O1)) {
                getVideoItemInfo(this.seriesId);
            } else {
                C37561e.m154444c(String.format(AbstractSsvideoPlayActivity.f94650C1, this.seriesId), arrayList);
            }
            SsvideoPlayerActivity.this.f94690Z.m102177t(2);
            C6335d.m22919d().mo22935D("seriesJsonUrl=" + this.seriesId);
            if (this.finished) {
                return;
            }
            SsvideoPlayerActivity.this.f94688Y.obtainMessage(0, arrayList).sendToTarget();
        }

        public void setFinished(boolean finished) {
            this.finished = finished;
        }

        private void getVideoItemInfo(String url) {
            String strM155569f = C37814d.m155569f(url);
            if (strM155569f != null) {
                try {
                    JSONArray jSONArray = new JSONObject(strM155569f).getJSONArray("result");
                    if (jSONArray != null) {
                        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                            if (jSONObjectOptJSONObject != null) {
                                SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
                                sSVideoPlayListBean.setnCurrentPlay(1);
                                sSVideoPlayListBean.setnCurrentPlayTime(0);
                                sSVideoPlayListBean.setnVideoType(1);
                                sSVideoPlayListBean.setStrM3u8Url(jSONObjectOptJSONObject.getString("m3u8"));
                                sSVideoPlayListBean.setStrPlayTimes(jSONObjectOptJSONObject.getString(C33688c.d.f128922o));
                                sSVideoPlayListBean.setStrRemoteCoverUrl(jSONObjectOptJSONObject.getString("coverurl"));
                                sSVideoPlayListBean.setStrScore(jSONObjectOptJSONObject.getString(C33688c.d.f128924q));
                                sSVideoPlayListBean.setStrScoreCount(jSONObjectOptJSONObject.getString("scorecount"));
                                sSVideoPlayListBean.setStrSeriesId(jSONObjectOptJSONObject.getString("seriesid"));
                                sSVideoPlayListBean.setStrSpeaker(jSONObjectOptJSONObject.getString("owner"));
                                sSVideoPlayListBean.setStrCateId(jSONObjectOptJSONObject.getString("cateid"));
                                sSVideoPlayListBean.setStrVideoId(jSONObjectOptJSONObject.getString("id"));
                                sSVideoPlayListBean.setStrVideoName(jSONObjectOptJSONObject.getString("series"));
                                sSVideoPlayListBean.setStrVideoFileName(jSONObjectOptJSONObject.getString("title"));
                                sSVideoPlayListBean.setStrVideoRemoteUrl(jSONObjectOptJSONObject.getString("mp4"));
                                if (!this.finished) {
                                    SsvideoPlayerActivity.this.f94688Y.obtainMessage(1, sSVideoPlayListBean).sendToTarget();
                                }
                            }
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.SsvideoPlayerActivity$b */
    public class C24929b extends Thread {
        private boolean finished = false;
        private String seriesXMLUrl;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.video.player.SsvideoPlayerActivity$b$a */
        public class a implements InterfaceC37559c {
            public a() {
            }

            @Override // lt.InterfaceC37559c
            /* renamed from: a */
            public void mo102054a() {
                if (C24929b.this.finished) {
                    return;
                }
                SsvideoPlayerActivity.this.f94688Y.obtainMessage(0).sendToTarget();
            }

            @Override // lt.InterfaceC37559c
            /* renamed from: b */
            public void mo102055b(SSVideoPlayListBean playListBean) {
                if (C24929b.this.finished) {
                    return;
                }
                SsvideoPlayerActivity.this.f94688Y.obtainMessage(1, playListBean).sendToTarget();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SAXException, IOException {
            URL url;
            MalformedURLException e11;
            try {
                url = new URL(this.seriesXMLUrl);
                try {
                    C6335d.m22919d().mo22910v(SsvideoPlayerActivity.this.f94944J1, "seriesXMLUrl = " + this.seriesXMLUrl);
                } catch (MalformedURLException e12) {
                    e11 = e12;
                    e11.printStackTrace();
                    XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                    xMLReader.setContentHandler(new C37558b(new a()));
                    xMLReader.parse(new InputSource(url.openStream()));
                }
            } catch (MalformedURLException e13) {
                url = null;
                e11 = e13;
            }
            try {
                XMLReader xMLReader2 = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                xMLReader2.setContentHandler(new C37558b(new a()));
                xMLReader2.parse(new InputSource(url.openStream()));
            } catch (IOException e14) {
                e14.printStackTrace();
            } catch (ParserConfigurationException e15) {
                e15.printStackTrace();
            } catch (SAXException e16) {
                e16.printStackTrace();
            }
        }

        public C24929b(String seriesXMLUrl) {
            this.seriesXMLUrl = seriesXMLUrl;
        }

        public boolean isFinished() {
            return this.finished;
        }

        public void setFinished(boolean finished) {
            this.finished = finished;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.SsvideoPlayerActivity$c */
    public class C24930c extends Thread {
        private boolean finished = false;
        private String seriesId;

        public C24930c(String seriesJsonUrl) {
            this.seriesId = seriesJsonUrl;
        }

        public boolean isFinished() {
            return this.finished;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            List<SSVideoPlayListBean> videoItemInfoNew = getVideoItemInfoNew(this.seriesId, new ArrayList());
            SsvideoPlayerActivity.this.f94690Z.m102177t(2);
            if (this.finished) {
                return;
            }
            SsvideoPlayerActivity.this.f94688Y.obtainMessage(0, videoItemInfoNew).sendToTarget();
        }

        public void setFinished(boolean finished) {
            this.finished = finished;
        }

        public List<SSVideoPlayListBean> getVideoItemInfoNew(String url, List<SSVideoPlayListBean> playList) {
            String strM155569f = C37814d.m155569f(url);
            if (strM155569f == null) {
                return null;
            }
            try {
                JSONArray jSONArray = new JSONArray(new JSONObject(strM155569f).optString("data"));
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
                        sSVideoPlayListBean.setnCurrentPlay(1);
                        sSVideoPlayListBean.setnCurrentPlayTime(0);
                        sSVideoPlayListBean.setnVideoType(1);
                        sSVideoPlayListBean.setStrSeriesId(jSONObjectOptJSONObject.optString("sid"));
                        sSVideoPlayListBean.setStrVideoId(jSONObjectOptJSONObject.optString(SpeechConstant.ISV_VID));
                        JSONArray jSONArray2 = new JSONArray(jSONObjectOptJSONObject.optString("teachers"));
                        String strOptString = "";
                        for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArray2.optJSONObject(i12);
                            if (i12 == 0) {
                                strOptString = jSONObjectOptJSONObject2.optString("tname");
                            } else {
                                strOptString = strOptString + "," + jSONObjectOptJSONObject2.optString("tname");
                            }
                        }
                        sSVideoPlayListBean.setStrSpeaker(strOptString);
                        sSVideoPlayListBean.setStrVideoName(jSONObjectOptJSONObject.getString("sname"));
                        sSVideoPlayListBean.setStrVideoFileName(jSONObjectOptJSONObject.getString("vname"));
                        sSVideoPlayListBean.setStrVideoRemoteUrl(jSONObjectOptJSONObject.getString("httpurl"));
                        sSVideoPlayListBean.setnVideoType(1);
                        playList.add(sSVideoPlayListBean);
                        if (!this.finished) {
                            SsvideoPlayerActivity.this.f94688Y.obtainMessage(1, sSVideoPlayListBean).sendToTarget();
                        }
                    }
                }
                return playList;
            } catch (JSONException e11) {
                e11.printStackTrace();
                return playList;
            }
        }
    }

    /* renamed from: Z6 */
    public void m102050Z6(String seriesId, int resourceType) {
        C24928a c24928a = this.f94948N1;
        if (c24928a == null || c24928a.isFinished()) {
            C24928a c24928a2 = new C24928a(seriesId, resourceType);
            this.f94948N1 = c24928a2;
            c24928a2.start();
        }
    }

    /* renamed from: c7 */
    public void m102051c7(final String seriesXMLUrl) {
        C24929b c24929b = this.f94946L1;
        if (c24929b == null || c24929b.isFinished()) {
            C24929b c24929b2 = new C24929b(seriesXMLUrl);
            this.f94946L1 = c24929b2;
            c24929b2.start();
        }
    }

    /* renamed from: e7 */
    public void m102052e7(final String seriesXMLUrl) {
        C24930c c24930c = this.f94947M1;
        if (c24930c == null || c24930c.isFinished()) {
            C24930c c24930c2 = new C24930c(seriesXMLUrl);
            this.f94947M1 = c24930c2;
            c24930c2.start();
        }
    }

    /* renamed from: f7 */
    public String mo102048f7() {
        return this.f94945K1;
    }

    /* renamed from: g7 */
    public final void m102053g7() {
        VideoSeriesInfo videoSeriesInfo = (VideoSeriesInfo) this.f94686X.getSerializable("SeriesInfo");
        this.f94682V = videoSeriesInfo;
        if (videoSeriesInfo != null) {
            this.f94698c.setText(videoSeriesInfo.getTitle());
            return;
        }
        SSVideoPlayListBean sSVideoPlayListBean = (SSVideoPlayListBean) this.f94686X.getSerializable("playListBean");
        if (sSVideoPlayListBean != null) {
            VideoSeriesInfo videoSeriesInfo2 = new VideoSeriesInfo();
            this.f94682V = videoSeriesInfo2;
            videoSeriesInfo2.setSerid(sSVideoPlayListBean.getStrSeriesId());
            this.f94682V.setAbstracts(sSVideoPlayListBean.getStrAbstract());
            this.f94682V.setScore(sSVideoPlayListBean.getStrScore());
            this.f94682V.setScoreCount(sSVideoPlayListBean.getStrScoreCount());
        }
    }

    @Override // com.chaoxing.video.player.AbstractSsvideoPlayActivity, com.chaoxing.video.player.AbstractC24940j.b
    /* renamed from: A2 */
    public void mo101838A2(List<SSVideoPlayListBean> playList, VideoSeriesInfo seriesInfo, int totalPages, int nowPage) {
        super.mo101838A2(playList, seriesInfo, totalPages, nowPage);
        if (this.f94732s1 == 6) {
            this.f94734t1 = this.f94950P1.m102128c();
        }
    }

    @Override // com.chaoxing.video.player.AbstractSsvideoPlayActivity
    /* renamed from: X6 */
    public void mo101845X6() {
        super.mo101845X6();
        AbstractC24940j abstractC24940j = this.f94950P1;
        if (abstractC24940j != null) {
            abstractC24940j.m102132i(null);
        }
        C24929b c24929b = this.f94946L1;
        if (c24929b != null) {
            c24929b.setFinished(true);
        }
        C24928a c24928a = this.f94948N1;
        if (c24928a != null) {
            c24928a.setFinished(true);
        }
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.video.player.AbstractSsvideoPlayActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws NoSuchAlgorithmException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        C8163b.m31317j(getWindow(), -16777216, false);
        if ("android.intent.action.VIEW".equals(this.f94684W.getAction())) {
            this.f94672M = 2;
        } else {
            Bundle extras = this.f94684W.getExtras();
            this.f94686X = extras;
            this.f94672M = extras.getInt("videoType");
            if (this.f94684W.getIntExtra("srcType", 0) == 10) {
                SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
                sSVideoPlayListBean.setnCurrentPlay(1);
                sSVideoPlayListBean.setnCurrentPlayTime(0);
                sSVideoPlayListBean.setnVideoType(1);
                sSVideoPlayListBean.setStrSeriesId(this.f94684W.getStringExtra("seriesId"));
                String stringExtra = this.f94684W.getStringExtra("title");
                sSVideoPlayListBean.setStrVideoFileName(stringExtra);
                sSVideoPlayListBean.setStrVideoName(stringExtra);
                sSVideoPlayListBean.setStrVideoLocalPath(this.f94684W.getStringExtra("path"));
                this.f94686X.putSerializable("playListBean", sSVideoPlayListBean);
            }
        }
        int i11 = this.f94672M;
        if (i11 == 1) {
            m102053g7();
            String string = this.f94686X.getString("from");
            if (string != null && string.equals("subscription")) {
                m102050Z6(this.f94682V.getSerid(), this.f94686X.getInt("resourceType"));
            } else if ("gydzjc".equals(string)) {
                this.f94949O1 = "gydzjc";
                m102050Z6(this.f94686X.getString("videoListUrl"), 0);
            } else if (string != null && string.equals("opencource")) {
                this.f94734t1 = true;
                if (this.f94950P1 == null) {
                    C24939i c24939i = new C24939i();
                    this.f94950P1 = c24939i;
                    c24939i.m102132i(this);
                }
                this.f94950P1.m102130f(this.f94686X.getString("videoListUrl"));
            } else if (string != null && string.equals("tittlevideo")) {
                this.f94734t1 = true;
                SSVideoPlayListBean sSVideoPlayListBean2 = (SSVideoPlayListBean) this.f94686X.getSerializable("playListBean");
                ArrayList arrayList = new ArrayList();
                arrayList.add(sSVideoPlayListBean2);
                this.f94688Y.obtainMessage(0, arrayList).sendToTarget();
            } else if (string != null && string.equals("webapp")) {
                String string2 = this.f94686X.getString("videoListString");
                if (this.f94950P1 == null) {
                    C24943m c24943m = new C24943m(string2);
                    this.f94950P1 = c24943m;
                    c24943m.m102132i(this);
                }
                this.f94950P1.m102130f(null);
            } else {
                String strM106658d = C26104j.m106658d("[" + this.f94682V.getSerid() + "][video_list][0cnQ#8pEljiy3hHT&W]");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(String.format(mo102048f7(), strM106658d));
                sb2.append(this.f94682V.getSerid());
                m102052e7(sb2.toString());
            }
        } else if (i11 == 0) {
            this.f94700c1.setVisibility(8);
            String string3 = this.f94686X.getString("from");
            if (string3 != null && string3.equals("opencource")) {
                this.f94734t1 = true;
            }
            m102053g7();
            this.f94705f.setVisibility(8);
            m101840C6();
        } else if (i11 == 2) {
            this.f94705f.setVisibility(8);
            this.f94700c1.setVisibility(8);
            m101839B6();
        }
        m101844L6(AbstractC35199a.f133013a);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.video.player.AbstractSsvideoPlayActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.video.player.AbstractSsvideoPlayActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.video.player.AbstractSsvideoPlayActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
