package com.umeng.social.tool;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class UMWaterMark {
    static final int RELATIVE_POSITION_HORIZONTAL_LEFT = 4;
    static final int RELATIVE_POSITION_HORIZONTAL_RIGHT = 3;
    static final int RELATIVE_POSITION_VERTICAL_BOTTOM = 1;
    static final int RELATIVE_POSITION_VERTICAL_TOP = 2;
    private static final String TAG = "UMWaterMark";
    private int mBottomMargin;
    private Context mContext;
    private int mLeftMargin;
    private int mRightMargin;
    private int mTopMargin;
    private float mScale = 0.3f;
    private Rect mAnchorMarkRect = new Rect();
    private int mVerticalRelativePosition = -1;
    private int mHorizontalRelativePosition = -1;
    private int mGravity = 51;
    private boolean mIsTransparent = false;
    private boolean mIsBringToFront = false;
    private float mAlpha = -1.0f;
    private int mDegree = -1;
    private Rect mMeasureRect = new Rect();

    public void bringToFront() {
        this.mIsBringToFront = true;
    }

    public void clearRelativePosition() {
        this.mHorizontalRelativePosition = -1;
        this.mVerticalRelativePosition = -1;
    }

    public Bitmap compound(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap;
        Canvas canvas;
        try {
            if (bitmap == null) {
                Log.e(TAG, "scr bitmap is null");
                return null;
            }
            Bitmap markBitmap = getMarkBitmap();
            if (markBitmap == null) {
                Log.e(TAG, "mark bitmap is null");
                return bitmap;
            }
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width <= 0 || height <= 0) {
                Log.e(TAG, "mark bitmap is error, markWidth:" + width + ", markHeight:" + height);
                return bitmap;
            }
            int markWidth = getMarkWidth();
            int markHeight = getMarkHeight();
            if (markWidth > 0 && markHeight > 0) {
                if (this.mIsTransparent) {
                    bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    canvas = new Canvas(bitmapCreateBitmap);
                    canvas.drawColor(0);
                } else {
                    bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
                    canvas = new Canvas(bitmapCreateBitmap);
                }
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                Matrix matrix = new Matrix();
                float fMin = (this.mScale * Math.min(bitmap.getWidth(), bitmap.getHeight())) / Math.max(markWidth, markHeight);
                matrix.postScale(fMin, fMin, getScaleAnchorX(markWidth), getScaleAnchorY(markHeight));
                int i11 = this.mDegree;
                if (i11 != -1) {
                    matrix.postRotate(i11, markWidth / 2, markHeight / 2);
                }
                matrix.postTranslate(isHorizontalRelativePosition() ? getRelativeDx(width) : getDx(width), isVerticalRelativePosition() ? getRelativeDy(height) : getDy(height));
                if (this.mAlpha != -1.0f) {
                    Paint paint = new Paint();
                    paint.setAlpha((int) (this.mAlpha * 255.0f));
                    canvas.drawBitmap(markBitmap, matrix, paint);
                } else {
                    canvas.drawBitmap(markBitmap, matrix, null);
                }
                safelyRecycleBitmap(bitmap);
                safelyRecycleBitmap(markBitmap);
                releaseResource();
                return bitmapCreateBitmap;
            }
            Log.e(TAG, "mark bitmap is error, markWidth:" + markWidth + ", markHeight:" + markHeight);
            return bitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public Bitmap getMarkBitmap() {
        return null;
    }

    public void setAlpha(float f11) {
        if (f11 < 0.0f || f11 > 1.0f) {
            return;
        }
        this.mAlpha = f11;
    }

    public void setScale(float f11) {
        if (f11 < 0.0f || f11 > 1.0f) {
            return;
        }
        this.mScale = f11;
    }

    public void setTransparent() {
        this.mIsTransparent = true;
    }

    private float getDx(int i11) {
        int iDip2px = dip2px(this.mLeftMargin);
        int i12 = -dip2px(this.mRightMargin);
        int i13 = this.mGravity & 7;
        if (i13 != 1) {
            return i13 != 5 ? iDip2px : (i11 - getMarkWidth()) + i12;
        }
        if (iDip2px == 0) {
            iDip2px = i12;
        }
        return (((i11 - getMarkWidth()) * 1.0f) / 2.0f) + iDip2px;
    }

    private float getDy(int i11) {
        int i12 = -dip2px(this.mBottomMargin);
        int iDip2px = dip2px(this.mTopMargin);
        int i13 = this.mGravity & 112;
        if (i13 != 16) {
            return i13 != 80 ? iDip2px : (i11 - getMarkHeight()) + i12;
        }
        if (iDip2px != 0) {
            i12 = iDip2px;
        }
        return (((i11 - getMarkHeight()) * 1.0f) / 2.0f) + i12;
    }

    private float getRelativeDx(int i11) {
        Rect rect = this.mAnchorMarkRect;
        float f11 = rect.left;
        float f12 = rect.right;
        int i12 = this.mHorizontalRelativePosition;
        if (i12 == 3) {
            return f12 + dip2px(this.mLeftMargin);
        }
        if (i12 != 4) {
            return getDx(i11);
        }
        return (f11 - getMarkWidth()) + (-dip2px(this.mRightMargin));
    }

    private float getRelativeDy(int i11) {
        Rect rect = this.mAnchorMarkRect;
        float f11 = rect.top;
        float f12 = rect.bottom;
        int i12 = this.mVerticalRelativePosition;
        if (i12 == 1) {
            return f12 + dip2px(this.mTopMargin);
        }
        if (i12 != 2) {
            return getDy(i11);
        }
        return (f11 - getMarkHeight()) + (-dip2px(this.mBottomMargin));
    }

    private float getScaleAnchorX(int i11) {
        int i12 = this.mGravity & 7;
        if (i12 == 1) {
            return i11 / 2;
        }
        if (i12 != 5) {
            return 0.0f;
        }
        return i11;
    }

    private float getScaleAnchorY(int i11) {
        int i12 = this.mGravity & 112;
        if (i12 == 16) {
            return i11 / 2;
        }
        if (i12 != 80) {
            return 0.0f;
        }
        return i11;
    }

    private void safelyRecycleBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                bitmap.recycle();
            } catch (Exception unused) {
            }
        }
    }

    public int dip2px(float f11) {
        return (int) ((f11 * this.mContext.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public boolean isBringToFront() {
        return this.mIsBringToFront;
    }

    public boolean isHorizontalRelativePosition() {
        return this.mHorizontalRelativePosition != -1;
    }

    public boolean isVerticalRelativePosition() {
        return this.mVerticalRelativePosition != -1;
    }

    public void setAnchorMarkHorizontalRect(Rect rect) {
        Rect rect2 = this.mAnchorMarkRect;
        rect2.set(rect.left, rect2.top, rect.right, rect2.bottom);
    }

    public void setAnchorMarkVerticalRect(Rect rect) {
        this.mAnchorMarkRect = rect;
        rect.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public void setGravity(int i11) {
        if (i11 > 0 && this.mGravity != i11) {
            this.mGravity = i11;
        }
    }

    public void setHorizontalRelativePosition(int i11) {
        this.mHorizontalRelativePosition = i11;
    }

    public void setMargins(int i11, int i12, int i13, int i14) {
        this.mLeftMargin = i11;
        this.mTopMargin = i12;
        this.mRightMargin = i13;
        this.mBottomMargin = i14;
    }

    public void setRotate(int i11) {
        if (i11 < 0 || i11 > 360) {
            return;
        }
        this.mDegree = i11;
    }

    public void setVerticalRelativePosition(int i11) {
        this.mVerticalRelativePosition = i11;
    }

    private int getMarkHeight() {
        if (getMarkBitmap() == null) {
            return -1;
        }
        return getMarkBitmap().getHeight();
    }

    private int getMarkWidth() {
        if (getMarkBitmap() == null) {
            return -1;
        }
        return getMarkBitmap().getWidth();
    }

    public Rect onMeasure(int i11, int i12) {
        int dx2;
        int markWidth;
        int markHeight;
        int dy2 = 0;
        if (!isHorizontalRelativePosition()) {
            dx2 = (int) getDx(i11);
            markWidth = getMarkWidth() + dx2;
        } else {
            dx2 = 0;
            markWidth = 0;
        }
        if (!isVerticalRelativePosition()) {
            dy2 = (int) getDy(i12);
            markHeight = getMarkHeight() + dy2;
        } else {
            markHeight = 0;
        }
        this.mMeasureRect.set(dx2, dy2, markWidth, markHeight);
        return this.mMeasureRect;
    }

    public void releaseResource() {
    }
}
