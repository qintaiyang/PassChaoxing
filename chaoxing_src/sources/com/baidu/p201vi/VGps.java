package com.baidu.p201vi;

import android.annotation.SuppressLint;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class VGps {

    /* renamed from: a */
    private static int f15441a = 3;

    /* renamed from: b */
    @SuppressLint({"HandlerLeak"})
    private static Handler f15442b = new HandlerC5369c();

    /* renamed from: c */
    private GpsStatus.Listener f15443c = new C5367a();

    /* renamed from: d */
    private LocationListener f15444d = new C5368b();

    /* renamed from: e */
    private LocationManager f15445e = null;

    /* renamed from: f */
    private GpsStatus f15446f = null;

    /* renamed from: g */
    private int f15447g = 0;

    /* renamed from: h */
    private int f15448h = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.vi.VGps$a */
    public class C5367a implements GpsStatus.Listener {
        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i11) {
            if (i11 == 2) {
                VGps.this.updateGps(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0);
                return;
            }
            if (i11 != 4) {
                return;
            }
            if (VGps.this.f15445e != null) {
                if (VGps.this.f15446f == null) {
                    VGps vGps = VGps.this;
                    vGps.f15446f = vGps.f15445e.getGpsStatus(null);
                } else {
                    VGps.this.f15445e.getGpsStatus(VGps.this.f15446f);
                }
            }
            Iterator<GpsSatellite> it = VGps.this.f15446f.getSatellites().iterator();
            int i12 = 0;
            while (it.hasNext()) {
                if (it.next().usedInFix()) {
                    i12++;
                }
            }
            if (i12 < VGps.f15441a && VGps.this.f15447g >= VGps.f15441a) {
                VGps.this.m16955b();
            }
            VGps.this.f15447g = i12;
        }

        public C5367a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.vi.VGps$b */
    public class C5368b implements LocationListener {
        public C5368b() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location != null) {
                float accuracy = location.hasAccuracy() ? location.getAccuracy() : 0.0f;
                if (VGps.this.f15447g >= VGps.f15441a) {
                    VGps.this.updateGps(location.getLongitude(), location.getLatitude(), (float) (location.getSpeed() * 3.6d), location.getBearing(), accuracy, VGps.this.f15447g);
                } else {
                    VGps.this.m16955b();
                }
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            VGps.this.updateGps(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0);
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i11, Bundle bundle) {
            if (i11 == 0 || i11 == 1) {
                VGps.this.updateGps(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0);
            }
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }
    }

    public native void updateGps(double d11, double d12, float f11, float f12, float f13, int i11);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.vi.VGps$c */
    public static class HandlerC5369c extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            VGps vGps = (VGps) message.obj;
            if (vGps == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = message.what;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3 && vGps.f15445e != null) {
                        vGps.f15445e.removeGpsStatusListener(vGps.f15443c);
                        vGps.f15445e.removeUpdates(vGps.f15444d);
                    }
                } else if (VIContext.getContext() != null) {
                    vGps.f15445e = (LocationManager) VIContext.getContext().getSystemService("location");
                    vGps.f15445e.addGpsStatusListener(vGps.f15443c);
                }
            } else if (vGps.f15447g < VGps.f15441a) {
                vGps.updateGps(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized void m16955b() {
        if (!f15442b.hasMessages(1)) {
            f15442b.sendMessageDelayed(f15442b.obtainMessage(1, this), 3000L);
        }
    }

    public int getGpsSatellitesNum() {
        return this.f15447g;
    }

    public boolean init() {
        f15442b.removeMessages(2);
        Handler handler = f15442b;
        handler.sendMessage(handler.obtainMessage(2, this));
        return true;
    }

    public boolean unInit() {
        f15442b.removeMessages(1);
        f15442b.removeMessages(3);
        Handler handler = f15442b;
        handler.sendMessage(handler.obtainMessage(3, this));
        return true;
    }
}
