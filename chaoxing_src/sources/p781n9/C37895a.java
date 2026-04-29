package p781n9;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.chaoxing.android.cxscan.AbstractC6298b;
import com.chaoxing.android.cxscan.C6302f;
import com.chaoxing.android.cxscan.C6306h;
import com.chaoxing.android.cxscan.Code;
import com.yanzhenjie.zbar.Image;
import com.yanzhenjie.zbar.ImageScanner;
import com.yanzhenjie.zbar.Symbol;
import com.yanzhenjie.zbar.SymbolSet;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37895a extends AbstractC6298b {

    /* renamed from: g */
    public final ImageScanner f139927g = new ImageScanner();

    @Override // com.chaoxing.android.cxscan.AbstractC6298b
    /* renamed from: k */
    public C6306h mo22793k(@NonNull C6302f c6302f) throws Exception {
        Image image = new Image(c6302f.f19391c.getWidth(), c6302f.f19391c.getHeight(), "Y800");
        image.setData(c6302f.f19389a);
        if (this.f139927g.scanImage(image) == 0) {
            return C6306h.m22822a(null);
        }
        SymbolSet results = this.f139927g.getResults();
        Code[] codeArr = new Code[results.size()];
        Iterator<Symbol> it = results.iterator();
        int i11 = 0;
        int i12 = 0;
        while (it.hasNext()) {
            Symbol next = it.next();
            String data = next.getData();
            Point[] pointArr = new Point[4];
            int[] locationPoint = next.getLocationPoint(i11);
            pointArr[i11] = new Point(locationPoint[i11], locationPoint[1]);
            int[] locationPoint2 = next.getLocationPoint(1);
            pointArr[1] = new Point(locationPoint2[i11], locationPoint2[1]);
            int[] locationPoint3 = next.getLocationPoint(2);
            pointArr[2] = new Point(locationPoint3[i11], locationPoint3[1]);
            int[] locationPoint4 = next.getLocationPoint(3);
            pointArr[3] = new Point(locationPoint4[0], locationPoint4[1]);
            int width = image.getWidth();
            int height = image.getHeight();
            int i13 = c6302f.f19392d;
            if (i13 == 90 || i13 == 270) {
                height = width;
                width = height;
            }
            if (i13 == 90) {
                Point point = pointArr[0];
                Point point2 = pointArr[1];
                Point point3 = pointArr[2];
                Point point4 = pointArr[3];
                pointArr = new Point[]{new Point(width - point.y, point.x), new Point(width - point2.y, point2.x), new Point(width - point3.y, point3.x), new Point(width - point4.y, point4.x)};
            } else if (i13 == 180) {
                Point point5 = pointArr[0];
                Point point6 = pointArr[1];
                Point point7 = pointArr[2];
                Point point8 = pointArr[3];
                pointArr = new Point[]{new Point(width - point5.x, height - point5.y), new Point(width - point6.x, height - point6.y), new Point(width - point7.x, height - point7.y), new Point(width - point8.x, height - point8.y)};
            }
            int orientation = next.getOrientation();
            if (orientation >= 0) {
                int i14 = c6302f.f19392d;
                if (i14 == 90) {
                    orientation = (orientation + 1) % 4;
                } else if (i14 == 180) {
                    orientation = (orientation + 2) % 4;
                } else if (i14 == 270) {
                    orientation = (orientation + 3) % 4;
                }
                int i15 = c6302f.f19394f;
                int i16 = c6302f.f19393e;
                int i17 = i15 - i16;
                if (i17 == 90) {
                    orientation = (orientation + 3) % 4;
                } else if (i17 == 180) {
                    if (i15 != 270 || i16 != 90) {
                        orientation = (orientation + 2) % 4;
                    }
                } else if (i17 == 270 || i17 == -90) {
                    orientation = (orientation + 1) % 4;
                } else if (i17 == -180) {
                    if (i15 != 90 || i16 != 270) {
                        orientation = (orientation + 2) % 4;
                    }
                } else if (i17 == -270) {
                    orientation = (orientation + 3) % 4;
                }
            }
            int i18 = orientation;
            int[] iArr = {pointArr[0].x, pointArr[1].x, pointArr[2].x, pointArr[3].x};
            Arrays.sort(iArr);
            int[] iArr2 = {pointArr[0].y, pointArr[1].y, pointArr[2].y, pointArr[3].y};
            Arrays.sort(iArr2);
            codeArr[i12] = new Code(data, next.getType(), width, height, new Rect(iArr[1], iArr2[1], iArr[2], iArr2[2]), i18);
            i12++;
            i11 = 0;
        }
        return C6306h.m22823c(codeArr);
    }

    /* renamed from: l */
    public void m155880l(int i11, int i12, int i13) throws IllegalArgumentException {
        this.f139927g.setConfig(i11, i12, i13);
    }

    @Override // com.chaoxing.android.cxscan.AbstractC6298b
    /* renamed from: i */
    public void mo22791i() {
        super.mo22791i();
        this.f139927g.destroy();
    }
}
