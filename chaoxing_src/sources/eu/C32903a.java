package eu;

import android.app.Application;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.videoplayer.cache2.VideoCache;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.webkit.layer.data.VideoData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import okhttp3.ResponseBody;
import p047bk.C2987b;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41243d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p897qt.C39321a;
import p961t9.C40262a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: eu.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32903a {

    /* renamed from: b */
    public static volatile C32903a f126791b;

    /* renamed from: a */
    public List<VideoData> f126792a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eu.a$a */
    public class a implements InterfaceC39210l<CallData<VideoData>, VideoData> {
        public a() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoData invoke(CallData<VideoData> input) {
            return (input == null || !input.isSuccess()) ? new VideoData() : input.getData();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: eu.a$b */
    public class b implements InterfaceC40731c<VideoData> {

        /* renamed from: a */
        public final /* synthetic */ Context f126794a;

        /* renamed from: b */
        public final /* synthetic */ String f126795b;

        public b(final Context val$context, final String val$objectId) {
            this.f126794a = val$context;
            this.f126795b = val$objectId;
        }

        /* renamed from: a */
        public VideoData m133767a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            VideoData videoDataM133755e = C32903a.m133755e(C39321a.m160038d().m160043f(this.f126794a, this.f126795b));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return videoDataM133755e;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ VideoData doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            VideoData videoDataM133767a = m133767a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return videoDataM133767a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eu.a$c */
    public class c implements Observer<C32518b<CloudMediaResponse>> {

        /* renamed from: a */
        public final /* synthetic */ String f126797a;

        /* renamed from: b */
        public final /* synthetic */ String f126798b;

        /* renamed from: c */
        public final /* synthetic */ MutableLiveData f126799c;

        public c(final String val$objectId, final String val$resId, final MutableLiveData val$videoDataLiveData) {
            this.f126797a = val$objectId;
            this.f126798b = val$resId;
            this.f126799c = val$videoDataLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudMediaResponse> apiResponse) {
            if (apiResponse.m132376g()) {
                VideoData videoDataM133765n = C32903a.this.m133765n(apiResponse.f125855c, this.f126797a, this.f126798b);
                if (videoDataM133765n.getResult() == 1) {
                    C32903a.this.f126792a.add(videoDataM133765n);
                }
                this.f126799c.postValue(videoDataM133765n);
                return;
            }
            if (apiResponse.m132373d()) {
                this.f126799c.postValue(C32903a.this.m133758f(""));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eu.a$d */
    public class d extends AbstractC33340c<CloudMediaResponse> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudMediaResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudMediaResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudMediaResponse.class);
        }
    }

    /* renamed from: e */
    public static VideoData m133755e(VideoCache videoCache) {
        List<ClarityItem> carityList;
        if (videoCache == null || C33960f.m137127c(videoCache.getData())) {
            return null;
        }
        VideoItem videoItem = (VideoItem) C40262a.m163448a(videoCache.getData(), VideoItem.class);
        if (videoItem.getAddress() == null || (carityList = videoItem.getAddress().getCarityList()) == null || carityList.isEmpty()) {
            return null;
        }
        String url = "";
        String url2 = "";
        String url3 = url2;
        for (ClarityItem clarityItem : carityList) {
            if (Objects.equals(clarityItem.getType(), ClarityItem.f95263HD)) {
                url = clarityItem.getUrl();
            } else if (Objects.equals(clarityItem.getType(), ClarityItem.f95264MD)) {
                url2 = clarityItem.getUrl();
            } else if (Objects.equals(clarityItem.getType(), ClarityItem.f95265SD)) {
                url3 = clarityItem.getUrl();
            }
        }
        if (C33960f.m137127c(url) && C33960f.m137127c(url2) && C33960f.m137127c(url3)) {
            return null;
        }
        VideoData videoData = new VideoData();
        videoData.setResult(1);
        videoData.setObjectid(videoCache.getObjectId());
        videoData.setHd(url);
        videoData.setMd(url2);
        videoData.setSd(url3);
        videoData.setTimeTag(Long.valueOf(System.currentTimeMillis()));
        return videoData;
    }

    /* renamed from: i */
    public final File m133760i(AttVideo attVideo) {
        if (attVideo == null) {
            return null;
        }
        String file_path = attVideo.getFile_path();
        if (!C26117w.m106867s(file_path)) {
            File file = new File(file_path);
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }

    /* renamed from: g */
    public static C32903a m133756g() {
        if (f126791b == null) {
            synchronized (C32903a.class) {
                try {
                    if (f126791b == null) {
                        f126791b = new C32903a();
                    }
                } finally {
                }
            }
        }
        return f126791b;
    }

    /* renamed from: d */
    public void m133757d() {
        this.f126792a.clear();
        f126791b = null;
    }

    /* renamed from: f */
    public final VideoData m133758f(String errorMsg) {
        VideoData videoData = new VideoData();
        if (C33960f.m137127c(errorMsg)) {
            errorMsg = "暂时无法播放，请稍后再试!";
        }
        videoData.setMsg(errorMsg);
        return videoData;
    }

    /* renamed from: j */
    public LiveData<VideoData> m133761j(Attachment attachment, boolean useCache) {
        String str;
        String str2;
        String str3;
        String str4;
        int i11;
        String fileId;
        String resid;
        int isMirror;
        String mirrorConfig;
        String fid;
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (attachment.getAtt_video() != null) {
            AttVideo att_video = attachment.getAtt_video();
            File fileM133760i = m133760i(att_video);
            if (ClassCastScreenManager.m101093h().m101129m() != 1 && fileM133760i != null && fileM133760i.exists()) {
                String str5 = "file://" + fileM133760i.getAbsolutePath();
                VideoData videoData = new VideoData();
                videoData.setResult(1);
                videoData.setHd(str5);
                mutableLiveData.postValue(videoData);
                return mutableLiveData;
            }
            fileId = att_video.getObjectId2();
            resid = att_video.getResid();
            isMirror = att_video.getIsMirror();
            mirrorConfig = att_video.getMirrorConfig();
            fid = att_video.getFid();
        } else {
            if (attachment.getAtt_clouddisk() == null) {
                str = "";
                str2 = str;
                str3 = str2;
                str4 = str3;
                i11 = 0;
                Application applicationM30979m = C8104e.m30969l().m30979m();
                return (useCache || C33960f.m137136l(applicationM30979m)) ? m133764m(str, str2, i11, str3, str4) : m133762k(applicationM30979m, str);
            }
            AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
            fileId = att_clouddisk.getFileId();
            resid = att_clouddisk.getResid();
            isMirror = att_clouddisk.getIsMirror();
            mirrorConfig = att_clouddisk.getMirrorConfig();
            fid = att_clouddisk.getFid();
        }
        str4 = fid;
        str = fileId;
        str2 = resid;
        i11 = isMirror;
        str3 = mirrorConfig;
        Application applicationM30979m2 = C8104e.m30969l().m30979m();
        if (useCache) {
        }
    }

    /* renamed from: k */
    public final LiveData<VideoData> m133762k(Context context, String objectId) {
        return Transformations.map(C40729a.m165577c(new b(context, objectId)).execute(), new a());
    }

    /* renamed from: m */
    public LiveData<VideoData> m133764m(String objectId, String resId, int isMirror, String mirrorConfig, String fid) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (C33960f.m137129e(resId) && C33960f.m137129e(objectId)) {
            return mutableLiveData;
        }
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(fid, isMirror, mirrorConfig)).m135176k(new d()).m135168c(C2987b.m4497r(fid, isMirror, mirrorConfig)).m160426g(InterfaceC35306b.class)).m140610x0(AccountManager.m97946E().m97969F().getPuid(), resId, objectId).observeForever(new c(objectId, resId, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: n */
    public final VideoData m133765n(CloudMediaResponse data, String objectId, String resId) {
        if (data == null) {
            return m133758f("");
        }
        CloudVideoObject data2 = data.getData();
        if (data2 == null || (C33960f.m137127c(data2.getHd()) && C33960f.m137127c(data2.getSd()) && C33960f.m137127c(data2.getMd()))) {
            return m133758f(data.getMsg());
        }
        VideoData videoData = new VideoData();
        String sd2 = C33960f.m137127c(data2.getHd()) ? data2.getSd() : data2.getHd();
        videoData.setResult(1);
        videoData.setObjectid(objectId);
        videoData.setResId(resId);
        videoData.setHd(sd2);
        videoData.setMd(data2.getMd());
        videoData.setSd(data2.getSd());
        videoData.setTimeTag(Long.valueOf(System.currentTimeMillis()));
        return videoData;
    }

    /* renamed from: h */
    public final VideoData m133759h(String objectId, String resId) {
        if (C33960f.m137127c(objectId) && C33960f.m137127c(resId)) {
            return null;
        }
        Iterator<VideoData> it = this.f126792a.iterator();
        while (it.hasNext()) {
            VideoData next = it.next();
            if (C26117w.m106852d(objectId, next.getObjectid()) || C26117w.m106852d(resId, next.getResId())) {
                if (System.currentTimeMillis() - next.getTimeTag().longValue() < 3600000) {
                    return next;
                }
                it.remove();
                return null;
            }
        }
        return null;
    }

    /* renamed from: l */
    public LiveData<VideoData> m133763l(String objectId, String resId) {
        return m133764m(objectId, resId, 0, "", AccountManager.m97946E().m97969F().getFid());
    }
}
