package com.chaoxing.mobile.study.home.mainpage2.video.viewmodel;

import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.webkit.layer.data.VideoData;
import eu.C32903a;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainZhiVideoDataManager {

    /* renamed from: d */
    public static volatile MainZhiVideoDataManager f83065d;

    /* renamed from: a */
    public Map<String, VideoData> f83066a = new HashMap();

    /* renamed from: b */
    public List<String> f83067b = new ArrayList();

    /* renamed from: c */
    public List<InterfaceC22516a> f83068c = new CopyOnWriteArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.viewmodel.MainZhiVideoDataManager$a */
    public interface InterfaceC22516a {
        /* renamed from: a */
        void mo89837a(String uuid, VideoData videoData);
    }

    /* renamed from: a */
    public static /* synthetic */ void m89922a(MainZhiVideoDataManager mainZhiVideoDataManager, String str, VideoData videoData) {
        mainZhiVideoDataManager.f83067b.remove(str);
        if (videoData != null) {
            mainZhiVideoDataManager.f83066a.put(str, videoData);
            mainZhiVideoDataManager.m89928g(str, videoData);
        }
    }

    /* renamed from: d */
    public static MainZhiVideoDataManager m89924d() {
        if (f83065d == null) {
            synchronized (MainZhiVideoDataManager.class) {
                try {
                    if (f83065d == null) {
                        f83065d = new MainZhiVideoDataManager();
                    }
                } finally {
                }
            }
        }
        return f83065d;
    }

    /* renamed from: c */
    public void m89925c(LifecycleOwner owner, final InterfaceC22516a OnVideoDataCallback) {
        if (owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.study.home.mainpage2.video.viewmodel.MainZhiVideoDataManager.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    MainZhiVideoDataManager.this.f83068c.remove(OnVideoDataCallback);
                    source.getLifecycle().removeObserver(this);
                }
            }
        });
        this.f83068c.add(OnVideoDataCallback);
    }

    /* renamed from: e */
    public VideoData m89926e(String uuid) {
        return this.f83066a.get(uuid);
    }

    /* renamed from: f */
    public void m89927f(VideoItem videoItem) {
        if (videoItem == null || videoItem.getAttVideoInfo() == null || !C33960f.m137137m(videoItem.getAttVideoInfo().getObjectId2())) {
            return;
        }
        final String uuid = videoItem.getUuid();
        if (this.f83067b.contains(uuid)) {
            return;
        }
        this.f83067b.add(uuid);
        C32903a.m133756g().m133763l(videoItem.getAttVideoInfo().getObjectId2(), "").observeForever(new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.video.viewmodel.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainZhiVideoDataManager.m89922a(this.f83077a, uuid, (VideoData) obj);
            }
        });
    }

    /* renamed from: g */
    public final void m89928g(String uuid, VideoData videoData) {
        for (InterfaceC22516a interfaceC22516a : this.f83068c) {
            if (interfaceC22516a != null) {
                interfaceC22516a.mo89837a(uuid, videoData);
            }
        }
    }
}
