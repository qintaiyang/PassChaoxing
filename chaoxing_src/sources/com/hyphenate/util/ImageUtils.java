package com.hyphenate.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import com.chaoxing.mobile.C19747o;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.tencent.open.SocialConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImageUtils {
    public static final int SCALE_IMAGE_HEIGHT = 960;
    public static final int SCALE_IMAGE_WIDTH = 640;

    public static Bitmap decodeScaleImage(String str, int i11, int i12) {
        BitmapFactory.Options bitmapOptions = getBitmapOptions(str);
        int iCalculateInSampleSize = calculateInSampleSize(bitmapOptions, i11, i12);
        EMLog.m113210d(SocialConstants.PARAM_IMG_URL, "original wid" + bitmapOptions.outWidth + " original height:" + bitmapOptions.outHeight + " sample:" + iCalculateInSampleSize);
        bitmapOptions.inSampleSize = iCalculateInSampleSize;
        bitmapOptions.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(str, bitmapOptions);
        int pictureDegree = readPictureDegree(str);
        if (bitmapDecodeFile == null || pictureDegree == 0) {
            return bitmapDecodeFile;
        }
        Bitmap bitmapRotateImageView = rotateImageView(pictureDegree, bitmapDecodeFile);
        bitmapDecodeFile.recycle();
        return bitmapRotateImageView;
    }

    public static BitmapFactory.Options getBitmapOptions(Context context, String str) {
        if (TextUtils.isEmpty(str) || !EMFileHelper.getInstance().isFileExist(context, str)) {
            return null;
        }
        String filePath = EMFileHelper.getInstance().getFilePath(context, str);
        if (!TextUtils.isEmpty(filePath)) {
            return getBitmapOptions(filePath);
        }
        try {
            return getBitmapOptions(context, Uri.parse(str));
        } catch (IOException e11) {
            EMLog.m113211e(SocialConstants.PARAM_IMG_URL, "get bitmap options fail by " + e11.getMessage());
            return null;
        }
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap) {
        return getRoundedCornerBitmap(bitmap, 6.0f);
    }

    public static String getScaledImage(Context context, String str) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            return str;
        }
        long length = file.length();
        EMLog.m113210d(SocialConstants.PARAM_IMG_URL, "original img size:" + length);
        if (length <= 102400) {
            EMLog.m113210d(SocialConstants.PARAM_IMG_URL, "use original small image");
            return str;
        }
        Bitmap bitmapDecodeScaleImage = decodeScaleImage(str, 640, SCALE_IMAGE_HEIGHT);
        try {
            File fileCreateTempFile = File.createTempFile("image", C19747o.f72588d, context.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            if (bitmapDecodeScaleImage != null) {
                bitmapDecodeScaleImage.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
            }
            fileOutputStream.close();
            EMLog.m113210d(SocialConstants.PARAM_IMG_URL, "compared to small fle" + fileCreateTempFile.getAbsolutePath() + " size:" + fileCreateTempFile.length());
            return fileCreateTempFile.getAbsolutePath();
        } catch (Exception e11) {
            e11.printStackTrace();
            return str;
        }
    }

    public static int readPictureDegree(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    public static int calculateInSampleSize(BitmapFactory.Options options, int i11, int i12) {
        int i13 = options.outHeight;
        int i14 = options.outWidth;
        if (i13 <= i12 && i14 <= i11) {
            return 1;
        }
        int iRound = Math.round(i13 / i12);
        int iRound2 = Math.round(i14 / i11);
        return iRound > iRound2 ? iRound : iRound2;
    }

    private static void checkBitmapOrientation(int i11, BitmapFactory.Options options) {
        if (i11 == 90 || i11 == 270) {
            int i12 = options.outHeight;
            options.outHeight = options.outWidth;
            options.outWidth = i12;
        }
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap, float f11) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f11, f11, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    public static Bitmap mergeImages(int i11, int i12, List<Bitmap> list) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-3355444);
        EMLog.m113210d(SocialConstants.PARAM_IMG_URL, "merge images to size:" + i11 + "*" + i12 + " with images:" + list.size());
        int i13 = list.size() <= 4 ? 2 : 3;
        int i14 = (i11 - 4) / i13;
        int i15 = 0;
        loop0: for (int i16 = 0; i16 < i13; i16++) {
            for (int i17 = 0; i17 < i13; i17++) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(list.get(i15), i14, i14, true);
                Bitmap roundedCornerBitmap = getRoundedCornerBitmap(bitmapCreateScaledBitmap, 2.0f);
                bitmapCreateScaledBitmap.recycle();
                canvas.drawBitmap(roundedCornerBitmap, (i17 * i14) + i17 + 2, (i16 * i14) + i16 + 2, (Paint) null);
                roundedCornerBitmap.recycle();
                i15++;
                if (i15 == list.size()) {
                    break loop0;
                }
            }
        }
        return bitmapCreateBitmap;
    }

    public static Bitmap rotateImageView(int i11, Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i11);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static Uri checkDegreeAndRestoreImage(Context context, Uri uri) throws IOException {
        Bitmap bitmapByUri;
        int pictureDegree;
        try {
            String filePath = EMFileHelper.getInstance().getFilePath(context, uri);
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i11 = 0;
            options.inJustDecodeBounds = false;
            if (!TextUtils.isEmpty(filePath)) {
                bitmapByUri = NBSBitmapFactoryInstrumentation.decodeFile(filePath, options);
                pictureDegree = readPictureDegree(filePath);
            } else {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                parcelFileDescriptorOpenFileDescriptor.close();
                bitmapByUri = getBitmapByUri(context, uri, options);
                if (Build.VERSION.SDK_INT >= 24) {
                    pictureDegree = readPictureDegree(context, uri);
                }
                if (bitmapByUri == null && i11 != 0) {
                    Bitmap bitmapRotateImageView = rotateImageView(i11, bitmapByUri);
                    bitmapByUri.recycle();
                    File fileCreateTempFile = File.createTempFile("image-" + System.currentTimeMillis(), C19747o.f72588d, context.getFilesDir());
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    if (bitmapRotateImageView != null) {
                        bitmapRotateImageView.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    }
                    fileOutputStream.close();
                    return Uri.fromFile(fileCreateTempFile);
                }
                return uri;
            }
            i11 = pictureDegree;
            if (bitmapByUri == null) {
            }
            return uri;
        } catch (Exception e11) {
            e11.printStackTrace();
            return uri;
        }
    }

    public static Bitmap getBitmapByUri(Context context, Uri uri, BitmapFactory.Options options) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
        Bitmap bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
        parcelFileDescriptorOpenFileDescriptor.close();
        return bitmapDecodeFileDescriptor;
    }

    public static long getFileLength(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return EMFileHelper.getInstance().getFileLength(str);
    }

    public static String getFilename(Context context, String str) {
        if (TextUtils.isEmpty(str) || !EMFileHelper.getInstance().isFileExist(context, Uri.parse(str))) {
            return "";
        }
        return EMFileHelper.getInstance().getFilename(str);
    }

    public static String getScaledImageByUri(Context context, String str) {
        Uri scaledImage;
        if (!TextUtils.isEmpty(str)) {
            EMLog.m113210d(SocialConstants.PARAM_IMG_URL, "original localPath: " + str);
            Uri uri = Uri.parse(str);
            if (EMFileHelper.getInstance().isFileExist(context, str)) {
                String filePath = EMFileHelper.getInstance().getFilePath(context, uri);
                if (!TextUtils.isEmpty(filePath)) {
                    return getScaledImage(context, filePath);
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    scaledImage = getScaledImage(context, uri);
                } else {
                    scaledImage = null;
                }
                if (scaledImage != null) {
                    return scaledImage.toString();
                }
            }
        }
        return str;
    }

    public static String getThumbnailImage(String str, int i11) throws IOException {
        Bitmap bitmapDecodeScaleImage = decodeScaleImage(str, i11, i11);
        try {
            File fileCreateTempFile = File.createTempFile("image", C19747o.f72588d);
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            if (bitmapDecodeScaleImage != null) {
                bitmapDecodeScaleImage.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
            }
            fileOutputStream.close();
            EMLog.m113210d(SocialConstants.PARAM_IMG_URL, "generate thumbnail image at:" + fileCreateTempFile.getAbsolutePath() + " size:" + fileCreateTempFile.length());
            return fileCreateTempFile.getAbsolutePath();
        } catch (Exception e11) {
            e11.printStackTrace();
            return str;
        }
    }

    public static Bitmap getVideoThumbnail(String str, int i11, int i12, int i13) {
        Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(str, i13);
        EMLog.m113210d("getVideoThumbnail", "video thumb width:" + bitmapCreateVideoThumbnail.getWidth());
        EMLog.m113210d("getVideoThumbnail", "video thumb height:" + bitmapCreateVideoThumbnail.getHeight());
        return ThumbnailUtils.extractThumbnail(bitmapCreateVideoThumbnail, i11, i12, 2);
    }

    public static String saveVideoThumb(File file, int i11, int i12, int i13) throws IOException {
        FileOutputStream fileOutputStream;
        Bitmap videoThumbnail = getVideoThumbnail(file.getAbsolutePath(), i11, i12, i13);
        File file2 = new File(PathUtil.getInstance().getVideoPath(), "th" + file.getName());
        try {
            file2.createNewFile();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        try {
            fileOutputStream = new FileOutputStream(file2);
        } catch (FileNotFoundException e12) {
            e12.printStackTrace();
            fileOutputStream = null;
        }
        videoThumbnail.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        if (fileOutputStream != null) {
            try {
                fileOutputStream.flush();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e14) {
                e14.printStackTrace();
            }
        }
        return file2.getAbsolutePath();
    }

    @RequiresApi(api = 24)
    public static int readPictureDegree(Context context, Uri uri) throws IOException {
        int i11 = 0;
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            C28177b.m113216a();
            int attributeInt = C28176a.m113215a(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                i11 = 180;
            } else if (attributeInt == 6) {
                i11 = 90;
            } else if (attributeInt == 8) {
                i11 = 270;
            }
            parcelFileDescriptorOpenFileDescriptor.close();
            return i11;
        } catch (IOException e11) {
            e11.printStackTrace();
            return i11;
        }
    }

    public static BitmapFactory.Options getBitmapOptions(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(str, options);
        checkBitmapOrientation(readPictureDegree(str), options);
        return options;
    }

    @RequiresApi(api = 24)
    public static Bitmap decodeScaleImage(Context context, Uri uri, int i11, int i12) throws IOException {
        BitmapFactory.Options bitmapOptions = getBitmapOptions(context, uri);
        int iCalculateInSampleSize = calculateInSampleSize(bitmapOptions, i11, i12);
        EMLog.m113210d(SocialConstants.PARAM_IMG_URL, "original wid" + bitmapOptions.outWidth + " original height:" + bitmapOptions.outHeight + " sample:" + iCalculateInSampleSize);
        bitmapOptions.inSampleSize = iCalculateInSampleSize;
        bitmapOptions.inJustDecodeBounds = false;
        Bitmap bitmapByUri = getBitmapByUri(context, uri, bitmapOptions);
        int pictureDegree = readPictureDegree(context, uri);
        if (bitmapByUri == null || pictureDegree == 0) {
            return bitmapByUri;
        }
        Bitmap bitmapRotateImageView = rotateImageView(pictureDegree, bitmapByUri);
        bitmapByUri.recycle();
        return bitmapRotateImageView;
    }

    public static BitmapFactory.Options getBitmapOptions(Context context, Uri uri) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
        NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
        parcelFileDescriptorOpenFileDescriptor.close();
        if (Build.VERSION.SDK_INT >= 24) {
            checkBitmapOrientation(readPictureDegree(context, uri), options);
        }
        return options;
    }

    @RequiresApi(api = 24)
    public static Uri getScaledImage(Context context, Uri uri) throws IOException {
        if (uri == null) {
            return uri;
        }
        try {
            if (EMFileHelper.getInstance().getFileLength(uri) <= 102400) {
                EMLog.m113210d(SocialConstants.PARAM_IMG_URL, "use original small image");
                return uri;
            }
            Bitmap bitmapDecodeScaleImage = decodeScaleImage(context, uri, 640, SCALE_IMAGE_HEIGHT);
            File fileCreateTempFile = File.createTempFile("image", C19747o.f72588d, context.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            if (bitmapDecodeScaleImage != null) {
                bitmapDecodeScaleImage.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
            }
            fileOutputStream.close();
            EMLog.m113210d(SocialConstants.PARAM_IMG_URL, "compared to small fle" + fileCreateTempFile.getAbsolutePath() + " size:" + fileCreateTempFile.length());
            return Uri.fromFile(fileCreateTempFile);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static Bitmap decodeScaleImage(Context context, int i11, int i12, int i13) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), i11, options);
        options.inSampleSize = calculateInSampleSize(options, i12, i13);
        options.inJustDecodeBounds = false;
        return NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), i11, options);
    }

    public static String getScaledImage(Context context, String str, int i11) throws IOException {
        File file = new File(str);
        if (file.exists()) {
            long length = file.length();
            EMLog.m113210d(SocialConstants.PARAM_IMG_URL, "original img size:" + length);
            if (length > 102400) {
                Bitmap bitmapDecodeScaleImage = decodeScaleImage(str, 640, SCALE_IMAGE_HEIGHT);
                try {
                    File file2 = new File(context.getExternalCacheDir(), "eaemobTemp" + i11 + C19747o.f72588d);
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    if (bitmapDecodeScaleImage != null) {
                        bitmapDecodeScaleImage.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
                    }
                    fileOutputStream.close();
                    EMLog.m113210d(SocialConstants.PARAM_IMG_URL, "compared to small fle" + file2.getAbsolutePath() + " size:" + file2.length());
                    return file2.getAbsolutePath();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
        return str;
    }
}
