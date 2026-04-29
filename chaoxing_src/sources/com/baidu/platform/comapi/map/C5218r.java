package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5218r extends AbstractC5207g {

    /* renamed from: x */
    private List<GeoPoint> f15197x;

    /* renamed from: a */
    public void m16509a(List<GeoPoint> list) {
        if (list == null) {
            throw new IllegalArgumentException("points list can not be null!");
        }
        if (list.size() < 2) {
            throw new IllegalArgumentException("points count can not be less than two!");
        }
        synchronized (this.f15197x) {
            this.f15197x.clear();
            this.f15197x.addAll(list);
            this.f15151t = true;
        }
    }

    /* renamed from: b */
    private boolean m16506b() {
        synchronized (this.f15197x) {
            try {
                if (this.f15197x.size() < 2) {
                    return false;
                }
                int size = this.f15197x.size();
                this.f15147p = new double[this.f15197x.size() * 3];
                this.f15146o = new double[(this.f15197x.size() * 2) + 5];
                if (m16507c()) {
                    this.f15146o[0] = this.f15149r.getLongitude();
                    this.f15146o[1] = this.f15149r.getLatitude();
                    this.f15146o[2] = this.f15150s.getLongitude();
                    this.f15146o[3] = this.f15150s.getLatitude();
                }
                this.f15146o[4] = 2.0d;
                for (int i11 = 0; i11 < size; i11++) {
                    if (i11 == 0) {
                        this.f15146o[5] = this.f15197x.get(0).getLongitude();
                        this.f15146o[6] = this.f15197x.get(0).getLatitude();
                    } else {
                        int i12 = i11 * 2;
                        int i13 = i11 - 1;
                        this.f15146o[i12 + 5] = this.f15197x.get(i11).getLongitude() - this.f15197x.get(i13).getLongitude();
                        this.f15146o[i12 + 6] = this.f15197x.get(i11).getLatitude() - this.f15197x.get(i13).getLatitude();
                    }
                    int i14 = i11 * 3;
                    this.f15147p[i14] = this.f15197x.get(i11).getLongitude();
                    this.f15147p[i14 + 1] = this.f15197x.get(i11).getLatitude();
                    this.f15147p[i14 + 2] = 0.0d;
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    private boolean m16507c() {
        synchronized (this.f15197x) {
            try {
                if (this.f15197x.size() < 2) {
                    return false;
                }
                this.f15149r.setLatitude(this.f15197x.get(0).getLatitude());
                this.f15149r.setLongitude(this.f15197x.get(0).getLongitude());
                this.f15150s.setLatitude(this.f15197x.get(0).getLatitude());
                this.f15150s.setLongitude(this.f15197x.get(0).getLongitude());
                for (GeoPoint geoPoint : this.f15197x) {
                    if (this.f15149r.getLatitude() >= geoPoint.getLatitude()) {
                        this.f15149r.setLatitude(geoPoint.getLatitude());
                    }
                    if (this.f15149r.getLongitude() >= geoPoint.getLongitude()) {
                        this.f15149r.setLongitude(geoPoint.getLongitude());
                    }
                    if (this.f15150s.getLatitude() <= geoPoint.getLatitude()) {
                        this.f15150s.setLatitude(geoPoint.getLatitude());
                    }
                    if (this.f15150s.getLongitude() <= geoPoint.getLongitude()) {
                        this.f15150s.setLongitude(geoPoint.getLongitude());
                    }
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C5218r(C5185a0 c5185a0) {
        super(c5185a0);
        this.f15197x = new ArrayList();
        this.f15153v = 0;
        this.f15154w = 2;
    }

    /* renamed from: a */
    public void m16511a(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        this.f15148q = iArr;
    }

    /* renamed from: a */
    public void m16510a(boolean z11) {
        this.f15138g = z11;
    }

    /* renamed from: a */
    public void m16508a(C5185a0 c5185a0) {
        this.f15132a = c5185a0;
    }

    @Override // com.baidu.platform.comapi.map.AbstractC5207g
    /* renamed from: a */
    public String mo16482a() {
        String strM16483a;
        synchronized (this.f15197x) {
            try {
                if (this.f15151t) {
                    this.f15151t = !m16506b();
                }
                strM16483a = m16483a(this.f15153v);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM16483a;
    }
}
