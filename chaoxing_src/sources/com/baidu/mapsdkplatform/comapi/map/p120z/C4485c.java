package com.baidu.mapsdkplatform.comapi.map.p120z;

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
import com.baidu.mapsdkplatform.comapi.map.C4459b;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.C4659a0;
import com.baidu.platform.comapi.map.C4661b0;
import com.baidu.platform.comapi.map.C4692r;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.util.AbstractHandlerC4715i;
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
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.z.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4485c {

    /* renamed from: a */
    private C4483a f12441a;

    /* renamed from: b */
    private C4459b f12442b;

    /* renamed from: c */
    private int f12443c;

    /* renamed from: d */
    private TraceAnimationListener f12444d;

    /* renamed from: f */
    private InterfaceC4484b f12446f;

    /* renamed from: g */
    private MapSurfaceView f12447g;

    /* renamed from: h */
    private MapTextureView f12448h;

    /* renamed from: e */
    private e f12445e = new e();

    /* renamed from: i */
    private volatile boolean f12449i = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$a */
    public class a implements InterfaceC4484b {
        public a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.p120z.InterfaceC4484b
        /* renamed from: a */
        public void mo11854a(TraceOverlay traceOverlay) {
            C4485c.this.m11869e(traceOverlay);
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.p120z.InterfaceC4484b
        /* renamed from: b */
        public void mo11855b(TraceOverlay traceOverlay) {
            C4485c.this.m11871a();
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.p120z.InterfaceC4484b
        /* renamed from: c */
        public void mo11856c(TraceOverlay traceOverlay) {
            C4485c.this.m11867c(traceOverlay);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ TraceOverlay f12451a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(TraceOverlay traceOverlay) {
            this.f12451a = traceOverlay;
        }

        @Override // java.lang.Runnable
        public void run() throws NoSuchAlgorithmException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C4485c.this.f12441a != null && C4485c.this.f12442b != null) {
                C4485c.this.m11868d(this.f12451a);
                C4485c.this.f12441a.m11846a();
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
            C4485c.this.f12441a.m11846a();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ TraceOverlay f12454a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(TraceOverlay traceOverlay) {
            this.f12454a = traceOverlay;
        }

        @Override // java.lang.Runnable
        public void run() throws NoSuchAlgorithmException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4485c.this.m11868d(this.f12454a);
            C4485c.this.f12441a.m11846a();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$e */
    public class e extends AbstractHandlerC4715i {
        public e() {
            super(Looper.getMainLooper());
        }

        @Override // com.baidu.platform.comapi.util.AbstractHandlerC4715i
        /* renamed from: a */
        public void mo11247a(Message message) {
            int i9 = message.what;
            if (i9 != 65302) {
                if (i9 != 65303 || C4485c.this.f12444d == null) {
                    return;
                }
                C4485c.this.f12444d.onTraceUpdatePosition(CoordUtil.mc2ll(new GeoPoint(message.arg2 / 100.0f, message.arg1 / 100.0f)));
                return;
            }
            int i10 = message.arg1;
            if (i10 > 0 && i10 <= 1000 && C4485c.this.f12444d != null) {
                C4485c.this.f12444d.onTraceAnimationUpdate(message.arg1 / 10);
            }
            if (message.arg2 != 1 || C4485c.this.f12444d == null) {
                return;
            }
            C4485c.this.f12444d.onTraceAnimationFinish();
        }
    }

    public C4485c(MapSurfaceView mapSurfaceView) {
        this.f12443c = 1;
        if (mapSurfaceView == null) {
            return;
        }
        this.f12441a = new C4483a();
        this.f12447g = mapSurfaceView;
        this.f12442b = mapSurfaceView.getBaseMap();
        mapSurfaceView.addOverlay(this.f12441a);
        this.f12441a.SetOverlayShow(true);
        this.f12443c = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m11868d(TraceOverlay traceOverlay) throws NoSuchAlgorithmException {
        if (this.f12441a == null || traceOverlay == null) {
            return;
        }
        boolean zIsAnimate = traceOverlay.isAnimate();
        this.f12441a.m11848a(zIsAnimate, traceOverlay.getAnimationTime(), traceOverlay.getAnimationDuration(), traceOverlay.getAnimationType());
        this.f12441a.m11850b(traceOverlay.isRotateWhenTrack());
        C4692r c4692r = new C4692r(new C4659a0().m13086a(-15794282).m13088b(14));
        c4692r.m13228a(m11863b(traceOverlay));
        if (traceOverlay.isUseColorArray()) {
            c4692r.m13229a(traceOverlay.isUseColorArray());
            int[] iArrM11861a = m11861a(traceOverlay);
            for (int i9 = 0; i9 < iArrM11861a.length; i9++) {
                int i10 = iArrM11861a[i9];
                iArrM11861a[i9] = ((i10 >> 16) & 255) | ((-16777216) & i10) | ((i10 & 255) << 16) | (65280 & i10);
            }
            c4692r.m13230a(iArrM11861a);
        }
        c4692r.m13227a(new C4661b0().m13091d(-1).m13086a(traceOverlay.getColor()).m13088b(traceOverlay.getWidth()));
        c4692r.f13407c = traceOverlay.isTrackMove();
        c4692r.f13408d = traceOverlay.isPointMove();
        c4692r.f13409e = !traceOverlay.isDataReduction();
        c4692r.f13410f = !traceOverlay.isDataSmooth();
        c4692r.f13414j = traceOverlay.isTrackBloom();
        c4692r.f13415k = traceOverlay.getBloomSpeed();
        c4692r.m13203a(zIsAnimate, traceOverlay.getAnimationTime(), traceOverlay.getAnimationType());
        if (traceOverlay.getIcon() != null) {
            c4692r.f13412h = false;
            this.f12441a.setParam(m11857a(traceOverlay.getIcon().getBitmap()));
        }
        BM3DModelOptions icon3D = traceOverlay.getIcon3D();
        if (icon3D != null) {
            c4692r.f13412h = true;
            this.f12441a.setParam(m11858a(icon3D));
        }
        this.f12441a.m11849a(c4692r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m11869e(TraceOverlay traceOverlay) {
        if (traceOverlay == null || this.f12441a == null) {
            return;
        }
        if (!traceOverlay.isStatusChanged()) {
            this.f12441a.clear();
            MapTaskManager.getDefaultThreadPool().execute(new d(traceOverlay));
        } else {
            this.f12441a.m11847a(traceOverlay.isOnPause());
            this.f12441a.m11852c(true);
            MapTaskManager.getDefaultThreadPool().execute(new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m11867c(TraceOverlay traceOverlay) {
        if (traceOverlay != null && this.f12441a != null) {
            m11875d();
        }
        return false;
    }

    /* renamed from: a */
    public TraceOverlay m11870a(TraceOptions traceOptions) {
        if (traceOptions == null) {
            return null;
        }
        TraceOverlay overlay = traceOptions.getOverlay();
        overlay.mListener = this.f12446f;
        MapTaskManager.getDefaultThreadPool().execute(new b(overlay));
        return overlay;
    }

    /* renamed from: b */
    public void m11873b() {
        this.f12446f = new a();
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_PROGRESS, this.f12445e);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_POSITION, this.f12445e);
    }

    /* renamed from: c */
    public boolean m11874c() {
        return this.f12449i;
    }

    /* renamed from: b */
    private List<GeoPoint> m11863b(TraceOverlay traceOverlay) {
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
    public void m11871a() {
        C4483a c4483a = this.f12441a;
        if (c4483a == null) {
            return;
        }
        c4483a.clear();
        this.f12441a.m11846a();
    }

    /* renamed from: a */
    private int[] m11861a(TraceOverlay traceOverlay) {
        if (traceOverlay == null || traceOverlay.getColors() == null) {
            return null;
        }
        return traceOverlay.getColors();
    }

    public C4485c(MapTextureView mapTextureView) throws JSONException {
        this.f12443c = 1;
        if (mapTextureView == null) {
            return;
        }
        this.f12441a = new C4483a();
        this.f12448h = mapTextureView;
        this.f12442b = mapTextureView.getBaseMap();
        mapTextureView.addOverlay(this.f12441a);
        this.f12441a.SetOverlayShow(true);
        this.f12443c = 2;
    }

    /* renamed from: a */
    public void m11872a(TraceAnimationListener traceAnimationListener) {
        this.f12444d = traceAnimationListener;
    }

    /* renamed from: a */
    private Bundle m11857a(Bitmap bitmap) throws NoSuchAlgorithmException {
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
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
        }
        if (messageDigest != null) {
            messageDigest.update(bArrArray, 0, bArrArray.length);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder("");
            for (byte b2 : bArrDigest) {
                sb.append(Integer.toString((b2 & 255) + 256, 16).substring(1));
            }
            bundle.putString("image_hashcode", sb.toString());
        }
        return bundle;
    }

    /* renamed from: a */
    private Bundle m11858a(BM3DModelOptions bM3DModelOptions) {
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
    public void m11875d() {
        MapTextureView mapTextureView;
        MapSurfaceView mapSurfaceView;
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_PROGRESS, this.f12445e);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_POSITION, this.f12445e);
        int i9 = this.f12443c;
        if (i9 == 1 && (mapSurfaceView = this.f12447g) != null) {
            mapSurfaceView.removeOverlay(this.f12441a);
        } else if (i9 == 2 && (mapTextureView = this.f12448h) != null) {
            mapTextureView.removeOverlay(this.f12441a);
        }
        if (this.f12444d != null) {
            this.f12444d = null;
        }
        this.f12449i = true;
    }
}
