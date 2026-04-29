package vi.com.gdi.bgl.android.java;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import java.nio.IntBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class EnvDrawText {
    private static final String DEVICE_VIVOX3L = "vivo X3L";
    private static final int FONT_STYLE_BOLD = 1;
    private static final int FONT_STYLE_ITALIC = 2;
    private static final int FONT_STYLE_NORMAL = 0;
    public static int[] buffer;
    private static Bitmap defaultFontBmp;
    public static SparseArray<C40758a> fontCache;
    private static Context mContext;
    private static String phonetype;

    private static Paint.Align getTextAlignedType(int i11) {
        return 1 == i11 ? Paint.Align.LEFT : 2 == i11 ? Paint.Align.RIGHT : Paint.Align.CENTER;
    }

    private static native boolean nativeIsBitmapSame(Bitmap bitmap, Bitmap bitmap2);

    private static synchronized int[] drawText(String str, int i11, int i12, int[] iArr, int i13, int i14, int i15, int i16, int i17) {
        Paint.FontMetrics fontMetrics;
        int i18;
        int iPow;
        int desiredWidth;
        int i19;
        int i21;
        int i22;
        Paint.FontMetrics fontMetrics2;
        int desiredWidth2;
        try {
            Canvas canvas = new Canvas();
            TextPaint textPaint = new TextPaint();
            if (TextUtils.isEmpty(phonetype)) {
                phonetype = Build.MODEL;
            }
            String str2 = phonetype;
            int i23 = (str2 == null || !str2.equals(DEVICE_VIVOX3L)) ? i12 : 0;
            textPaint.reset();
            textPaint.setSubpixelText(true);
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(i11);
            textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            textPaint.setTypeface(getTypeface(i23));
            if (i16 != 0) {
                textPaint.setStrokeWidth(i16);
                textPaint.setStrokeCap(Paint.Cap.ROUND);
                textPaint.setStrokeJoin(Paint.Join.ROUND);
                textPaint.setStyle(Paint.Style.STROKE);
            }
            int iIndexOf = str.indexOf(92, 0);
            Bitmap bitmap = null;
            if (iIndexOf == -1) {
                Paint.FontMetrics fontMetrics3 = textPaint.getFontMetrics();
                desiredWidth = (int) (Layout.getDesiredWidth(str, 0, str.length(), textPaint) + 0.5d);
                int iCeil = (int) Math.ceil(fontMetrics3.descent - fontMetrics3.ascent);
                iArr[0] = desiredWidth;
                iArr[1] = iCeil;
                if (iArr.length == 4) {
                    int iPow2 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth) / Math.log(2.0d)));
                    iPow = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(iCeil) / Math.log(2.0d)));
                    desiredWidth = iPow2;
                } else {
                    iPow = iCeil;
                }
                if (desiredWidth == 0 && iPow == 0) {
                    iPow = 0;
                    desiredWidth = 0;
                }
                if (iArr.length == 4) {
                    iArr[2] = desiredWidth;
                    iArr[3] = iPow;
                }
                if (desiredWidth > 0 && iPow > 0) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(desiredWidth, iPow, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap == null) {
                        return new int[0];
                    }
                    canvas.setBitmap(bitmapCreateBitmap);
                    bitmap = bitmapCreateBitmap;
                }
                if ((i15 & (-16777216)) == 0) {
                    canvas.drawColor(16777215);
                } else {
                    canvas.drawColor(i15);
                }
                if (i16 != 0) {
                    textPaint.setStrokeWidth(i16);
                    textPaint.setStrokeCap(Paint.Cap.ROUND);
                    textPaint.setStrokeJoin(Paint.Join.ROUND);
                    textPaint.setStyle(Paint.Style.STROKE);
                    textPaint.setColor(i14);
                    canvas.drawText(str, 0.0f, 0.0f - fontMetrics3.ascent, textPaint);
                }
                textPaint.setStyle(Paint.Style.FILL);
                textPaint.setColor(i13);
                canvas.drawText(str, 0.0f, 0.0f - fontMetrics3.ascent, textPaint);
            } else {
                int i24 = iIndexOf + 1;
                int desiredWidth3 = (int) (Layout.getDesiredWidth(str.substring(0, iIndexOf), textPaint) + 0.5d);
                int i25 = 2;
                while (true) {
                    int iIndexOf2 = str.indexOf(92, i24);
                    if (iIndexOf2 <= 0) {
                        break;
                    }
                    int desiredWidth4 = (int) (Layout.getDesiredWidth(str.substring(i24, iIndexOf2), textPaint) + 0.5d);
                    if (desiredWidth4 > desiredWidth3) {
                        desiredWidth3 = desiredWidth4;
                    }
                    i24 = iIndexOf2 + 1;
                    i25++;
                }
                if (i24 != str.length() && (desiredWidth2 = (int) (Layout.getDesiredWidth(str.substring(i24, str.length()), textPaint) + 0.5d)) > desiredWidth3) {
                    desiredWidth3 = desiredWidth2;
                }
                Paint.FontMetrics fontMetrics4 = textPaint.getFontMetrics();
                int iCeil2 = (int) Math.ceil(fontMetrics4.descent - fontMetrics4.ascent);
                int i26 = i25 * iCeil2;
                iArr[0] = desiredWidth3;
                iArr[1] = i26;
                if (iArr.length == 4) {
                    i18 = iCeil2;
                    fontMetrics = fontMetrics4;
                    int iPow3 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth3) / Math.log(2.0d)));
                    iPow = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(i26) / Math.log(2.0d)));
                    desiredWidth3 = iPow3;
                } else {
                    fontMetrics = fontMetrics4;
                    i18 = iCeil2;
                    iPow = i26;
                }
                if (desiredWidth3 == 0 && iPow == 0) {
                    iPow = 0;
                    desiredWidth = 0;
                } else {
                    desiredWidth = desiredWidth3;
                }
                if (iArr.length == 4) {
                    iArr[2] = desiredWidth;
                    iArr[3] = iPow;
                }
                if (desiredWidth > 0 && iPow > 0) {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(desiredWidth, iPow, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap2 == null) {
                        return new int[0];
                    }
                    canvas.setBitmap(bitmapCreateBitmap2);
                    bitmap = bitmapCreateBitmap2;
                }
                if ((i15 & (-16777216)) == 0) {
                    canvas.drawColor(16777215);
                } else {
                    canvas.drawColor(i15);
                }
                textPaint.setTextAlign(getTextAlignedType(i17));
                if (i17 == 1) {
                    i21 = 0;
                    i19 = 0;
                } else if (i17 == 2) {
                    i19 = 0;
                    i21 = iArr[0];
                } else {
                    i19 = 0;
                    i21 = iArr[0] / 2;
                }
                int i27 = 0;
                while (true) {
                    int iIndexOf3 = str.indexOf(92, i27);
                    if (iIndexOf3 <= 0) {
                        break;
                    }
                    String strSubstring = str.substring(i27, iIndexOf3);
                    Layout.getDesiredWidth(strSubstring, textPaint);
                    int i28 = iIndexOf3 + 1;
                    if (i16 != 0) {
                        textPaint.setStrokeWidth(i16);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i14);
                        i22 = i28;
                        fontMetrics2 = fontMetrics;
                        canvas.drawText(strSubstring, i21, (i19 * i18) - fontMetrics2.ascent, textPaint);
                    } else {
                        i22 = i28;
                        fontMetrics2 = fontMetrics;
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i13);
                    canvas.drawText(strSubstring, i21, (i19 * i18) - fontMetrics2.ascent, textPaint);
                    i19++;
                    i27 = i22;
                    fontMetrics = fontMetrics2;
                }
                Paint.FontMetrics fontMetrics5 = fontMetrics;
                if (i27 != str.length()) {
                    String strSubstring2 = str.substring(i27, str.length());
                    Layout.getDesiredWidth(strSubstring2, textPaint);
                    if (i16 != 0) {
                        textPaint.setStrokeWidth(i16);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i14);
                        canvas.drawText(strSubstring2, i21, (i19 * i18) - fontMetrics5.ascent, textPaint);
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i13);
                    canvas.drawText(strSubstring2, i21, (i19 * i18) - fontMetrics5.ascent, textPaint);
                }
            }
            Bitmap bitmap2 = bitmap;
            int[] iArr2 = new int[desiredWidth * iPow];
            if (bitmap2 != null) {
                bitmap2.copyPixelsToBuffer(IntBuffer.wrap(iArr2));
            }
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            return iArr2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static Bitmap drawTextAlpha(String str, int i11, int i12, int i13) {
        Bitmap bitmapCreateBitmap;
        int desiredWidth;
        Bitmap bitmapCreateBitmap2;
        Canvas canvas = new Canvas();
        TextPaint textPaint = new TextPaint();
        if (TextUtils.isEmpty(phonetype)) {
            phonetype = Build.MODEL;
        }
        String str2 = phonetype;
        int i14 = 0;
        int i15 = (str2 == null || !str2.equals(DEVICE_VIVOX3L)) ? i12 : 0;
        textPaint.reset();
        textPaint.setSubpixelText(false);
        textPaint.setAntiAlias(false);
        textPaint.setTextSize(i11);
        textPaint.setTypeface(getTypeface(i15));
        float f11 = (i13 * 1.3f) + 0.5f;
        int iIndexOf = str.indexOf(92, 0);
        if (iIndexOf == -1) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            int desiredWidth2 = (int) (Layout.getDesiredWidth(str, 0, str.length(), textPaint) + f11);
            int iCeil = (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
            if (desiredWidth2 <= 0 || iCeil <= 0) {
                bitmapCreateBitmap2 = null;
            } else {
                bitmapCreateBitmap2 = Bitmap.createBitmap(desiredWidth2, iCeil, Bitmap.Config.ALPHA_8);
                if (bitmapCreateBitmap2 == null) {
                    return bitmapCreateBitmap2;
                }
                bitmapCreateBitmap2.eraseColor(0);
                canvas.setBitmap(bitmapCreateBitmap2);
            }
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(str, f11 * 0.5f, 0.0f - fontMetrics.ascent, textPaint);
            return bitmapCreateBitmap2;
        }
        int i16 = iIndexOf + 1;
        int desiredWidth3 = (int) (Layout.getDesiredWidth(str.substring(0, iIndexOf), textPaint) + 0.5d);
        int i17 = 2;
        while (true) {
            int iIndexOf2 = str.indexOf(92, i16);
            if (iIndexOf2 <= 0) {
                break;
            }
            int i18 = i17;
            int desiredWidth4 = (int) (Layout.getDesiredWidth(str.substring(i16, iIndexOf2), textPaint) + 0.5d);
            if (desiredWidth4 > desiredWidth3) {
                desiredWidth3 = desiredWidth4;
            }
            i16 = iIndexOf2 + 1;
            i17 = i18 + 1;
        }
        int i19 = i17;
        if (i16 != str.length() && (desiredWidth = (int) (Layout.getDesiredWidth(str.substring(i16, str.length()), textPaint) + 0.5d)) > desiredWidth3) {
            desiredWidth3 = desiredWidth;
        }
        Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
        int i21 = desiredWidth3 + i13;
        int iCeil2 = ((int) Math.ceil(fontMetrics2.descent - fontMetrics2.ascent)) * i19;
        if (i21 <= 0 || iCeil2 <= 0) {
            bitmapCreateBitmap = null;
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(i21, iCeil2, Bitmap.Config.ALPHA_8);
            if (bitmapCreateBitmap == null) {
                return bitmapCreateBitmap;
            }
            bitmapCreateBitmap.eraseColor(0);
            canvas.setBitmap(bitmapCreateBitmap);
        }
        textPaint.setTextAlign(getTextAlignedType(3));
        float f12 = i21 - (f11 * 0.5f);
        int i22 = 0;
        while (true) {
            int iIndexOf3 = str.indexOf(92, i14);
            if (iIndexOf3 <= 0) {
                break;
            }
            String strSubstring = str.substring(i14, iIndexOf3);
            Layout.getDesiredWidth(strSubstring, textPaint);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(strSubstring, f12, (i22 * r10) - fontMetrics2.ascent, textPaint);
            i22++;
            i14 = iIndexOf3 + 1;
        }
        if (i14 != str.length()) {
            String strSubstring2 = str.substring(i14, str.length());
            Layout.getDesiredWidth(strSubstring2, textPaint);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(strSubstring2, f12, (i22 * r10) - fontMetrics2.ascent, textPaint);
        }
        return bitmapCreateBitmap;
    }

    private static synchronized Bitmap drawTextExt(String str, int i11, int i12, int[] iArr, int i13, int i14, int i15, int i16, int i17) {
        Paint.FontMetrics fontMetrics;
        int i18;
        int iPow;
        int i19;
        int i21;
        Paint.FontMetrics fontMetrics2;
        int desiredWidth;
        int i22;
        int i23;
        try {
            Canvas canvas = new Canvas();
            TextPaint textPaint = new TextPaint();
            if (TextUtils.isEmpty(phonetype)) {
                phonetype = Build.MODEL;
            }
            String str2 = phonetype;
            int i24 = (str2 == null || !str2.equals(DEVICE_VIVOX3L)) ? i12 : 0;
            textPaint.reset();
            textPaint.setSubpixelText(true);
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(i11);
            textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            textPaint.setTypeface(getTypeface(i24));
            if (i16 != 0) {
                textPaint.setStrokeWidth(i16);
                textPaint.setStrokeCap(Paint.Cap.ROUND);
                textPaint.setStrokeJoin(Paint.Join.ROUND);
                textPaint.setStyle(Paint.Style.STROKE);
            }
            int iIndexOf = str.indexOf(92, 0);
            Bitmap bitmap = null;
            if (iIndexOf == -1) {
                Paint.FontMetrics fontMetrics3 = textPaint.getFontMetrics();
                int desiredWidth2 = (int) (Layout.getDesiredWidth(str, 0, str.length(), textPaint) + 0.5d);
                int iCeil = (int) Math.ceil(fontMetrics3.descent - fontMetrics3.ascent);
                iArr[0] = desiredWidth2;
                iArr[1] = iCeil;
                if (iArr.length == 4) {
                    int iPow2 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth2) / Math.log(2.0d)));
                    iCeil = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(iCeil) / Math.log(2.0d)));
                    desiredWidth2 = iPow2;
                }
                if (desiredWidth2 == 0 && iCeil == 0) {
                    i22 = 0;
                    i23 = 0;
                } else {
                    i22 = iCeil;
                    i23 = desiredWidth2;
                }
                if (iArr.length == 4) {
                    iArr[2] = i23;
                    iArr[3] = i22;
                }
                if (i23 > 0 && i22 > 0) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i23, i22, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap == null) {
                        return bitmapCreateBitmap;
                    }
                    canvas.setBitmap(bitmapCreateBitmap);
                    bitmap = bitmapCreateBitmap;
                }
                if ((i15 & (-16777216)) == 0) {
                    canvas.drawColor(16777215);
                } else {
                    canvas.drawColor(i15);
                }
                if (i16 != 0) {
                    textPaint.setStrokeWidth(i16);
                    textPaint.setStrokeCap(Paint.Cap.ROUND);
                    textPaint.setStrokeJoin(Paint.Join.ROUND);
                    textPaint.setStyle(Paint.Style.STROKE);
                    textPaint.setColor(i14);
                    canvas.drawText(str, 0.0f, 0.0f - fontMetrics3.ascent, textPaint);
                }
                textPaint.setStyle(Paint.Style.FILL);
                textPaint.setColor(i13);
                canvas.drawText(str, 0.0f, 0.0f - fontMetrics3.ascent, textPaint);
            } else {
                int i25 = iIndexOf + 1;
                int desiredWidth3 = (int) (Layout.getDesiredWidth(str.substring(0, iIndexOf), textPaint) + 0.5d);
                int i26 = 2;
                while (true) {
                    int iIndexOf2 = str.indexOf(92, i25);
                    if (iIndexOf2 <= 0) {
                        break;
                    }
                    int desiredWidth4 = (int) (Layout.getDesiredWidth(str.substring(i25, iIndexOf2), textPaint) + 0.5d);
                    if (desiredWidth4 > desiredWidth3) {
                        desiredWidth3 = desiredWidth4;
                    }
                    i25 = iIndexOf2 + 1;
                    i26++;
                }
                if (i25 != str.length() && (desiredWidth = (int) (Layout.getDesiredWidth(str.substring(i25, str.length()), textPaint) + 0.5d)) > desiredWidth3) {
                    desiredWidth3 = desiredWidth;
                }
                Paint.FontMetrics fontMetrics4 = textPaint.getFontMetrics();
                int iCeil2 = (int) Math.ceil(fontMetrics4.descent - fontMetrics4.ascent);
                int i27 = i26 * iCeil2;
                iArr[0] = desiredWidth3;
                iArr[1] = i27;
                if (iArr.length == 4) {
                    i18 = iCeil2;
                    fontMetrics = fontMetrics4;
                    int iPow3 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth3) / Math.log(2.0d)));
                    iPow = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(i27) / Math.log(2.0d)));
                    desiredWidth3 = iPow3;
                } else {
                    fontMetrics = fontMetrics4;
                    i18 = iCeil2;
                    iPow = i27;
                }
                if (desiredWidth3 == 0 && iPow == 0) {
                    iPow = 0;
                    desiredWidth3 = 0;
                }
                if (iArr.length == 4) {
                    iArr[2] = desiredWidth3;
                    iArr[3] = iPow;
                }
                if (desiredWidth3 > 0 && iPow > 0) {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(desiredWidth3, iPow, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap2 == null) {
                        return bitmapCreateBitmap2;
                    }
                    canvas.setBitmap(bitmapCreateBitmap2);
                    bitmap = bitmapCreateBitmap2;
                }
                if ((i15 & (-16777216)) == 0) {
                    canvas.drawColor(16777215);
                } else {
                    canvas.drawColor(i15);
                }
                textPaint.setTextAlign(getTextAlignedType(i17));
                if (i17 == 1) {
                    i21 = 0;
                    i19 = 0;
                } else if (i17 == 2) {
                    i19 = 0;
                    i21 = iArr[0];
                } else {
                    i19 = 0;
                    i21 = iArr[0] / 2;
                }
                int i28 = 0;
                while (true) {
                    int iIndexOf3 = str.indexOf(92, i28);
                    if (iIndexOf3 <= 0) {
                        break;
                    }
                    String strSubstring = str.substring(i28, iIndexOf3);
                    Layout.getDesiredWidth(strSubstring, textPaint);
                    int i29 = iIndexOf3 + 1;
                    if (i16 != 0) {
                        textPaint.setStrokeWidth(i16);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i14);
                        fontMetrics2 = fontMetrics;
                        canvas.drawText(strSubstring, i21, (i19 * i18) - fontMetrics2.ascent, textPaint);
                    } else {
                        fontMetrics2 = fontMetrics;
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i13);
                    canvas.drawText(strSubstring, i21, (i19 * i18) - fontMetrics2.ascent, textPaint);
                    i19++;
                    i28 = i29;
                    fontMetrics = fontMetrics2;
                }
                Paint.FontMetrics fontMetrics5 = fontMetrics;
                if (i28 != str.length()) {
                    String strSubstring2 = str.substring(i28, str.length());
                    Layout.getDesiredWidth(strSubstring2, textPaint);
                    if (i16 != 0) {
                        textPaint.setStrokeWidth(i16);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i14);
                        canvas.drawText(strSubstring2, i21, (i19 * i18) - fontMetrics5.ascent, textPaint);
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i13);
                    canvas.drawText(strSubstring2, i21, (i19 * i18) - fontMetrics5.ascent, textPaint);
                }
            }
            return bitmap;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static Bitmap getTextBitmap() {
        Paint paint = new Paint();
        paint.setSubpixelText(true);
        paint.setAntiAlias(false);
        paint.setTextSize(12.0f);
        paint.setTypeface(Typeface.DEFAULT);
        float fMeasureText = paint.measureText("!");
        float fDescent = paint.descent() - paint.ascent();
        if (fMeasureText <= 0.0f) {
            fMeasureText = 3.0f;
        }
        if (fDescent <= 0.0f) {
            fDescent = 15.0f;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(fMeasureText), (int) Math.ceil(fDescent), Bitmap.Config.ALPHA_8);
        bitmapCreateBitmap.eraseColor(0);
        Canvas canvas = new Canvas();
        canvas.setBitmap(bitmapCreateBitmap);
        canvas.drawText("!", 0.0f, 0.0f - paint.ascent(), paint);
        return bitmapCreateBitmap;
    }

    private static Typeface getTypeface(int i11) {
        Typeface typeface = Typeface.DEFAULT;
        return i11 != 1 ? i11 != 2 ? typeface : Typeface.create(typeface, 2) : Typeface.DEFAULT_BOLD;
    }

    private static synchronized boolean isSystemFontChanged() {
        if (defaultFontBmp == null) {
            defaultFontBmp = getTextBitmap();
            return false;
        }
        Bitmap textBitmap = getTextBitmap();
        if (nativeIsBitmapSame(textBitmap, defaultFontBmp)) {
            textBitmap.recycle();
            return false;
        }
        defaultFontBmp.recycle();
        defaultFontBmp = Bitmap.createBitmap(textBitmap);
        textBitmap.recycle();
        return true;
    }

    public static synchronized void registFontCache(int i11, Typeface typeface) {
        if (i11 == 0 || typeface == null) {
            return;
        }
        try {
            if (fontCache == null) {
                fontCache = new SparseArray<>();
            }
            C40758a c40758a = fontCache.get(i11);
            if (c40758a == null) {
                C40758a c40758a2 = new C40758a();
                c40758a2.f148424a = typeface;
                c40758a2.f148425b++;
                fontCache.put(i11, c40758a2);
            } else {
                c40758a.f148425b++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void removeFontCache(int i11) {
        C40758a c40758a = fontCache.get(i11);
        if (c40758a == null) {
            return;
        }
        int i12 = c40758a.f148425b - 1;
        c40758a.f148425b = i12;
        if (i12 == 0) {
            fontCache.remove(i11);
        }
    }

    public static void setContext(Context context) {
        mContext = context;
    }

    private static short[] getTextSize(String str, int i11, int i12) {
        int length = str.length();
        if (length == 0) {
            return null;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setSubpixelText(true);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(i11);
        textPaint.setTypeface(getTypeface(i12));
        short[] sArr = new short[length];
        for (int i13 = 0; i13 < length; i13++) {
            sArr[i13] = (short) (Layout.getDesiredWidth(str, 0, r3, textPaint) + 0.5d);
        }
        return sArr;
    }

    private static float[] getTextSizeExt(String str, int i11, int i12) {
        if (str.length() == 0) {
            return null;
        }
        Paint paint = new Paint();
        paint.setSubpixelText(true);
        paint.setAntiAlias(true);
        paint.setTextSize(i11);
        paint.setTypeface(getTypeface(i12));
        return new float[]{paint.measureText(str), paint.descent() - paint.ascent()};
    }
}
