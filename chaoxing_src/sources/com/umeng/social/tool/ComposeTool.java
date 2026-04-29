package com.umeng.social.tool;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ComposeTool {
    public static ComposeDirection direction = ComposeDirection.CUSTOM;
    public static int textColor = -16777216;
    public static int textsize = 18;
    public static int backgroundColor = -1;
    public static Typeface typeface = Typeface.DEFAULT;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ComposeDirection {
        UP,
        DOWN,
        LEFT,
        RIGHT,
        LEFTUP,
        LEFTDOWN,
        RIGHTUP,
        RIGHTDOWN,
        CUSTOM
    }

    public static Bitmap createCompose(Bitmap bitmap, Bitmap bitmap2, boolean z11, int i11) {
        if (bitmap == null || bitmap2 == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int width2 = bitmap2.getWidth();
        int height2 = bitmap2.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(z11 ? Math.max(width, width2) : width2 + width + i11, z11 ? height2 + height + i11 : Math.max(height, height2), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        if (z11) {
            canvas.drawBitmap(bitmap2, 0.0f, height + i11, (Paint) null);
            return bitmapCreateBitmap;
        }
        canvas.drawBitmap(bitmap2, width + i11, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    public static Bitmap createWaterMask(Bitmap bitmap, Bitmap bitmap2, int i11, int i12) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int width2 = bitmap2.getWidth();
        int i13 = (width / 2) - (width2 / 2);
        int height2 = (height / 2) - (bitmap2.getHeight() / 2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        if (direction == ComposeDirection.CUSTOM) {
            canvas.drawBitmap(bitmap2, i11, i12, (Paint) null);
            return bitmapCreateBitmap;
        }
        if (direction == ComposeDirection.UP) {
            canvas.drawBitmap(bitmap2, i13, 0.0f, (Paint) null);
            return bitmapCreateBitmap;
        }
        if (direction == ComposeDirection.DOWN) {
            canvas.drawBitmap(bitmap2, i13, height - r4, (Paint) null);
            return bitmapCreateBitmap;
        }
        if (direction == ComposeDirection.LEFT) {
            canvas.drawBitmap(bitmap2, 0.0f, height2, (Paint) null);
            return bitmapCreateBitmap;
        }
        if (direction == ComposeDirection.RIGHT) {
            canvas.drawBitmap(bitmap2, width - width2, height2, (Paint) null);
            return bitmapCreateBitmap;
        }
        if (direction == ComposeDirection.LEFTUP) {
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
            return bitmapCreateBitmap;
        }
        if (direction == ComposeDirection.LEFTDOWN) {
            canvas.drawBitmap(bitmap2, 0.0f, height - r4, (Paint) null);
            return bitmapCreateBitmap;
        }
        if (direction == ComposeDirection.RIGHTUP) {
            canvas.drawBitmap(bitmap2, width - width2, 0.0f, (Paint) null);
            return bitmapCreateBitmap;
        }
        if (direction == ComposeDirection.RIGHTDOWN) {
            canvas.drawBitmap(bitmap2, width - width2, height - r4, (Paint) null);
        }
        return bitmapCreateBitmap;
    }

    public static Bitmap createTextImage(String str, Bitmap bitmap, int i11, int i12) {
        Bitmap.Config config = bitmap.getConfig();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setColor(textColor);
        textPaint.setTextSize(textsize);
        textPaint.setDither(true);
        textPaint.setFilterBitmap(true);
        textPaint.setTypeface(typeface);
        StaticLayout staticLayout = new StaticLayout(str, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        textPaint.getTextBounds(str, 0, str.length(), new Rect());
        Bitmap bitmapCopy = bitmap.copy(config, true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width + (i11 * 2), height + staticLayout.getHeight() + (i12 * 4), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(backgroundColor);
        float f11 = i11;
        canvas.drawBitmap(bitmapCopy, f11, staticLayout.getHeight() + (i12 * 3), (Paint) null);
        canvas.translate(f11, i12);
        staticLayout.draw(canvas);
        return bitmapCreateBitmap;
    }
}
