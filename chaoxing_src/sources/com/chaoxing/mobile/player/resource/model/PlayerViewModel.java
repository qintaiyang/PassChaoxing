package com.chaoxing.mobile.player.resource.model;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.player.web.model.VideoSeriesInfo;
import com.chaoxing.mobile.player.web.model.VideoSeriesItem;
import com.chaoxing.video.database.SSVideoLocalVideoBean;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.chaoxing.video.document.VideoPlayRecordInfo;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.fanzhou.util.C26117w;
import com.tencent.connect.share.QzonePublish;
import de.C32518b;
import ht.C33692g;
import ht.C33693h;
import ht.C33694i;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.schedulers.C34864b;
import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mt.C37812b;
import mt.C37816f;
import o40.C38092b;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PlayerViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C20675a f75944a;

    /* renamed from: b */
    public C33693h f75945b;

    /* renamed from: c */
    public C33692g f75946c;

    /* renamed from: d */
    public C33694i f75947d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.model.PlayerViewModel$a */
    public class C20671a implements InterfaceC34352g0<Map<String, Object>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f75948a;

        public C20671a(final MutableLiveData val$data) {
            this.f75948a = val$data;
        }

        @Override // io.reactivex.InterfaceC34352g0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Map<String, Object> map) {
            this.f75948a.setValue(map);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable e11) {
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b d11) {
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.model.PlayerViewModel$b */
    public class C20672b implements InterfaceC34336c0<Map<String, Object>> {

        /* renamed from: a */
        public final /* synthetic */ String f75950a;

        public C20672b(final String val$path) {
            this.f75950a = val$path;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Map<String, Object>> emitter) throws Exception {
            boolean zM155554h = C37812b.m155547g().m155554h(this.f75950a);
            String strM155550c = this.f75950a;
            if (zM155554h) {
                strM155550c = C37812b.m155547g().m155550c(PlayerViewModel.this.getApplication(), this.f75950a);
            }
            HashMap map = new HashMap();
            map.put("isEncrypt", Boolean.valueOf(zM155554h));
            map.put(QzonePublish.PUBLISH_TO_QZONE_VIDEO_PATH, strM155550c);
            emitter.onNext(map);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.model.PlayerViewModel$c */
    public class C20673c extends Thread {
        final /* synthetic */ boolean val$isEncrypt;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.resource.model.PlayerViewModel$c$a */
        public class a implements InterfaceC33958d {
            public a() {
            }

            @Override // ie.InterfaceC33958d
            public void run() throws Throwable {
                File file = new File(C39258a.m159705g(PlayerViewModel.this.getApplication(), C39258a.f142641e, new String[0]).getDirectory(), C37816f.f139619l);
                if (file.exists() && C20673c.this.val$isEncrypt) {
                    C37812b.m155547g().m155551d(file.getAbsolutePath());
                }
            }
        }

        public C20673c(final boolean val$isEncrypt) {
            this.val$isEncrypt = val$isEncrypt;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C33968n.m137221b(new a());
        }
    }

    /* renamed from: a */
    public List<VideoItem> m81762a(List<VideoSeriesItem> seriesItems) {
        ArrayList arrayList = new ArrayList();
        if (seriesItems != null && !seriesItems.isEmpty()) {
            Iterator<VideoSeriesItem> it = seriesItems.iterator();
            while (it.hasNext()) {
                arrayList.add(m81763b(it.next()));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public VideoItem m81763b(VideoSeriesItem seriesItem) {
        VideoItem videoItem = new VideoItem((String) null);
        videoItem.setId(seriesItem.getSeriesId());
        videoItem.setName(seriesItem.getVideoName());
        VideoAddress videoAddress = new VideoAddress();
        List<ClarityItem> clarityList = seriesItem.getClarityList();
        if (clarityList == null) {
            clarityList = new ArrayList<>();
        }
        if (clarityList.isEmpty() && !C26117w.m106865q(seriesItem.getVideoUrl())) {
            ClarityItem clarityItem = new ClarityItem();
            clarityItem.setType(ClarityItem.f95263HD);
            clarityItem.setUrl(seriesItem.getVideoUrl());
            clarityItem.setClarityString(getApplication().getString(C24946R.string.clarity_HD));
            clarityList.add(clarityItem);
        }
        videoAddress.setCarityList(clarityList);
        videoItem.setAddress(videoAddress);
        return videoItem;
    }

    /* renamed from: c */
    public final SSVideoPlayListBean m81764c(VideoSeriesItem seriesItem, int playPosition, String seriesName) {
        SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
        sSVideoPlayListBean.setStrSeriesId(seriesItem.getSeriesId());
        sSVideoPlayListBean.setStrVideoId(seriesItem.getVideoId());
        sSVideoPlayListBean.setModuleId(seriesItem.getModuleId());
        sSVideoPlayListBean.setnCurrentPlay(playPosition);
        sSVideoPlayListBean.setStrVideoFileName(seriesItem.getVideoName());
        sSVideoPlayListBean.setStrVideoName(seriesName);
        return sSVideoPlayListBean;
    }

    /* renamed from: e */
    public LiveData<Map<String, Object>> m81766e(String path) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        AbstractC34882z.create(new C20672b(path)).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new C20671a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: f */
    public void m81767f(boolean isEncrypt) {
        new C20673c(isEncrypt).start();
    }

    /* renamed from: g */
    public void m81768g(VideoSeriesInfo seriesInfo) {
        this.f75945b.m136391c(seriesInfo.getSeriesid());
    }

    /* renamed from: h */
    public SSVideoLocalVideoBean m81769h(VideoSeriesItem playItem) {
        return this.f75946c.m136374j(playItem.getSeriesId());
    }

    /* renamed from: i */
    public final SSVideoPlayListBean m81770i(String seriesId) {
        C33693h c33693h = this.f75945b;
        if (c33693h == null) {
            return null;
        }
        try {
            return c33693h.m136395g(seriesId);
        } catch (SQLException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: k */
    public void m81772k(String url, LifecycleOwner owner, Observer<C32518b<VideoData>> observer) {
        this.f75944a.m81782a(url, owner, observer);
    }

    /* renamed from: l */
    public int m81773l(int setPosition, VideoSeriesInfo seriesInfo) {
        int iIntValue;
        if (setPosition > 0) {
            return setPosition;
        }
        SSVideoPlayListBean sSVideoPlayListBeanM81770i = m81770i(seriesInfo.getSeriesid());
        if (sSVideoPlayListBeanM81770i == null || (iIntValue = sSVideoPlayListBeanM81770i.getnCurrentPlay().intValue()) < 1) {
            return 1;
        }
        return iIntValue;
    }

    /* renamed from: m */
    public LiveData<List<VideoSeriesItem>> m81774m(String seriesId) {
        return this.f75944a.m81783b(seriesId);
    }

    /* renamed from: n */
    public void m81775n(String seriesId, LifecycleOwner owner, Observer<C32518b<List<VideoSeriesItem>>> observer) {
        this.f75944a.m81784c(seriesId, owner, observer);
    }

    /* renamed from: p */
    public final void m81777p(VideoSeriesItem seriesItem, int curEpisode, int totalTime, int curTime) {
        if (seriesItem == null) {
            return;
        }
        VideoPlayRecordInfo videoPlayRecordInfo = new VideoPlayRecordInfo();
        videoPlayRecordInfo.setSeriesId(seriesItem.getSeriesId());
        videoPlayRecordInfo.setVideoEpisode(curEpisode - 1);
        videoPlayRecordInfo.setTotlaLength(totalTime);
        videoPlayRecordInfo.setPlayLength(curTime);
        this.f75947d.m136419m(videoPlayRecordInfo);
    }

    /* renamed from: q */
    public void m81778q(VideoSeriesItem seriesItem, int progress, int totalTime, int videoCount, int curPosition) {
        if (seriesItem == null) {
            return;
        }
        this.f75945b.m136402o(seriesItem.getSeriesId(), curPosition, progress, progress, videoCount, seriesItem.getModuleId(), seriesItem.getVideoName());
        this.f75945b.m136403p(seriesItem.getSeriesId(), curPosition, seriesItem.getModuleId());
        m81777p(seriesItem, curPosition, totalTime, progress);
    }

    public PlayerViewModel(@NonNull Application application) {
        super(application);
        this.f75944a = new C20675a();
        this.f75945b = C33693h.m136388j(application.getApplicationContext());
        this.f75946c = C33692g.m136364m(application.getApplicationContext());
        this.f75947d = C33694i.m136407g(application.getApplicationContext());
    }

    /* renamed from: d */
    public int m81765d(VideoSeriesItem video, int position, String seriesName) {
        SSVideoPlayListBean sSVideoPlayListBeanM81770i = m81770i(video.getSeriesId());
        if (sSVideoPlayListBeanM81770i != null) {
            int iIntValue = sSVideoPlayListBeanM81770i.getnCurrentPlayTime().intValue();
            if (iIntValue < 0) {
                return 0;
            }
            return iIntValue;
        }
        m81776o(video, position, seriesName);
        return 0;
    }

    /* renamed from: j */
    public String m81771j(VideoSeriesItem playItem) {
        SSVideoLocalVideoBean sSVideoLocalVideoBeanM81769h = m81769h(playItem);
        if (sSVideoLocalVideoBeanM81769h != null && !C33960f.m137127c(sSVideoLocalVideoBeanM81769h.getLocalPath())) {
            return sSVideoLocalVideoBeanM81769h.getLocalPath();
        }
        return null;
    }

    /* renamed from: o */
    public void m81776o(VideoSeriesItem seriesItem, int playPosition, String seriesName) {
        this.f75945b.m136400m(m81764c(seriesItem, playPosition, seriesName));
    }
}
