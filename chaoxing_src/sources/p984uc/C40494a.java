package p984uc;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40494a {

    /* renamed from: a */
    public int f147838a;

    /* renamed from: b */
    public int f147839b;

    /* renamed from: c */
    public Bitmap f147840c;

    /* renamed from: a */
    public Bitmap m164869a() {
        return this.f147840c;
    }

    /* renamed from: b */
    public int m164870b() {
        Bitmap bitmap = this.f147840c;
        if (bitmap != null) {
            return bitmap.getHeight();
        }
        return 1;
    }

    /* renamed from: c */
    public void m164871c() {
        Bitmap bitmap = this.f147840c;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f147840c.recycle();
        this.f147840c = null;
    }

    /* renamed from: d */
    public void m164872d(Bitmap bitmap) {
        this.f147840c = bitmap;
    }

    /* renamed from: e */
    public void m164873e(int i11) {
        this.f147839b = i11;
    }

    /* renamed from: f */
    public void m164874f(int i11) {
        this.f147838a = i11;
    }

    /* renamed from: g */
    public int m164875g() {
        return this.f147839b;
    }

    /* renamed from: h */
    public int m164876h() {
        return this.f147838a;
    }

    /* renamed from: i */
    public int m164877i() {
        Bitmap bitmap = this.f147840c;
        if (bitmap != null) {
            return bitmap.getWidth();
        }
        return 1;
    }
}
