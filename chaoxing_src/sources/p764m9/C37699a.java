package p764m9;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.android.cxscan.AbstractC6298b;
import com.chaoxing.android.cxscan.C6302f;
import com.chaoxing.android.cxscan.C6306h;
import com.chaoxing.android.cxscan.Code;
import com.huawei.hms.hmsscankit.ScanUtil;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanFrame;
import com.huawei.hms.p317ml.scan.HmsScanFrameOptions;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37699a extends AbstractC6298b {

    /* renamed from: g */
    public final Context f138843g;

    /* renamed from: h */
    public final HmsScanFrameOptions f138844h;

    public C37699a(@NonNull Context context) {
        this(context, new int[]{8191});
    }

    public C37699a(@NonNull Context context, int[] iArr) {
        int i11;
        this.f138843g = context.getApplicationContext();
        int[] iArr2 = null;
        if (iArr == null || iArr.length == 0) {
            i11 = 8191;
        } else if (iArr.length == 1) {
            i11 = iArr[0];
        } else {
            int i12 = iArr[0];
            int[] iArrCopyOfRange = Arrays.copyOfRange(iArr, 1, iArr.length);
            i11 = i12;
            iArr2 = iArrCopyOfRange;
        }
        this.f138844h = new HmsScanFrameOptions.Creator().setHmsScanTypes(i11, iArr2).setPhotoMode(false).setMultiMode(true).setParseResult(false).create();
    }

    @Override // com.chaoxing.android.cxscan.AbstractC6298b
    /* renamed from: k */
    public C6306h mo22793k(@NonNull C6302f c6302f) throws Exception {
        int i11;
        int i12;
        char c11;
        char c12;
        YuvImage yuvImage = new YuvImage(c6302f.f19389a, c6302f.f19390b, c6302f.f19391c.getWidth(), c6302f.f19391c.getHeight(), null);
        HmsScan[] hmsScans = ScanUtil.decode(this.f138843g, new HmsScanFrame(yuvImage), this.f138844h).getHmsScans();
        if (hmsScans == null || hmsScans.length <= 0 || TextUtils.isEmpty(hmsScans[0].getOriginalValue())) {
            return (hmsScans == null || hmsScans.length <= 0 || !TextUtils.isEmpty(hmsScans[0].getOriginalValue()) || hmsScans[0].getZoomValue() == 1.0d) ? C6306h.m22822a(null) : C6306h.m22824d(hmsScans[0].getZoomValue());
        }
        Code[] codeArr = new Code[hmsScans.length];
        int width = yuvImage.getWidth();
        int height = yuvImage.getHeight();
        int i13 = c6302f.f19392d;
        if (i13 == 90 || i13 == 270) {
            i11 = height;
            i12 = width;
        } else {
            i12 = height;
            i11 = width;
        }
        for (int i14 = 0; i14 < hmsScans.length; i14++) {
            HmsScan hmsScan = hmsScans[i14];
            String str = hmsScan.originalValue;
            Point[] cornerPoints = hmsScan.getCornerPoints();
            int i15 = c6302f.f19392d;
            if (i15 == 0) {
                c11 = 0;
                Point point = cornerPoints[0];
                c12 = 3;
                Point point2 = cornerPoints[1];
                Point point3 = cornerPoints[2];
                Point point4 = cornerPoints[3];
                cornerPoints = new Point[]{new Point(point.y, i12 - point.x), new Point(point2.y, i12 - point2.x), new Point(point3.y, i12 - point3.x), new Point(point4.y, i12 - point4.x)};
            } else {
                c11 = 0;
                c12 = 3;
                if (i15 == 180) {
                    Point point5 = cornerPoints[0];
                    Point point6 = cornerPoints[1];
                    Point point7 = cornerPoints[2];
                    Point point8 = cornerPoints[3];
                    cornerPoints = new Point[]{new Point(i11 - point5.y, point5.x), new Point(i11 - point6.y, point6.x), new Point(i11 - point7.y, point7.x), new Point(i11 - point8.y, point8.x)};
                }
            }
            int[] iArr = {cornerPoints[c11].x, cornerPoints[1].x, cornerPoints[2].x, cornerPoints[c12].x};
            Arrays.sort(iArr);
            int[] iArr2 = {cornerPoints[c11].y, cornerPoints[1].y, cornerPoints[2].y, cornerPoints[c12].y};
            Arrays.sort(iArr2);
            codeArr[i14] = new Code(str, hmsScan.getScanType(), i11, i12, new Rect(iArr[1], iArr2[1], iArr[2], iArr2[2]));
        }
        return C6306h.m22823c(codeArr);
    }
}
