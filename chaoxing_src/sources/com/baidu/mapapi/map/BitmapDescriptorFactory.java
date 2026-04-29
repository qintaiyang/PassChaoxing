package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4978a;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BitmapDescriptorFactory {

    /* renamed from: a */
    private static final String f12542a = "BaiduMapSDK-" + BitmapDescriptorFactory.class.getSimpleName();

    public static BitmapDescriptor fromFile(String str) throws IOException {
        Context context;
        if (str == null || str.equals("") || (context = BMapManager.getContext()) == null) {
            return null;
        }
        try {
            FileInputStream fileInputStreamOpenFileInput = context.openFileInput(str);
            Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(fileInputStreamOpenFileInput);
            fileInputStreamOpenFileInput.close();
            if (bitmapDecodeStream != null) {
                BitmapDescriptor bitmapDescriptorFromBitmap = fromBitmap(bitmapDecodeStream);
                bitmapDecodeStream.recycle();
                return bitmapDescriptorFromBitmap;
            }
        } catch (FileNotFoundException e11) {
            Log.e(f12542a, "FileNotFoundException happened", e11);
        } catch (IOException e12) {
            Log.e(f12542a, "IOException happened", e12);
        }
        return null;
    }

    public static BitmapDescriptor fromFileWithDpi(String str, int i11) throws IOException {
        Context context;
        if (str == null || str.equals("") || (context = BMapManager.getContext()) == null) {
            return null;
        }
        try {
            FileInputStream fileInputStreamOpenFileInput = context.openFileInput(str);
            Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(fileInputStreamOpenFileInput);
            fileInputStreamOpenFileInput.close();
            if (bitmapDecodeStream != null) {
                if (i11 <= 0) {
                    i11 = SysOSUtil.getDensityDpi();
                }
                bitmapDecodeStream.setDensity(i11);
                BitmapDescriptor bitmapDescriptorFromBitmap = fromBitmap(bitmapDecodeStream);
                bitmapDecodeStream.recycle();
                return bitmapDescriptorFromBitmap;
            }
        } catch (FileNotFoundException e11) {
            Log.e(f12542a, "FileNotFoundException happened", e11);
        } catch (IOException e12) {
            Log.e(f12542a, "IOException happened", e12);
        }
        return null;
    }

    public static BitmapDescriptor fromView(View view) {
        if (view == null) {
            return null;
        }
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            view.buildDrawingCache();
            Bitmap drawingCache = view.getDrawingCache();
            BitmapDescriptor bitmapDescriptorFromBitmap = fromBitmap(drawingCache);
            if (drawingCache != null) {
                drawingCache.recycle();
            }
            view.destroyDrawingCache();
            return bitmapDescriptorFromBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    public static BitmapDescriptor fromViewWithDpi(View view, int i11) {
        if (view == null) {
            return null;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        view.buildDrawingCache();
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache == null) {
            Log.e(f12542a, "Get bitmap failed");
            return null;
        }
        if (i11 <= 0) {
            i11 = SysOSUtil.getDensityDpi();
        }
        drawingCache.setDensity(i11);
        BitmapDescriptor bitmapDescriptorFromBitmap = fromBitmap(drawingCache);
        drawingCache.recycle();
        view.destroyDrawingCache();
        return bitmapDescriptorFromBitmap;
    }

    public static BitmapDescriptor fromBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapDescriptor(bitmap);
    }

    public static BitmapDescriptor fromAsset(String str) {
        Context context = BMapManager.getContext();
        if (context == null) {
            return null;
        }
        try {
            Bitmap bitmapM14851a = C4978a.m14851a(str, context);
            BitmapDescriptor bitmapDescriptorFromBitmap = fromBitmap(bitmapM14851a);
            if (bitmapM14851a != null) {
                bitmapM14851a.recycle();
                return bitmapDescriptorFromBitmap;
            }
            return bitmapDescriptorFromBitmap;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static BitmapDescriptor fromAssetWithDpi(String str) {
        BitmapDescriptor bitmapDescriptorFromBitmap;
        Bitmap bitmapCreateBitmap;
        Context context = BMapManager.getContext();
        if (context == null) {
            return null;
        }
        try {
            Bitmap bitmapM14851a = C4978a.m14851a(str, context);
            if (bitmapM14851a == null) {
                return null;
            }
            int densityDpi = SysOSUtil.getDensityDpi();
            if (densityDpi > 480) {
                Matrix matrix = new Matrix();
                matrix.postScale(2.0f, 2.0f);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapM14851a, 0, 0, bitmapM14851a.getWidth(), bitmapM14851a.getHeight(), matrix, true);
                bitmapDescriptorFromBitmap = fromBitmap(bitmapCreateBitmap);
            } else if (densityDpi > 320) {
                Matrix matrix2 = new Matrix();
                matrix2.postScale(1.5f, 1.5f);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapM14851a, 0, 0, bitmapM14851a.getWidth(), bitmapM14851a.getHeight(), matrix2, true);
                bitmapDescriptorFromBitmap = fromBitmap(bitmapCreateBitmap);
            } else {
                bitmapDescriptorFromBitmap = fromBitmap(bitmapM14851a);
                bitmapCreateBitmap = null;
            }
            bitmapM14851a.recycle();
            if (bitmapCreateBitmap != null) {
                bitmapCreateBitmap.recycle();
            }
            return bitmapDescriptorFromBitmap;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static BitmapDescriptor fromPath(String str) {
        Bitmap bitmapDecodeFile;
        if (TextUtils.isEmpty(str) || (bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(str)) == null) {
            return null;
        }
        BitmapDescriptor bitmapDescriptorFromBitmap = fromBitmap(bitmapDecodeFile);
        bitmapDecodeFile.recycle();
        return bitmapDescriptorFromBitmap;
    }

    public static BitmapDescriptor fromPathWithDpi(String str, int i11) {
        Bitmap bitmapDecodeFile;
        if (TextUtils.isEmpty(str) || (bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(str)) == null) {
            return null;
        }
        if (i11 <= 0) {
            i11 = SysOSUtil.getDensityDpi();
        }
        bitmapDecodeFile.setDensity(i11);
        BitmapDescriptor bitmapDescriptorFromBitmap = fromBitmap(bitmapDecodeFile);
        bitmapDecodeFile.recycle();
        return bitmapDescriptorFromBitmap;
    }

    public static BitmapDescriptor fromResource(int i11) {
        Bitmap bitmapDecodeResource;
        Context context = BMapManager.getContext();
        if (context == null || (bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), i11)) == null) {
            return null;
        }
        BitmapDescriptor bitmapDescriptorFromBitmap = fromBitmap(bitmapDecodeResource);
        bitmapDecodeResource.recycle();
        return bitmapDescriptorFromBitmap;
    }

    public static BitmapDescriptor fromResourceWithDpi(int i11, int i12) {
        Bitmap bitmapDecodeResource;
        Context context = BMapManager.getContext();
        if (context == null || (bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), i11)) == null) {
            return null;
        }
        if (i12 <= 0) {
            i12 = SysOSUtil.getDensityDpi();
        }
        bitmapDecodeResource.setDensity(i12);
        BitmapDescriptor bitmapDescriptorFromBitmap = fromBitmap(bitmapDecodeResource);
        bitmapDecodeResource.recycle();
        return bitmapDescriptorFromBitmap;
    }
}
