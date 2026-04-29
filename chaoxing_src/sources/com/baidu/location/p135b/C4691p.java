package com.baidu.location.p135b;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import com.baidu.location.ServiceC4716f;
import com.tencent.cloud.stream.tts.core.p444ws.Constant;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.baidu.location.b.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4691p {

    /* renamed from: a */
    public List<c> f11044a = new CopyOnWriteArrayList();

    /* renamed from: b */
    private LocationManager f11045b = null;

    /* renamed from: c */
    private b f11046c = null;

    /* renamed from: d */
    private boolean f11047d = false;

    /* renamed from: com.baidu.location.b.p$a */
    public static class a {

        /* renamed from: a */
        private static C4691p f11048a = new C4691p();
    }

    /* renamed from: com.baidu.location.b.p$b */
    public class b implements LocationListener {
        private b() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location == null) {
                return;
            }
            try {
                Iterator<c> it = C4691p.this.f11044a.iterator();
                while (it.hasNext()) {
                    it.next().mo13111a(location);
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i11, Bundle bundle) {
        }
    }

    /* renamed from: com.baidu.location.b.p$c */
    public interface c {
        /* renamed from: a */
        void mo13111a(Location location);
    }

    /* renamed from: a */
    public static C4691p m13105a() {
        return a.f11048a;
    }

    /* renamed from: b */
    public void m13107b() {
        try {
            if (this.f11045b == null) {
                this.f11045b = (LocationManager) ServiceC4716f.getServiceContext().getSystemService("location");
            }
            if (this.f11046c == null) {
                this.f11046c = new b();
            }
            LocationManager locationManager = this.f11045b;
            if (locationManager == null || !locationManager.isProviderEnabled(Constant.NETWORK_KEY)) {
                return;
            }
            this.f11045b.requestLocationUpdates(Constant.NETWORK_KEY, 1000L, 0.0f, this.f11046c);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m13106a(c cVar) {
        if (cVar == null) {
            return;
        }
        if (!this.f11044a.contains(cVar)) {
            this.f11044a.add(cVar);
        }
        if (this.f11044a.size() != 1 || this.f11047d) {
            return;
        }
        m13107b();
        this.f11047d = true;
    }

    /* renamed from: b */
    public void m13108b(c cVar) {
        if (cVar == null) {
            return;
        }
        this.f11044a.remove(cVar);
        if (this.f11044a.size() == 0 && this.f11047d) {
            m13109c();
            this.f11047d = false;
        }
    }

    /* renamed from: c */
    public void m13109c() {
        LocationManager locationManager;
        b bVar = this.f11046c;
        if (bVar == null || (locationManager = this.f11045b) == null) {
            return;
        }
        locationManager.removeUpdates(bVar);
        this.f11046c = null;
    }
}
