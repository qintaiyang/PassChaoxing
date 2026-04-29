package com.chaoxing.reader.document;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.util.C23874a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BitmapInfo {
    Canvas canvas = null;
    public BitmapData mBitmapData;
    private C23512e mBookReaderInfo;
    private String mFooter;
    private String mHeader;
    public RectF mPageNoRectF;

    private void drawHeaderAndFooter(Canvas canvas) {
        if (this.mBookReaderInfo.m94702B()) {
            int iM94676c = this.mBookReaderInfo.f87402S.m94676c();
            C23874a.m96850g(this.mBookReaderInfo.f87403a, canvas, this.mHeader, iM94676c == 1);
            this.mPageNoRectF = C23874a.m96846c(this.mBookReaderInfo.f87403a, canvas, this.mFooter, iM94676c == 1);
        }
    }

    public void drawFirstSelectText(Paint paint, RectF rectF) {
        C23874a.m96844a(paint, rectF, this.canvas);
    }

    public void drawSelectLine(Paint paint, Path path) {
        if (paint == null && path == null) {
            return;
        }
        C23874a.m96851h(paint, path, this.canvas);
    }

    public Bitmap getBitmap() {
        BitmapData bitmapData = this.mBitmapData;
        if (bitmapData == null || bitmapData.isEmpty()) {
            return null;
        }
        return this.mBitmapData.getBitmap();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0086 A[Catch: all -> 0x007e, DONT_GENERATE, TryCatch #8 {all -> 0x007e, blocks: (B:52:0x0086, B:54:0x0088, B:46:0x0077, B:50:0x0080), top: B:59:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0088 A[Catch: all -> 0x007e, DONT_GENERATE, TryCatch #8 {all -> 0x007e, blocks: (B:52:0x0086, B:54:0x0088, B:46:0x0077, B:50:0x0080), top: B:59:0x001e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap getBitmapAndDrawHeaderFooter() {
        Bitmap bitmap;
        Bitmap bitmapCopy;
        Bitmap bitmap2;
        BitmapData bitmapData = this.mBitmapData;
        Bitmap bitmap3 = null;
        if (bitmapData == null || bitmapData.isEmpty() || (bitmap = this.mBitmapData.getBitmap()) == null || bitmap.isRecycled()) {
            return null;
        }
        synchronized (bitmap) {
            try {
                try {
                    if (bitmap.isMutable()) {
                        bitmap2 = bitmap;
                    } else {
                        bitmapCopy = bitmap.copy(Bitmap.Config.RGB_565, true);
                        try {
                            bitmap.recycle();
                            try {
                                this.mBitmapData.setBitmap(bitmapCopy);
                                bitmap2 = null;
                                bitmap3 = bitmapCopy;
                            } catch (OutOfMemoryError e11) {
                                e = e11;
                                e.printStackTrace();
                                Bitmap bitmap4 = bitmapCopy;
                                bitmap2 = bitmap3;
                                bitmap3 = bitmap4;
                                if (bitmap3 != null) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                th.printStackTrace();
                                Bitmap bitmap42 = bitmapCopy;
                                bitmap2 = bitmap3;
                                bitmap3 = bitmap42;
                                if (bitmap3 != null) {
                                }
                            }
                        } catch (OutOfMemoryError e12) {
                            e = e12;
                            bitmap3 = bitmap;
                            e.printStackTrace();
                            Bitmap bitmap422 = bitmapCopy;
                            bitmap2 = bitmap3;
                            bitmap3 = bitmap422;
                            if (bitmap3 != null) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bitmap3 = bitmap;
                            th.printStackTrace();
                            Bitmap bitmap4222 = bitmapCopy;
                            bitmap2 = bitmap3;
                            bitmap3 = bitmap4222;
                            if (bitmap3 != null) {
                            }
                        }
                    }
                } finally {
                }
            } catch (OutOfMemoryError e13) {
                e = e13;
                bitmapCopy = null;
            } catch (Throwable th4) {
                th = th4;
                bitmapCopy = null;
            }
            try {
                if (bitmap3 != null) {
                    this.canvas = new Canvas(bitmap3);
                } else if (bitmap2 != null && !bitmap2.isRecycled() && bitmap2.isMutable()) {
                    this.canvas = new Canvas(bitmap2);
                }
                drawHeaderAndFooter(this.canvas);
            } catch (OutOfMemoryError e14) {
                e = e14;
                Bitmap bitmap5 = bitmap2;
                bitmapCopy = bitmap3;
                bitmap3 = bitmap5;
                e.printStackTrace();
                Bitmap bitmap42222 = bitmapCopy;
                bitmap2 = bitmap3;
                bitmap3 = bitmap42222;
                if (bitmap3 != null) {
                }
            } catch (Throwable th5) {
                th = th5;
                Bitmap bitmap6 = bitmap2;
                bitmapCopy = bitmap3;
                bitmap3 = bitmap6;
                th.printStackTrace();
                Bitmap bitmap422222 = bitmapCopy;
                bitmap2 = bitmap3;
                bitmap3 = bitmap422222;
                if (bitmap3 != null) {
                }
            }
            return bitmap3 != null ? bitmap3 : bitmap2;
        }
    }

    public byte[] getBitmapDatas() {
        return this.mBitmapData.getBitmapData();
    }

    public C23512e getBookReaderInfo() {
        return this.mBookReaderInfo;
    }

    public PointF getMaxSize() {
        return this.mBitmapData.maxSize;
    }

    public void setBitmapData(BitmapData bitmapData) {
        this.mBitmapData = bitmapData;
    }

    public void setFooter(String mFooter) {
        this.mFooter = mFooter;
    }

    public void setHeader(String mHeader) {
        this.mHeader = mHeader;
    }

    public String toString() {
        return "BitmapInfo [mHeader=" + this.mHeader + ", mFooter=" + this.mFooter + ", mPageNoRectF=" + this.mPageNoRectF + ", mBitmapData=" + this.mBitmapData + "]";
    }

    public BitmapInfo(C23512e mBookReaderInfo) {
        this.mBookReaderInfo = mBookReaderInfo;
    }
}
