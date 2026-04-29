package com.chaoxing.mobile.player.resource.model;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.player.web.model.VideoSeriesInfo;
import com.chaoxing.mobile.player.web.model.VideoSeriesItem;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.schedulers.C34864b;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.SAXParserFactory;
import o40.C38092b;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;
import p1161zl.C41948a;
import p518dl.InterfaceC32630b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.resource.model.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20675a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.model.a$a */
    public class a extends AbstractC33340c<List<VideoSeriesItem>> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<VideoSeriesItem> mo879a(ResponseBody responseBody) throws IOException {
            return C20675a.this.m81786e(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.model.a$b */
    public class b extends AbstractC33340c<VideoData> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public VideoData mo879a(ResponseBody responseBody) throws IOException {
            return C20675a.this.m81785d(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.model.a$c */
    public class c implements InterfaceC34352g0<VideoSeriesItem> {

        /* renamed from: a */
        public final /* synthetic */ List f75955a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f75956b;

        public c(final List val$itemList, final MutableLiveData val$data) {
            this.f75955a = val$itemList;
            this.f75956b = val$data;
        }

        @Override // io.reactivex.InterfaceC34352g0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(VideoSeriesItem videoSeriesItem) {
            this.f75955a.add(videoSeriesItem);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f75956b.setValue(this.f75955a);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable e11) {
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b d11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.model.a$d */
    public class d implements InterfaceC34336c0<VideoSeriesItem> {

        /* renamed from: a */
        public final /* synthetic */ String f75958a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.resource.model.a$d$a */
        public class a implements InterfaceC20677c {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC34334b0 f75960a;

            public a(final InterfaceC34334b0 val$emitter) {
                this.f75960a = val$emitter;
            }

            @Override // com.chaoxing.mobile.player.resource.model.InterfaceC20677c
            /* renamed from: a */
            public void mo81790a() {
                this.f75960a.onComplete();
            }

            @Override // com.chaoxing.mobile.player.resource.model.InterfaceC20677c
            /* renamed from: b */
            public void mo81791b(VideoSeriesItem seriesItem) {
                this.f75960a.onNext(seriesItem);
            }
        }

        public d(final String val$seriesXMLUrl) {
            this.f75958a = val$seriesXMLUrl;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<VideoSeriesItem> emitter) throws Exception {
            URL url;
            try {
                url = new URL(this.f75958a);
            } catch (MalformedURLException e11) {
                e11.printStackTrace();
                url = null;
            }
            try {
                XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                xMLReader.setContentHandler(new C20676b(new a(emitter)));
                xMLReader.parse(new InputSource(url.openStream()));
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public void m81784c(String seriesId, LifecycleOwner owner, Observer<C32518b<List<VideoSeriesItem>>> observer) {
        ((InterfaceC32630b) C32535s.m132430b().m135176k(new a()).m135168c("https://learn.chaoxing.com").m160426g(InterfaceC32630b.class)).m132621b(String.format(InterfaceC32630b.f126018a, seriesId)).observe(owner, observer);
    }

    /* renamed from: b */
    public MutableLiveData<List<VideoSeriesItem>> m81783b(String seriesId) {
        MutableLiveData<List<VideoSeriesItem>> mutableLiveData = new MutableLiveData<>();
        AbstractC34882z.create(new d(InterfaceC32630b.f126019b + seriesId)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new c(new ArrayList(), mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: e */
    public List<VideoSeriesItem> m81786e(String json) {
        ArrayList arrayList = new ArrayList();
        if (!C33960f.m137127c(json)) {
            try {
                JSONArray jSONArray = new JSONArray(json);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        VideoSeriesItem videoSeriesItem = new VideoSeriesItem();
                        videoSeriesItem.setSeriesId(jSONObjectOptJSONObject.optString("videoDxid"));
                        videoSeriesItem.setVideoId(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                        videoSeriesItem.setVideoUrl(jSONObjectOptJSONObject.optString("movAddre"));
                        videoSeriesItem.setM3u8Url(jSONObjectOptJSONObject.optString("m3u8Addre"));
                        arrayList.add(videoSeriesItem);
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m81782a(String url, LifecycleOwner owner, Observer<C32518b<VideoData>> observer) {
        ((InterfaceC32630b) C32535s.m132430b().m135176k(new b()).m135168c("https://learn.chaoxing.com").m160426g(InterfaceC32630b.class)).m132620a(url).observe(owner, observer);
    }

    /* renamed from: d */
    public VideoData m81785d(String json) {
        if (C33960f.m137127c(json)) {
            return null;
        }
        VideoData videoData = new VideoData();
        try {
            JSONObject jSONObject = new JSONObject(json);
            int i11 = jSONObject.getInt("result");
            videoData.setResult(i11);
            if (i11 == 1) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("video");
                VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
                videoSeriesInfo.setSeriesid(jSONObjectOptJSONObject2.optString("videoid"));
                videoSeriesInfo.setTitle(jSONObjectOptJSONObject2.optString("videoname"));
                videoSeriesInfo.setSpeaker(jSONObjectOptJSONObject2.optString("lecturer"));
                videoSeriesInfo.setSpeakerPosition(jSONObjectOptJSONObject2.optString("position"));
                videoSeriesInfo.setSpeakerInstructors(jSONObjectOptJSONObject2.optString("instructors"));
                videoSeriesInfo.setSummary(jSONObjectOptJSONObject2.optString("summary"));
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("itemList");
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray != null) {
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i12);
                        if (jSONObjectOptJSONObject3 != null) {
                            VideoSeriesItem videoSeriesItem = new VideoSeriesItem();
                            videoSeriesItem.setM3u8Url(jSONObjectOptJSONObject3.optString("muepath"));
                            videoSeriesItem.setVideoId(jSONObjectOptJSONObject3.optString(C41948a.c.f152355i));
                            videoSeriesItem.setSeriesId(videoSeriesInfo.getSeriesid());
                            videoSeriesItem.setVideoName(jSONObjectOptJSONObject3.optString("itemname"));
                            videoSeriesItem.setVideoUrl(jSONObjectOptJSONObject3.optString("mpepath"));
                            videoSeriesItem.setAbstractInfo(videoSeriesInfo.getSummary());
                            videoSeriesItem.setSpeaker(videoSeriesInfo.getSpeaker());
                            arrayList.add(videoSeriesItem);
                        }
                    }
                }
                videoData.setVideo(videoSeriesInfo);
                videoData.setItemList(arrayList);
            }
            return videoData;
        } catch (Exception e11) {
            e11.printStackTrace();
            videoData.setResult(0);
            return videoData;
        }
    }
}
