package com.rongkecloud.chat;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.rongkecloud.chat.RKCloudChatBaseMessage;
import com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl;
import com.rongkecloud.chat.util.ChatUtils;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ImageMessage extends RKCloudChatBaseMessage {
    private static final String TAG = "ImageMessage";
    public static final String TYPE = "IMAGE";

    public static ImageMessage buildForwardMsg(String str, String str2) {
        return buildMsg(str, str2, true);
    }

    public static ImageMessage buildMsg(String str, String str2) {
        return buildMsg(str, str2, false);
    }

    private static ImageMessage buildMsg(String str, String str2, boolean z11) throws Throwable {
        String userName = RKCloud.getUserName();
        Bitmap bitmapDecodeFile = null;
        if (TextUtils.isEmpty(str) || str.length() > 50 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(userName)) {
            RKCloudLog.m121565d(TAG, "buildMsg--params are error.");
            return null;
        }
        File file = new File(str2);
        if (!file.exists() || !file.isFile() || 0 == file.length()) {
            RKCloudLog.m121565d(TAG, "buildMsg--media file is null or not exist, or not real file. ");
            return null;
        }
        if (file.length() > RKCloud.getMediaMmsMaxSize()) {
            RKCloudLog.m121565d(TAG, "buildMsg--media file's length beyond maximum value. ");
            return null;
        }
        ImageMessage imageMessage = new ImageMessage();
        imageMessage.mMsgSerialNum = ChatUtils.createMsgSerialNum();
        imageMessage.mChatId = str.toLowerCase(Locale.US);
        imageMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
        imageMessage.mSender = userName;
        imageMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDING;
        imageMessage.mMsgTime = System.currentTimeMillis() / 1000;
        imageMessage.mCreatedTime = System.currentTimeMillis();
        imageMessage.mFileSize = file.length();
        imageMessage.mFileName = ChatUtils.getFileName(str2);
        String strReNameSendMMSFileName = RKCloudChatBaseMessage.reNameSendMMSFileName(file, imageMessage.mMsgSerialNum, z11, "images");
        imageMessage.mFilePath = strReNameSendMMSFileName;
        String thumbFilePath = getThumbFilePath(imageMessage.mMsgSerialNum, strReNameSendMMSFileName);
        imageMessage.mThumbPath = thumbFilePath;
        if (TextUtils.isEmpty(thumbFilePath)) {
            RKCloudLog.m121565d(TAG, "buildMsg--please check if your media file's type is correct.");
            return null;
        }
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(imageMessage.mFilePath, options);
                imageMessage.mImageWidth = options.outWidth;
                imageMessage.mImageHeight = options.outHeight;
                if (bitmapDecodeFile != null && !bitmapDecodeFile.isRecycled()) {
                    bitmapDecodeFile.recycle();
                }
                return imageMessage;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (bitmapDecodeFile != null && !bitmapDecodeFile.isRecycled()) {
                    bitmapDecodeFile.recycle();
                }
            }
        } catch (Throwable th2) {
            if (bitmapDecodeFile != null && !bitmapDecodeFile.isRecycled()) {
                bitmapDecodeFile.recycle();
            }
            throw th2;
        }
    }

    private static int getExifOrientation(String str) {
        ExifInterface exifInterface;
        int attributeInt;
        try {
            exifInterface = new ExifInterface(str);
        } catch (IOException e11) {
            e11.getStackTrace();
            exifInterface = null;
        }
        if (exifInterface != null && (attributeInt = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, -1)) != -1) {
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt == 6) {
                return 90;
            }
            if (attributeInt == 8) {
                return 270;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String getThumbFilePath(String str, String str2) throws Throwable {
        Throwable th2;
        Bitmap bitmapCreateBitmap;
        File file = new File(String.format("%s%s/%s_thumb", RKCloudChatMessageManagerImpl.getInstance().getUserRootDir(), "images", str));
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            return "";
        }
        FileOutputStream fileOutputStream = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPurgeable = true;
            options.inJustDecodeBounds = true;
            NBSBitmapFactoryInstrumentation.decodeFile(str2, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = getResampleSize(options.outWidth, options.outHeight, 200, 200);
            Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(str2, options);
            if (bitmapDecodeFile == null) {
                return "";
            }
            int exifOrientation = getExifOrientation(str2);
            Matrix matrix = new Matrix();
            if (bitmapDecodeFile.getWidth() > 200 || bitmapDecodeFile.getHeight() > 200) {
                float f11 = 200;
                float width = f11 / bitmapDecodeFile.getWidth();
                float height = f11 / bitmapDecodeFile.getHeight();
                bitmapDecodeFile = height < width ? Bitmap.createScaledBitmap(bitmapDecodeFile, (int) (height * bitmapDecodeFile.getWidth()), 200, true) : Bitmap.createScaledBitmap(bitmapDecodeFile, 200, (int) (width * bitmapDecodeFile.getHeight()), true);
            }
            Bitmap bitmap = bitmapDecodeFile;
            if (exifOrientation != 0) {
                matrix.setRotate(exifOrientation, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
            }
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            if (bitmapCreateBitmap != bitmap) {
                try {
                    try {
                        if (!bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                    } catch (Exception e11) {
                        e = e11;
                        e.getStackTrace();
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        if (bitmapCreateBitmap != null) {
                            bitmapCreateBitmap.recycle();
                        }
                        return "";
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    if (bitmapCreateBitmap != null) {
                        throw th2;
                    }
                    bitmapCreateBitmap.recycle();
                    throw th2;
                }
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream2);
                String absolutePath = file.getAbsolutePath();
                try {
                    fileOutputStream2.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
                bitmapCreateBitmap.recycle();
                return absolutePath;
            } catch (Exception e15) {
                e = e15;
                fileOutputStream = fileOutputStream2;
                e.getStackTrace();
                if (fileOutputStream != null) {
                }
                if (bitmapCreateBitmap != null) {
                }
                return "";
            } catch (Throwable th4) {
                th2 = th4;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                }
                if (bitmapCreateBitmap != null) {
                }
            }
        } catch (Exception e16) {
            e = e16;
            bitmapCreateBitmap = null;
        } catch (Throwable th5) {
            th2 = th5;
            bitmapCreateBitmap = null;
        }
    }

    public long getFileId() {
        return this.mFileId;
    }

    public String getFileName() {
        return this.mFileName;
    }

    public String getFilePath() {
        return this.mFilePath;
    }

    public long getFileSize() {
        return this.mFileSize;
    }

    public int getImageHeight() {
        return this.mImageHeight;
    }

    public int getImageWidth() {
        return this.mImageWidth;
    }

    public String getThumbPath() {
        return this.mThumbPath;
    }

    @Override // com.rongkecloud.chat.RKCloudChatBaseMessage
    public String getType() {
        return "IMAGE";
    }

    public static ImageMessage buildReceivedMsg(String str, String str2, String str3, long j11, String str4, long j12, long j13, int i11, int i12) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            ImageMessage imageMessage = new ImageMessage();
            imageMessage.mMsgSerialNum = str3;
            imageMessage.mChatId = str;
            imageMessage.mSender = str2;
            if (str2.equalsIgnoreCase(RKCloud.getUserName())) {
                imageMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
                imageMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.READED;
            } else {
                imageMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE;
                imageMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_RECEIVED;
            }
            if (j13 <= 0) {
                j13 = System.currentTimeMillis() / 1000;
            }
            imageMessage.mMsgTime = j13;
            imageMessage.mFileId = j11;
            imageMessage.mFileName = str4;
            imageMessage.mFileSize = j12;
            imageMessage.mImageWidth = i11;
            imageMessage.mImageHeight = i12;
            return imageMessage;
        }
        RKCloudLog.m121565d(TAG, "buildReceivedMsg--params are error.");
        return null;
    }

    private static int getResampleSize(int i11, int i12, int i13, int i14) {
        int iMax = Math.max(i11, i12);
        int iMax2 = Math.max(i13, i14);
        int i15 = 1;
        while (true) {
            if (i15 >= Integer.MAX_VALUE) {
                break;
            }
            if (i15 * iMax2 > iMax) {
                i15--;
                break;
            }
            i15++;
        }
        if (i15 <= 0) {
            return 1;
        }
        return i15;
    }
}
