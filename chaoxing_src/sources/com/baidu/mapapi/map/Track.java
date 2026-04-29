package com.baidu.mapapi.map;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.bmsdk.BmTrack;
import com.baidu.platform.comapi.bmsdk.C5147b;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmTrackStyle;
import com.baidu.platform.comapi.util.AbstractHandlerC5241i;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.iflytek.cloud.SpeechConstant;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Track extends Overlay {

    /* renamed from: A */
    private HandlerC4877c f13228A;

    /* renamed from: g */
    private BmTrack f13229g;

    /* renamed from: h */
    private BmGeoElement f13230h;

    /* renamed from: i */
    private BmTrackStyle f13231i;

    /* renamed from: m */
    List<LatLng> f13235m;

    /* renamed from: n */
    int[] f13236n;

    /* renamed from: o */
    int[] f13237o;

    /* renamed from: p */
    int f13238p;

    /* renamed from: z */
    TraceAnimationListener f13248z;

    /* renamed from: j */
    private BmTrackAnimation.InterfaceC5145a f13232j = new C4875a();

    /* renamed from: k */
    private BmAnimation.InterfaceC5144a f13233k = new C4876b();

    /* renamed from: l */
    BmTrackAnimation f13234l = new BmTrackAnimation();

    /* renamed from: q */
    int f13239q = 300;

    /* renamed from: r */
    int f13240r = 0;

    /* renamed from: s */
    float f13241s = 0.0f;

    /* renamed from: t */
    int f13242t = 5;

    /* renamed from: u */
    float f13243u = 0.0f;

    /* renamed from: v */
    float f13244v = 0.0f;

    /* renamed from: w */
    boolean f13245w = false;

    /* renamed from: x */
    BitmapDescriptor f13246x = null;

    /* renamed from: y */
    BitmapDescriptor f13247y = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.Track$a */
    public class C4875a implements BmTrackAnimation.InterfaceC5145a {
        public C4875a() {
        }

        @Override // com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation.InterfaceC5145a
        /* renamed from: a */
        public void mo14524a(C5147b c5147b, float f11, float f12) {
            if (Track.this.f13248z != null) {
                Track.this.f13248z.onTraceUpdatePosition(CoordUtil.mc2ll(new GeoPoint(c5147b.f14669b, c5147b.f14668a)));
                Track.this.f13248z.onTraceAnimationUpdate((int) (f12 * 100.0f));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.Track$b */
    public class C4876b implements BmAnimation.InterfaceC5144a {
        public C4876b() {
        }

        @Override // com.baidu.platform.comapi.bmsdk.animation.BmAnimation.InterfaceC5144a
        /* renamed from: a */
        public void mo14525a(BmAnimation bmAnimation) {
            TraceAnimationListener traceAnimationListener = Track.this.f13248z;
            if (traceAnimationListener != null) {
                traceAnimationListener.onTraceAnimationFinish();
            }
        }

        @Override // com.baidu.platform.comapi.bmsdk.animation.BmAnimation.InterfaceC5144a
        /* renamed from: b */
        public void mo14526b(BmAnimation bmAnimation) {
        }

        @Override // com.baidu.platform.comapi.bmsdk.animation.BmAnimation.InterfaceC5144a
        /* renamed from: c */
        public void mo14527c(BmAnimation bmAnimation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.baidu.mapapi.map.Track$c */
    public class HandlerC4877c extends AbstractHandlerC5241i {
        public HandlerC4877c() {
            super(Looper.getMainLooper());
        }

        @Override // com.baidu.platform.comapi.util.AbstractHandlerC5241i
        /* renamed from: a */
        public void mo14528a(Message message) {
            TraceAnimationListener traceAnimationListener;
            int i11 = message.what;
            if (i11 != 65302) {
                if (i11 != 65303 || Track.this.f13248z == null) {
                    return;
                }
                Track.this.f13248z.onTraceUpdatePosition(CoordUtil.mc2ll(new GeoPoint(message.arg2 / 100.0f, message.arg1 / 100.0f)));
                return;
            }
            int i12 = message.arg1;
            if (i12 >= 0 && i12 <= 1000) {
                Track track = Track.this;
                track.f13241s = i12 / 1000.0f;
                TraceAnimationListener traceAnimationListener2 = track.f13248z;
                if (traceAnimationListener2 != null) {
                    traceAnimationListener2.onTraceAnimationUpdate(i12 / 10);
                }
            }
            if (message.arg2 != 1 || (traceAnimationListener = Track.this.f13248z) == null) {
                return;
            }
            traceAnimationListener.onTraceAnimationFinish();
        }
    }

    public void pause() {
        this.f13245w = true;
        this.listener.mo14302c(this);
        this.f13234l.pause();
        BmLayer bmLayer = this.f12971f;
        if (bmLayer != null) {
            bmLayer.m16146b();
        }
    }

    public void addTraceAnimationListener(TraceAnimationListener traceAnimationListener) {
        this.f13248z = traceAnimationListener;
    }

    public void resume() {
        if (this.f13245w) {
            this.f13245w = false;
            this.listener.mo14302c(this);
            this.f13234l.resume();
            BmLayer bmLayer = this.f12971f;
            if (bmLayer != null) {
                bmLayer.m16146b();
            }
        }
    }

    public void setAnimationListener(BmAnimation.InterfaceC5144a interfaceC5144a) {
        this.f13233k = interfaceC5144a;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmTrack bmTrack = new BmTrack();
        this.f13229g = bmTrack;
        bmTrack.m16187a(this);
        setDrawItem(this.f13229g);
        super.toDrawItem();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f13235m.size(); i11++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f13235m.get(i11));
            arrayList.add(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6(), this.f13236n[i11]));
        }
        BmGeoElement bmGeoElement = new BmGeoElement(0);
        this.f13230h = bmGeoElement;
        bmGeoElement.m16125b(arrayList);
        BmTrackStyle bmTrackStyle = new BmTrackStyle();
        this.f13231i = bmTrackStyle;
        bmTrackStyle.m16211a(this.f13238p);
        this.f13231i.m16214b(this.f13242t);
        if (this.f13247y != null) {
            this.f13231i.m16212a(new BmBitmapResource(this.f13247y.getBitmap()));
        }
        this.f13231i.m16210a(this.f13243u);
        this.f13231i.m16213b(this.f13244v);
        if (this.f13246x != null) {
            this.f13231i.m16215b(new BmBitmapResource(this.f13246x.getBitmap()));
        }
        this.f13230h.m16123a(this.f13231i);
        this.f13229g.m16188a(this.f13230h);
        this.f13234l.setTrackPosRadio(0.0f, 1.0f);
        this.f13234l.setDuration(this.f13239q);
        this.f13234l.setStartDelay(0L);
        this.f13234l.setRepeatCount(0);
        this.f13234l.setRepeatMode(1);
        this.f13234l.setTrackUpdateListener(this.f13232j);
        this.f13234l.setAnimationListener(this.f13233k);
        this.f13234l.start();
        this.f13234l.setSdkTrack(this.f13229g);
        this.f13229g.m16113a(this.f13234l);
        return this.f13229g;
    }

    public Track() {
        HandlerC4877c handlerC4877c = new HandlerC4877c();
        this.f13228A = handlerC4877c;
        this.type = EnumC4987d.track;
        MessageProxy.registerMessageHandler(65302, handlerC4877c);
        MessageProxy.registerMessageHandler(65303, this.f13228A);
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        int i11;
        super.mo14229a(bundle);
        List<LatLng> list = this.f13235m;
        if (list != null && list.size() >= 2) {
            Bundle bundle2 = new Bundle();
            BitmapDescriptor bitmapDescriptor = this.f13246x;
            if (bitmapDescriptor != null) {
                bundle2.putBundle(String.format("texture_%d", 0), bitmapDescriptor.m14340a());
                i11 = 1;
            } else {
                i11 = 0;
            }
            BitmapDescriptor bitmapDescriptor2 = this.f13247y;
            if (bitmapDescriptor2 != null) {
                bundle2.putBundle(String.format("texture_%d", 1), bitmapDescriptor2.m14340a());
                i11++;
            }
            bundle2.putInt("total", i11);
            bundle.putBundle("image_info_list", bundle2);
            bundle.putFloat("opacity", this.f13243u);
            bundle.putFloat("paletteOpacity", this.f13244v);
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f13235m.get(0));
            bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
            bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
            bundle.putInt(SpeechConstant.ISE_TRACK_TYPE, this.f13238p);
            bundle.putFloat("animation_start_value", this.f13241s);
            bundle.putBoolean("onPause", this.f13245w);
            bundle.putInt("width", this.f13242t);
            Overlay.m14457c(this.f13235m, bundle);
            if (this.f13238p == 1) {
                bundle.putIntArray("color_array", this.f13237o);
            }
            bundle.putIntArray("height_array", this.f13236n);
            bundle.putInt("animation_time", this.f13239q);
            bundle.putInt("animation_type", this.f13240r);
            return bundle;
        }
        throw new IllegalStateException("BDMapSDKException: when you add Track, you must at least supply 2 points");
    }
}
