package com.chaoxing.android.scan;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.scan.QrCodeGenerator;
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.android.scan.ScanResult;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanAnalyzer;
import com.huawei.hms.p317ml.scan.HmsScanAnalyzerOptions;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.scan.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6475c {

    /* renamed from: a */
    public static final String f19994a = "CX-SCAN";

    /* renamed from: b */
    public static final String f19995b = "SCAN_OPTIONS";

    /* renamed from: c */
    public static final String f19996c = "SCAN_RESULT";

    /* renamed from: a */
    public static Intent m23582a(@NonNull Context context, @Nullable ScanOptions scanOptions) {
        if (scanOptions == null) {
            scanOptions = new ScanOptions.C6453b().m23461a();
        }
        Intent intent = new Intent(context, (Class<?>) ScannerActivity.class);
        intent.putExtra(f19995b, scanOptions);
        return intent;
    }

    /* renamed from: b */
    public static QrCodeGenerator.C6450b m23583b(@NonNull Context context) {
        return new QrCodeGenerator.C6450b(context);
    }

    @Nullable
    /* renamed from: c */
    public static ScanResult m23584c(@NonNull Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        SparseArray<HmsScan> sparseArrayAnalyseFrame = new HmsScanAnalyzer(new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(0, new int[0]).setPhotoMode(false).create()).analyseFrame(MLFrame.fromBitmap(bitmap));
        if (sparseArrayAnalyseFrame != null && sparseArrayAnalyseFrame.size() > 0) {
            ScanResult.Scan[] scanArr = new ScanResult.Scan[sparseArrayAnalyseFrame.size()];
            for (int i11 = 0; i11 < sparseArrayAnalyseFrame.size(); i11++) {
                HmsScan hmsScanValueAt = sparseArrayAnalyseFrame.valueAt(i11);
                Point[] pointArr = {new Point(), new Point(), new Point(), new Point()};
                Point point = pointArr[0];
                Point[] pointArr2 = hmsScanValueAt.cornerPoints;
                Point point2 = pointArr2[0];
                point.x = point2.x;
                point.y = point2.y;
                Point point3 = pointArr[1];
                Point point4 = pointArr2[1];
                point3.x = point4.x;
                point3.y = point4.y;
                Point point5 = pointArr[2];
                Point point6 = pointArr2[2];
                point5.x = point6.x;
                point5.y = point6.y;
                Point point7 = pointArr[3];
                Point point8 = pointArr2[3];
                point7.x = point8.x;
                point7.y = point8.y;
                scanArr[i11] = new ScanResult.Scan(hmsScanValueAt.getOriginalValue(), pointArr);
            }
            return new ScanResult(width, height, scanArr);
        }
        return null;
    }
}
