package com.baidu.mapsdkplatform.comapi.map.p153z;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.baidu.mapapi.map.BM3DModelOptions;
import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.map.track.TraceOptions;
import com.baidu.mapapi.map.track.TraceOverlay;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.C4985b;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.C5185a0;
import com.baidu.platform.comapi.map.C5187b0;
import com.baidu.platform.comapi.map.C5218r;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.util.AbstractHandlerC5241i;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.z.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5011c {

    /* renamed from: a */
    private C5009a f14168a;

    /* renamed from: b */
    private C4985b f14169b;

    /* renamed from: c */
    private int f14170c;

    /* renamed from: d */
    private TraceAnimationListener f14171d;

    /* renamed from: f */
    private InterfaceC5010b f14173f;

    /* renamed from: g */
    private MapSurfaceView f14174g;

    /* renamed from: h */
    private MapTextureView f14175h;

    /* renamed from: e */
    private e f14172e = new e();

    /* renamed from: i */
    private volatile boolean f14176i = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$a */
    public class a implements InterfaceC5010b {
        public a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.p153z.InterfaceC5010b
        /* renamed from: a */
        public void mo15135a(TraceOverlay traceOverlay) {
            C5011c.this.m15150e(traceOverlay);
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.p153z.InterfaceC5010b
        /* renamed from: b */
        public void mo15136b(TraceOverlay traceOverlay) {
            C5011c.this.m15152a();
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.p153z.InterfaceC5010b
        /* renamed from: c */
        public void mo15137c(TraceOverlay traceOverlay) {
            C5011c.this.m15148c(traceOverlay);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ TraceOverlay f14178a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(TraceOverlay traceOverlay) {
            this.f14178a = traceOverlay;
        }

        @Override // java.lang.Runnable
        public void run() throws NoSuchAlgorithmException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C5011c.this.f14168a != null && C5011c.this.f14169b != null) {
                C5011c.this.m15149d(this.f14178a);
                C5011c.this.f14168a.m15127a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C5011c.this.f14168a.m15127a();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ TraceOverlay f14181a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(TraceOverlay traceOverlay) {
            this.f14181a = traceOverlay;
        }

        @Override // java.lang.Runnable
        public void run() throws NoSuchAlgorithmException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C5011c.this.m15149d(this.f14181a);
            C5011c.this.f14168a.m15127a();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$e */
    public class e extends AbstractHandlerC5241i {
        public e() {
            super(Looper.getMainLooper());
        }

        @Override // com.baidu.platform.comapi.util.AbstractHandlerC5241i
        /* renamed from: a */
        public void mo14528a(Message message) {
            int i11 = message.what;
            if (i11 != 65302) {
                if (i11 != 65303 || C5011c.this.f14171d == null) {
                    return;
                }
                C5011c.this.f14171d.onTraceUpdatePosition(CoordUtil.mc2ll(new GeoPoint(message.arg2 / 100.0f, message.arg1 / 100.0f)));
                return;
            }
            int i12 = message.arg1;
            if (i12 > 0 && i12 <= 1000 && C5011c.this.f14171d != null) {
                C5011c.this.f14171d.onTraceAnimationUpdate(message.arg1 / 10);
            }
            if (message.arg2 != 1 || C5011c.this.f14171d == null) {
                return;
            }
            C5011c.this.f14171d.onTraceAnimationFinish();
        }
    }

    public C5011c(MapSurfaceView mapSurfaceView) {
        this.f14170c = 1;
        if (mapSurfaceView == null) {
            return;
        }
        this.f14168a = new C5009a();
        this.f14174g = mapSurfaceView;
        this.f14169b = mapSurfaceView.getBaseMap();
        mapSurfaceView.addOverlay(this.f14168a);
        this.f14168a.SetOverlayShow(true);
        this.f14170c = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m15149d(TraceOverlay traceOverlay) throws NoSuchAlgorithmException {
        if (this.f14168a == null || traceOverlay == null) {
            return;
        }
        boolean zIsAnimate = traceOverlay.isAnimate();
        this.f14168a.m15129a(zIsAnimate, traceOverlay.getAnimationTime(), traceOverlay.getAnimationDuration(), traceOverlay.getAnimationType());
        this.f14168a.m15131b(traceOverlay.isRotateWhenTrack());
        C5218r c5218r = new C5218r(new C5185a0().m16367a(-15794282).m16369b(14));
        c5218r.m16509a(m15144b(traceOverlay));
        if (traceOverlay.isUseColorArray()) {
            c5218r.m16510a(traceOverlay.isUseColorArray());
            int[] iArrM15142a = m15142a(traceOverlay);
            for (int i11 = 0; i11 < iArrM15142a.length; i11++) {
                int i12 = iArrM15142a[i11];
                iArrM15142a[i11] = ((i12 >> 16) & 255) | ((-16777216) & i12) | ((i12 & 255) << 16) | (65280 & i12);
            }
            c5218r.m16511a(iArrM15142a);
        }
        c5218r.m16508a(new C5187b0().m16372d(-1).m16367a(traceOverlay.getColor()).m16369b(traceOverlay.getWidth()));
        c5218r.f15134c = traceOverlay.isTrackMove();
        c5218r.f15135d = traceOverlay.isPointMove();
        c5218r.f15136e = !traceOverlay.isDataReduction();
        c5218r.f15137f = !traceOverlay.isDataSmooth();
        c5218r.f15141j = traceOverlay.isTrackBloom();
        c5218r.f15142k = traceOverlay.getBloomSpeed();
        c5218r.m16484a(zIsAnimate, traceOverlay.getAnimationTime(), traceOverlay.getAnimationType());
        if (traceOverlay.getIcon() != null) {
            c5218r.f15139h = false;
            this.f14168a.setParam(m15138a(traceOverlay.getIcon().getBitmap()));
        }
        BM3DModelOptions icon3D = traceOverlay.getIcon3D();
        if (icon3D != null) {
            c5218r.f15139h = true;
            this.f14168a.setParam(m15139a(icon3D));
        }
        this.f14168a.m15130a(c5218r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m15150e(TraceOverlay traceOverlay) {
        if (traceOverlay == null || this.f14168a == null) {
            return;
        }
        if (!traceOverlay.isStatusChanged()) {
            this.f14168a.clear();
            MapTaskManager.getDefaultThreadPool().execute(new d(traceOverlay));
        } else {
            this.f14168a.m15128a(traceOverlay.isOnPause());
            this.f14168a.m15133c(true);
            MapTaskManager.getDefaultThreadPool().execute(new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m15148c(TraceOverlay traceOverlay) {
        if (traceOverlay != null && this.f14168a != null) {
            m15156d();
        }
        return false;
    }

    /* renamed from: a */
    public TraceOverlay m15151a(TraceOptions traceOptions) {
        if (traceOptions == null) {
            return null;
        }
        TraceOverlay overlay = traceOptions.getOverlay();
        overlay.mListener = this.f14173f;
        MapTaskManager.getDefaultThreadPool().execute(new b(overlay));
        return overlay;
    }

    /* renamed from: b */
    public void m15154b() {
        this.f14173f = new a();
        MessageProxy.registerMessageHandler(65302, this.f14172e);
        MessageProxy.registerMessageHandler(65303, this.f14172e);
    }

    /* renamed from: c */
    public boolean m15155c() {
        return this.f14176i;
    }

    /* renamed from: b */
    private List<GeoPoint> m15144b(TraceOverlay traceOverlay) {
        if (traceOverlay == null || traceOverlay.getPoints() == null) {
            return null;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        ArrayList arrayList = new ArrayList();
        for (LatLng latLng : traceOverlay.getPoints()) {
            arrayList.add(CoordUtil.ll2mc(latLng));
            builder.include(latLng);
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m15152a() {
        C5009a c5009a = this.f14168a;
        if (c5009a == null) {
            return;
        }
        c5009a.clear();
        this.f14168a.m15127a();
    }

    /* renamed from: a */
    private int[] m15142a(TraceOverlay traceOverlay) {
        if (traceOverlay == null || traceOverlay.getColors() == null) {
            return null;
        }
        return traceOverlay.getColors();
    }

    public C5011c(MapTextureView mapTextureView) {
        this.f14170c = 1;
        if (mapTextureView == null) {
            return;
        }
        this.f14168a = new C5009a();
        this.f14175h = mapTextureView;
        this.f14169b = mapTextureView.getBaseMap();
        mapTextureView.addOverlay(this.f14168a);
        this.f14168a.SetOverlayShow(true);
        this.f14170c = 2;
    }

    /* renamed from: a */
    public void m15153a(TraceAnimationListener traceAnimationListener) {
        this.f14171d = traceAnimationListener;
    }

    /* renamed from: a */
    private Bundle m15138a(Bitmap bitmap) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = null;
        if (bitmap == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("image_width", bitmap.getWidth());
        bundle.putInt("image_height", bitmap.getHeight());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getWidth() * bitmap.getHeight() * 4);
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        bundle.putByteArray("image_data", bArrArray);
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
        }
        if (messageDigest != null) {
            messageDigest.update(bArrArray, 0, bArrArray.length);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder("");
            for (byte b11 : bArrDigest) {
                sb2.append(Integer.toString((b11 & 255) + 256, 16).substring(1));
            }
            bundle.putString("image_hashcode", sb2.toString());
        }
        return bundle;
    }

    /* renamed from: a */
    private Bundle m15139a(BM3DModelOptions bM3DModelOptions) {
        if (bM3DModelOptions == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("icon_3D", 1);
        bundle.putInt("modelType", bM3DModelOptions.getBM3DModelType().ordinal());
        bundle.putString("modelPath", bM3DModelOptions.getModelPath());
        bundle.putString("modelName", bM3DModelOptions.getModelName());
        bundle.putFloat("scale", bM3DModelOptions.getScale());
        bundle.putBoolean("zoomFixed", bM3DModelOptions.isZoomFixed());
        bundle.putInt("yawAxis", bM3DModelOptions.getYawAxis());
        bundle.putFloat("rotateX", bM3DModelOptions.getRotateX());
        bundle.putFloat("rotateY", bM3DModelOptions.getRotateY());
        bundle.putFloat("rotateZ", bM3DModelOptions.getRotateZ());
        bundle.putFloat("offsetX", bM3DModelOptions.getOffsetX());
        bundle.putFloat("offsetY", bM3DModelOptions.getOffsetY());
        bundle.putFloat("offsetZ", bM3DModelOptions.getOffsetZ());
        if (bM3DModelOptions.isSkeletonAnimationEnable()) {
            bundle.putInt("animationIndex", bM3DModelOptions.getAnimationIndex());
            bundle.putBoolean("animationIsEnable", bM3DModelOptions.isSkeletonAnimationEnable());
            bundle.putInt("animationRepeatCount", bM3DModelOptions.getAnimationRepeatCount());
            bundle.putFloat("animationSpeed", bM3DModelOptions.getAnimationSpeed());
        }
        return bundle;
    }

    /* renamed from: d */
    public void m15156d() {
        MapTextureView mapTextureView;
        MapSurfaceView mapSurfaceView;
        MessageProxy.unRegisterMessageHandler(65302, this.f14172e);
        MessageProxy.unRegisterMessageHandler(65303, this.f14172e);
        int i11 = this.f14170c;
        if (i11 == 1 && (mapSurfaceView = this.f14174g) != null) {
            mapSurfaceView.removeOverlay(this.f14168a);
        } else if (i11 == 2 && (mapTextureView = this.f14175h) != null) {
            mapTextureView.removeOverlay(this.f14168a);
        }
        if (this.f14171d != null) {
            this.f14171d = null;
        }
        this.f14176i = true;
    }
}
