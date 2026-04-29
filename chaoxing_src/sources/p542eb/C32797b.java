package p542eb;

import android.content.Context;
import com.reconova.algorithm.FaceLiveProcessor;
import com.reconova.algorithm.LiveListener;
import com.reconova.facesdk.model.RecoImage;
import com.reconova.java.FaceInitializer;
import com.reconova.processor.ImageHolder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: eb.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32797b {

    /* renamed from: a */
    public final Context f126424a;

    /* renamed from: b */
    public final FaceLiveProcessor f126425b;

    /* renamed from: b */
    public synchronized void m133337b(ImageHolder imageHolder, C32796a c32796a) {
        RecoImage recoImage = new RecoImage();
        recoImage.width = imageHolder.getWidth();
        recoImage.height = imageHolder.getHeight();
        recoImage.imagedata = imageHolder.getImageData();
        recoImage.format = 3;
        this.f126425b.detect(recoImage, c32796a);
    }

    /* renamed from: c */
    public C32801f m133338c() {
        return this.f126425b.getLiveLog();
    }

    /* renamed from: e */
    public void m133340e() {
        this.f126425b.release();
    }

    /* renamed from: f */
    public void m133341f(LiveListener liveListener) {
        this.f126425b.setLiveListener(liveListener);
    }

    /* renamed from: g */
    public void m133342g() {
        this.f126425b.start();
    }

    /* renamed from: h */
    public void m133343h() {
        this.f126425b.stop();
    }

    public C32797b(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f126424a = applicationContext;
        FaceLiveProcessor faceLiveProcessor = new FaceLiveProcessor(applicationContext);
        this.f126425b = faceLiveProcessor;
        faceLiveProcessor.setWindowTime(1000L);
        faceLiveProcessor.setRgbMsLiveScore(0.6f);
    }

    /* renamed from: a */
    public void m133336a() {
        FaceInitializer.get().init(this.f126424a);
    }

    /* renamed from: d */
    public boolean m133339d() {
        return FaceInitializer.get().isInitSuccess();
    }
}
