package com.chaoxing.mobile.player.web;

import android.os.Handler;
import android.os.Looper;
import com.chaoxing.mobile.player.web.model.VideoSeriesExtendInfo;
import com.chaoxing.mobile.player.web.model.VideoSeriesInfo;
import com.chaoxing.mobile.player.web.model.VideoSeriesItem;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.web.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20700a {

    /* renamed from: a */
    public Handler f76030a = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.a$a */
    public class a extends Thread {
        final /* synthetic */ c val$completeListener;
        final /* synthetic */ String val$rawData;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.player.web.a$a$a, reason: collision with other inner class name */
        public class RunnableC42125a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ VideoSeriesInfo val$seriesData;
            final /* synthetic */ List val$videoList;

            public RunnableC42125a(final VideoSeriesInfo val$seriesData, final List val$videoList) {
                this.val$seriesData = val$seriesData;
                this.val$videoList = val$videoList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                c cVar = a.this.val$completeListener;
                if (cVar != null) {
                    cVar.mo81817a(this.val$seriesData, this.val$videoList);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final String val$rawData, final c val$completeListener) {
            this.val$rawData = val$rawData;
            this.val$completeListener = val$completeListener;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
                JSONObject jSONObject = new JSONObject(this.val$rawData);
                videoSeriesInfo.setTitle(jSONObject.optString("title"));
                videoSeriesInfo.setSeriesid(jSONObject.optString("seriesid"));
                if (C26117w.m106867s(videoSeriesInfo.getSeriesid())) {
                    videoSeriesInfo.setSeriesid(C26104j.m106657c(this.val$rawData));
                }
                boolean z11 = true;
                if (jSONObject.optInt("candownload") != 1) {
                    z11 = false;
                }
                videoSeriesInfo.setCanDownLoad(z11);
                videoSeriesInfo.setPlayPosition(jSONObject.optInt("playPosition"));
                videoSeriesInfo.setSummary(jSONObject.optString("introduction"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("videolist");
                if (jSONArrayOptJSONArray == null) {
                    String strOptString = jSONObject.optString("videoItemUrl");
                    if (!C26117w.m106867s(strOptString)) {
                        jSONArrayOptJSONArray = new JSONObject(C26107m.m106675h(strOptString)).optJSONArray("videolist");
                    }
                }
                C20700a.this.f76030a.post(new RunnableC42125a(videoSeriesInfo, C20700a.this.m81846e(jSONArrayOptJSONArray, videoSeriesInfo)));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.a$b */
    public class b extends Thread {
        final /* synthetic */ c val$completeListener;
        final /* synthetic */ String val$rawData;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.player.web.a$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ VideoSeriesExtendInfo val$seriesData;
            final /* synthetic */ List val$videoList;

            public a(final VideoSeriesExtendInfo val$seriesData, final List val$videoList) {
                this.val$seriesData = val$seriesData;
                this.val$videoList = val$videoList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                c cVar = b.this.val$completeListener;
                if (cVar != null) {
                    cVar.mo81817a(this.val$seriesData, this.val$videoList);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(final String val$rawData, final c val$completeListener) {
            this.val$rawData = val$rawData;
            this.val$completeListener = val$completeListener;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                VideoSeriesExtendInfo videoSeriesExtendInfo = new VideoSeriesExtendInfo();
                JSONObject jSONObject = new JSONObject(this.val$rawData);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extraInfo");
                videoSeriesExtendInfo.setTitle(jSONObjectOptJSONObject.optString("title"));
                videoSeriesExtendInfo.setSeriesid(jSONObjectOptJSONObject.optString("seriesid"));
                videoSeriesExtendInfo.setChapterId(jSONObjectOptJSONObject.optString("chapterId"));
                videoSeriesExtendInfo.setSummary(jSONObjectOptJSONObject.optString("introduction"));
                videoSeriesExtendInfo.setFrom(jSONObjectOptJSONObject.optString("from"));
                if (C26117w.m106867s(videoSeriesExtendInfo.getSeriesid())) {
                    videoSeriesExtendInfo.setSeriesid(C26104j.m106657c(this.val$rawData));
                }
                videoSeriesExtendInfo.setType(jSONObject.optInt("type"));
                videoSeriesExtendInfo.setPlayPosition(jSONObject.optInt("playPosition"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("videolist");
                if (jSONArrayOptJSONArray == null) {
                    String strOptString = jSONObject.optString("videoItemUrl");
                    if (!C26117w.m106867s(strOptString)) {
                        jSONArrayOptJSONArray = new JSONObject(C26107m.m106675h(strOptString)).optJSONArray("videolist");
                    }
                }
                C20700a.this.f76030a.post(new a(videoSeriesExtendInfo, C20700a.this.m81846e(jSONArrayOptJSONArray, videoSeriesExtendInfo)));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.a$c */
    public interface c {
        /* renamed from: a */
        void mo81817a(VideoSeriesInfo seriesInfo, List<VideoSeriesItem> videoList);
    }

    /* renamed from: c */
    public void m81844c(String rawData, c completeListener) {
        new b(rawData, completeListener).start();
    }

    /* renamed from: d */
    public void m81845d(String rawData, c completeListener) {
        new a(rawData, completeListener).start();
    }

    /* renamed from: e */
    public final List<VideoSeriesItem> m81846e(JSONArray jsonArray, VideoSeriesInfo seriesInfo) {
        ArrayList arrayList = new ArrayList();
        if (jsonArray != null) {
            for (int i11 = 0; i11 < jsonArray.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = jsonArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null) {
                    VideoSeriesItem videoSeriesItem = new VideoSeriesItem();
                    videoSeriesItem.setVideoUrl(jSONObjectOptJSONObject.optString("videopathmp4"));
                    videoSeriesItem.setM3u8Url(jSONObjectOptJSONObject.optString("videopathm3u8"));
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("clarityList");
                    videoSeriesItem.setVideoId(jSONObjectOptJSONObject.optString("videoid"));
                    ArrayList arrayList2 = new ArrayList();
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i12);
                            ClarityItem clarityItem = new ClarityItem();
                            clarityItem.setType(jSONObjectOptJSONObject2.optString("type"));
                            clarityItem.setClarityString(jSONObjectOptJSONObject2.optString("clarityString"));
                            clarityItem.setUrl(jSONObjectOptJSONObject2.optString("url"));
                            arrayList2.add(clarityItem);
                        }
                        videoSeriesItem.setClarityList(arrayList2);
                    }
                    videoSeriesItem.setVideoName(jSONObjectOptJSONObject.optString("title"));
                    videoSeriesItem.setSeriesId(seriesInfo.getSeriesid());
                    videoSeriesItem.setSubtitleUrl(jSONObjectOptJSONObject.optString("subtitleUrl"));
                    arrayList.add(videoSeriesItem);
                }
            }
        }
        return arrayList;
    }
}
