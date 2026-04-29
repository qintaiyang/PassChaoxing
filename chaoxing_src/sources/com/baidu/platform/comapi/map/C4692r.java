package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4692r extends AbstractC4681g {

    /* renamed from: x */
    private List<GeoPoint> f13470x;

    /* renamed from: a */
    public void m13228a(List<GeoPoint> list) {
        if (list == null) {
            throw new IllegalArgumentException("points list can not be null!");
        }
        if (list.size() < 2) {
            throw new IllegalArgumentException("points count can not be less than two!");
        }
        synchronized (this.f13470x) {
            this.f13470x.clear();
            this.f13470x.addAll(list);
            this.f13424t = true;
        }
    }

    /* renamed from: b */
    private boolean m13225b() {
        synchronized (this.f13470x) {
            try {
                if (this.f13470x.size() < 2) {
                    return false;
                }
                int size = this.f13470x.size();
                this.f13420p = new double[this.f13470x.size() * 3];
                this.f13419o = new double[(this.f13470x.size() * 2) + 5];
                if (m13226c()) {
                    this.f13419o[0] = this.f13422r.getLongitude();
                    this.f13419o[1] = this.f13422r.getLatitude();
                    this.f13419o[2] = this.f13423s.getLongitude();
                    this.f13419o[3] = this.f13423s.getLatitude();
                }
                this.f13419o[4] = 2.0d;
                for (int i9 = 0; i9 < size; i9++) {
                    if (i9 == 0) {
                        this.f13419o[5] = this.f13470x.get(0).getLongitude();
                        this.f13419o[6] = this.f13470x.get(0).getLatitude();
                    } else {
                        int i10 = i9 * 2;
                        int i11 = i9 - 1;
                        this.f13419o[i10 + 5] = this.f13470x.get(i9).getLongitude() - this.f13470x.get(i11).getLongitude();
                        this.f13419o[i10 + 6] = this.f13470x.get(i9).getLatitude() - this.f13470x.get(i11).getLatitude();
                    }
                    int i12 = i9 * 3;
                    this.f13420p[i12] = this.f13470x.get(i9).getLongitude();
                    this.f13420p[i12 + 1] = this.f13470x.get(i9).getLatitude();
                    this.f13420p[i12 + 2] = 0.0d;
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    private boolean m13226c() {
        synchronized (this.f13470x) {
            try {
                if (this.f13470x.size() < 2) {
                    return false;
                }
                this.f13422r.setLatitude(this.f13470x.get(0).getLatitude());
                this.f13422r.setLongitude(this.f13470x.get(0).getLongitude());
                this.f13423s.setLatitude(this.f13470x.get(0).getLatitude());
                this.f13423s.setLongitude(this.f13470x.get(0).getLongitude());
                for (GeoPoint geoPoint : this.f13470x) {
                    if (this.f13422r.getLatitude() >= geoPoint.getLatitude()) {
                        this.f13422r.setLatitude(geoPoint.getLatitude());
                    }
                    if (this.f13422r.getLongitude() >= geoPoint.getLongitude()) {
                        this.f13422r.setLongitude(geoPoint.getLongitude());
                    }
                    if (this.f13423s.getLatitude() <= geoPoint.getLatitude()) {
                        this.f13423s.setLatitude(geoPoint.getLatitude());
                    }
                    if (this.f13423s.getLongitude() <= geoPoint.getLongitude()) {
                        this.f13423s.setLongitude(geoPoint.getLongitude());
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C4692r(C4659a0 c4659a0) {
        super(c4659a0);
        this.f13470x = new ArrayList();
        this.f13426v = 0;
        this.f13427w = 2;
    }

    /* renamed from: a */
    public void m13230a(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        this.f13421q = iArr;
    }

    /* renamed from: a */
    public void m13229a(boolean z9) {
        this.f13411g = z9;
    }

    /* renamed from: a */
    public void m13227a(C4659a0 c4659a0) {
        this.f13405a = c4659a0;
    }

    @Override // com.baidu.platform.comapi.map.AbstractC4681g
    /* renamed from: a */
    public String mo13201a() {
        String strM13202a;
        synchronized (this.f13470x) {
            try {
                if (this.f13424t) {
                    this.f13424t = !m13225b();
                }
                strM13202a = m13202a(this.f13426v);
            } catch (Throwable th) {
                throw th;
            }
        }
        return strM13202a;
    }
}
