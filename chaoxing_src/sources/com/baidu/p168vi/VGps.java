package com.baidu.p168vi;

import android.annotation.SuppressLint;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.alipay.sdk.app.PayTask;
import com.baidu.platform.comapi.map.MapController;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class VGps {

    /* renamed from: a */
    private static int f13714a = 3;

    /* renamed from: b */
    @SuppressLint({"HandlerLeak"})
    private static Handler f13715b = new HandlerC4843c();

    /* renamed from: c */
    private GpsStatus.Listener f13716c = new C4841a();

    /* renamed from: d */
    private LocationListener f13717d = new C4842b();

    /* renamed from: e */
    private LocationManager f13718e = null;

    /* renamed from: f */
    private GpsStatus f13719f = null;

    /* renamed from: g */
    private int f13720g = 0;

    /* renamed from: h */
    private int f13721h = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.vi.VGps$a */
    public class C4841a implements GpsStatus.Listener {
        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i9) {
            if (i9 == 2) {
                VGps.this.updateGps(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0);
                return;
            }
            if (i9 != 4) {
                return;
            }
            if (VGps.this.f13718e != null) {
                if (VGps.this.f13719f == null) {
                    VGps vGps = VGps.this;
                    vGps.f13719f = vGps.f13718e.getGpsStatus(null);
                } else {
                    VGps.this.f13718e.getGpsStatus(VGps.this.f13719f);
                }
            }
            Iterator<GpsSatellite> it = VGps.this.f13719f.getSatellites().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (it.next().usedInFix()) {
                    i10++;
                }
            }
            if (i10 < VGps.f13714a && VGps.this.f13720g >= VGps.f13714a) {
                VGps.this.m13674b();
            }
            VGps.this.f13720g = i10;
        }

        public C4841a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.vi.VGps$b */
    public class C4842b implements LocationListener {
        public C4842b() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location != null) {
                float accuracy = location.hasAccuracy() ? location.getAccuracy() : 0.0f;
                if (VGps.this.f13720g >= VGps.f13714a) {
                    VGps.this.updateGps(location.getLongitude(), location.getLatitude(), (float) (location.getSpeed() * 3.6d), location.getBearing(), accuracy, VGps.this.f13720g);
                } else {
                    VGps.this.m13674b();
                }
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            VGps.this.updateGps(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0);
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i9, Bundle bundle) {
            if (i9 == 0 || i9 == 1) {
                VGps.this.updateGps(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0);
            }
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }
    }

    public native void updateGps(double d10, double d11, float f10, float f11, float f12, int i9);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.vi.VGps$c */
    public static class HandlerC4843c extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            VGps vGps = (VGps) message.obj;
            if (vGps == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i9 = message.what;
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 == 3 && vGps.f13718e != null) {
                        vGps.f13718e.removeGpsStatusListener(vGps.f13716c);
                        vGps.f13718e.removeUpdates(vGps.f13717d);
                    }
                } else if (VIContext.getContext() != null) {
                    vGps.f13718e = (LocationManager) VIContext.getContext().getSystemService(MapController.LOCATION_LAYER_TAG);
                    vGps.f13718e.addGpsStatusListener(vGps.f13716c);
                }
            } else if (vGps.f13720g < VGps.f13714a) {
                vGps.updateGps(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized void m13674b() {
        if (!f13715b.hasMessages(1)) {
            f13715b.sendMessageDelayed(f13715b.obtainMessage(1, this), PayTask.f7964j);
        }
    }

    public int getGpsSatellitesNum() {
        return this.f13720g;
    }

    public boolean init() {
        f13715b.removeMessages(2);
        Handler handler = f13715b;
        handler.sendMessage(handler.obtainMessage(2, this));
        return true;
    }

    public boolean unInit() {
        f13715b.removeMessages(1);
        f13715b.removeMessages(3);
        Handler handler = f13715b;
        handler.sendMessage(handler.obtainMessage(3, this));
        return true;
    }
}
