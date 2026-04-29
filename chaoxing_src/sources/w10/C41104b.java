package w10;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import x10.C41277a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w10.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41104b extends AbstractC41103a {

    /* renamed from: n */
    public static final Region f149246n = new Region();

    /* renamed from: o */
    public static final Region f149247o = new Region(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);

    /* renamed from: b */
    public int f149248b = 1;

    /* renamed from: c */
    public int f149249c = 1;

    /* renamed from: d */
    public int f149250d = 0;

    /* renamed from: e */
    public int f149251e = 0;

    /* renamed from: f */
    public int f149252f;

    /* renamed from: g */
    public int f149253g;

    /* renamed from: h */
    public List<Path> f149254h;

    /* renamed from: i */
    public List<Integer> f149255i;

    /* renamed from: j */
    public List<Path> f149256j;

    /* renamed from: k */
    public List<String> f149257k;

    /* renamed from: l */
    public Bitmap f149258l;

    /* renamed from: m */
    public boolean f149259m;

    /* renamed from: g */
    public boolean m166195g(String... strArr) {
        this.f149253g = 0;
        this.f149252f = 0;
        this.f149257k = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.f149256j = arrayList;
        this.f149254h = arrayList;
        for (String str : strArr) {
            this.f149257k.add(str);
            this.f149256j.add(C41277a.m167047d(str));
        }
        return m166193e();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i11, int i12, int i13, int i14) {
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        List<Path> list = this.f149256j;
        if (list == null || list.size() <= 0 || (i15 == this.f149248b && i16 == this.f149249c)) {
            super.setBounds(i11, i12, i13, i14);
            return;
        }
        int i17 = this.f149250d;
        int i18 = this.f149251e;
        float f11 = i15;
        float f12 = i16;
        this.f149254h = C41277a.m167051h((f11 * 1.0f) / this.f149252f, (f12 * 1.0f) / this.f149253g, this.f149256j, this.f149257k);
        if (m166193e()) {
            return;
        }
        this.f149248b = i15;
        this.f149249c = i16;
        this.f149250d = (int) (((i17 * 1.0f) * f11) / this.f149252f);
        this.f149251e = (int) (((i18 * 1.0f) * f12) / this.f149253g);
        super.setBounds(i11, i12, i13, i14);
    }

    /* renamed from: b */
    public final void m166190b(int i11, int i12) {
        Bitmap bitmap = this.f149258l;
        if (bitmap != null && i11 == bitmap.getWidth() && i12 == this.f149258l.getHeight()) {
            return;
        }
        this.f149258l = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        this.f149259m = true;
    }

    /* renamed from: c */
    public void m166191c(int i11, int i12, int i13, int i14) {
        this.f149250d = i11;
        this.f149251e = i12;
        this.f149248b = i13;
        this.f149252f = i13;
        this.f149249c = i14;
        this.f149253g = i14;
        Rect bounds = getBounds();
        int i15 = bounds.left;
        int i16 = bounds.top;
        super.setBounds(i15, i16, i13 + i15, i14 + i16);
    }

    /* renamed from: d */
    public final void m166192d(Canvas canvas) {
        canvas.translate(-this.f149250d, -this.f149251e);
        if (this.f149254h != null) {
            for (int i11 = 0; i11 < this.f149254h.size(); i11++) {
                List<Integer> list = this.f149255i;
                if (list != null && i11 < list.size()) {
                    this.f149245a.setColor(this.f149255i.get(i11).intValue());
                }
                canvas.drawPath(this.f149254h.get(i11), this.f149245a);
            }
        }
    }

    /* renamed from: e */
    public boolean m166193e() {
        Integer num;
        Integer numValueOf;
        Integer numValueOf2;
        int i11;
        List<Path> list = this.f149254h;
        Integer numValueOf3 = null;
        if (list != null) {
            Integer numValueOf4 = null;
            numValueOf = null;
            numValueOf2 = null;
            for (Path path : list) {
                Region region = f149246n;
                region.setPath(path, f149247o);
                Rect bounds = region.getBounds();
                numValueOf3 = Integer.valueOf(Math.min(numValueOf3 == null ? bounds.top : numValueOf3.intValue(), bounds.top));
                numValueOf4 = Integer.valueOf(Math.min(numValueOf4 == null ? bounds.left : numValueOf4.intValue(), bounds.left));
                numValueOf = Integer.valueOf(Math.max(numValueOf == null ? bounds.right : numValueOf.intValue(), bounds.right));
                numValueOf2 = Integer.valueOf(Math.max(numValueOf2 == null ? bounds.bottom : numValueOf2.intValue(), bounds.bottom));
            }
            num = numValueOf3;
            numValueOf3 = numValueOf4;
        } else {
            num = null;
            numValueOf = null;
            numValueOf2 = null;
        }
        this.f149250d = numValueOf3 == null ? 0 : numValueOf3.intValue();
        this.f149251e = num == null ? 0 : num.intValue();
        this.f149248b = numValueOf == null ? 0 : numValueOf.intValue() - this.f149250d;
        int iIntValue = numValueOf2 == null ? 0 : numValueOf2.intValue() - this.f149251e;
        this.f149249c = iIntValue;
        if (this.f149252f == 0) {
            this.f149252f = this.f149248b;
        }
        if (this.f149253g == 0) {
            this.f149253g = iIntValue;
        }
        Rect bounds2 = getBounds();
        int i12 = this.f149248b;
        if (i12 != 0 && (i11 = this.f149249c) != 0) {
            int i13 = bounds2.left;
            int i14 = bounds2.top;
            super.setBounds(i13, i14, i12 + i13, i11 + i14);
            return true;
        }
        if (this.f149252f == 0) {
            this.f149252f = 1;
        }
        if (this.f149253g == 0) {
            this.f149253g = 1;
        }
        this.f149249c = 1;
        this.f149248b = 1;
        return false;
    }

    /* renamed from: f */
    public void m166194f(int... iArr) {
        this.f149255i = new ArrayList();
        for (int i11 : iArr) {
            this.f149255i.add(Integer.valueOf(i11));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (this.f149245a.getAlpha() == 255) {
            canvas.save();
            canvas.translate(bounds.left - this.f149250d, bounds.top - this.f149251e);
            if (this.f149254h != null) {
                for (int i11 = 0; i11 < this.f149254h.size(); i11++) {
                    List<Integer> list = this.f149255i;
                    if (list != null && i11 < list.size()) {
                        this.f149245a.setColor(this.f149255i.get(i11).intValue());
                    }
                    canvas.drawPath(this.f149254h.get(i11), this.f149245a);
                }
                this.f149245a.setAlpha(255);
            }
            canvas.restore();
            return;
        }
        m166190b(iWidth, iHeight);
        if (this.f149259m) {
            this.f149258l.eraseColor(0);
            m166192d(new Canvas(this.f149258l));
            this.f149259m = false;
        }
        canvas.drawBitmap(this.f149258l, bounds.left, bounds.top, this.f149245a);
    }

    /* renamed from: h */
    public void m166196h(int i11) {
        Rect bounds = getBounds();
        float fHeight = (i11 * 1.0f) / bounds.height();
        setBounds((int) (bounds.left * fHeight), (int) (bounds.top * fHeight), (int) (bounds.right * fHeight), (int) (bounds.bottom * fHeight));
    }

    /* renamed from: i */
    public void m166197i(int i11) {
        Rect bounds = getBounds();
        float fWidth = (i11 * 1.0f) / bounds.width();
        setBounds((int) (bounds.left * fWidth), (int) (bounds.top * fWidth), (int) (bounds.right * fWidth), (int) (bounds.bottom * fWidth));
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(@NonNull Rect rect) {
        setBounds(rect.left, rect.top, rect.right, rect.bottom);
    }
}
