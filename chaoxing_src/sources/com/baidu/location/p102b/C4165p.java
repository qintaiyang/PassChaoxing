package com.baidu.location.p102b;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import com.baidu.location.ServiceC4190f;
import com.baidu.platform.comapi.map.MapController;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.baidu.location.b.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4165p {

    /* renamed from: a */
    public List<c> f9317a = new CopyOnWriteArrayList();

    /* renamed from: b */
    private LocationManager f9318b = null;

    /* renamed from: c */
    private b f9319c = null;

    /* renamed from: d */
    private boolean f9320d = false;

    /* renamed from: com.baidu.location.b.p$a */
    public static class a {

        /* renamed from: a */
        private static C4165p f9321a = new C4165p();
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
                Iterator<c> it = C4165p.this.f9317a.iterator();
                while (it.hasNext()) {
                    it.next().mo9830a(location);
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
        public void onStatusChanged(String str, int i9, Bundle bundle) {
        }
    }

    /* renamed from: com.baidu.location.b.p$c */
    public interface c {
        /* renamed from: a */
        void mo9830a(Location location);
    }

    /* renamed from: a */
    public static C4165p m9824a() {
        return a.f9321a;
    }

    /* renamed from: b */
    public void m9826b() {
        try {
            if (this.f9318b == null) {
                this.f9318b = (LocationManager) ServiceC4190f.getServiceContext().getSystemService(MapController.LOCATION_LAYER_TAG);
            }
            if (this.f9319c == null) {
                this.f9319c = new b();
            }
            LocationManager locationManager = this.f9318b;
            if (locationManager == null || !locationManager.isProviderEnabled("network")) {
                return;
            }
            this.f9318b.requestLocationUpdates("network", 1000L, 0.0f, this.f9319c);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m9825a(c cVar) {
        if (cVar == null) {
            return;
        }
        if (!this.f9317a.contains(cVar)) {
            this.f9317a.add(cVar);
        }
        if (this.f9317a.size() != 1 || this.f9320d) {
            return;
        }
        m9826b();
        this.f9320d = true;
    }

    /* renamed from: b */
    public void m9827b(c cVar) {
        if (cVar == null) {
            return;
        }
        this.f9317a.remove(cVar);
        if (this.f9317a.size() == 0 && this.f9320d) {
            m9828c();
            this.f9320d = false;
        }
    }

    /* renamed from: c */
    public void m9828c() {
        LocationManager locationManager;
        b bVar = this.f9319c;
        if (bVar == null || (locationManager = this.f9318b) == null) {
            return;
        }
        locationManager.removeUpdates(bVar);
        this.f9319c = null;
    }
}
