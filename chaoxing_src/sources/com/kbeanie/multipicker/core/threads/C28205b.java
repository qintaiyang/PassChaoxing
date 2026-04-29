package com.kbeanie.multipicker.core.threads;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.C19747o;
import com.kbeanie.multipicker.api.entity.ChosenFile;
import com.kbeanie.multipicker.api.entity.ChosenImage;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import io.agora.rtc2.internal.CommonUtility;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import ky.InterfaceC37274c;
import ly.C37569a;
import ly.C37570b;
import ly.C37572d;
import ly.C37573e;
import ly.C37574f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.kbeanie.multipicker.core.threads.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28205b extends Thread {
    private static final String TAG = "b";
    protected static final int THUMBNAIL_BIG = 1;
    protected static final int THUMBNAIL_SMALL = 2;
    private final int cacheLocation;
    private InterfaceC37274c callback;
    protected final Context context;
    protected final List<? extends ChosenFile> files;
    private int requestId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.kbeanie.multipicker.core.threads.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28205b.this.callback.mo113392l3(C28205b.this.files);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private String[] getDataAndMimeType(Uri uri, String str, String[] strArr, String str2) {
        Uri uri2;
        String[] strArr2 = new String[2];
        Cursor cursorQuery = null;
        try {
            try {
                uri2 = uri;
            } catch (Exception unused) {
                uri2 = uri;
            }
            try {
                cursorQuery = this.context.getContentResolver().query(uri2, new String[]{"_data"}, str, strArr, null);
            } catch (Exception unused2) {
                strArr2[0] = uri2.toString();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return strArr2;
            }
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return strArr2;
                }
                return strArr2;
            }
            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
            strArr2[0] = string;
            strArr2[1] = guessMimeTypeFromUrl(string, str2);
            cursorQuery.close();
            return strArr2;
        } finally {
        }
    }

    public ChosenFile getFromContentProvider(ChosenFile chosenFile) throws Throwable {
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        ParcelFileDescriptor parcelFileDescriptor = null;
        try {
            try {
                String strGenerateFileName = generateFileName(chosenFile);
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.context.getContentResolver().openFileDescriptor(Uri.parse(chosenFile.getOriginalPath()), "r");
                try {
                    C37574f.m154506h(chosenFile.getOriginalPath(), parcelFileDescriptorOpenFileDescriptor);
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()));
                    try {
                        String strGuessContentTypeFromStream = URLConnection.guessContentTypeFromStream(bufferedInputStream);
                        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(bufferedInputStream);
                        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(strGenerateFileName));
                        try {
                            byte[] bArr = new byte[2048];
                            while (true) {
                                int i11 = bufferedInputStream2.read(bArr);
                                if (i11 <= 0) {
                                    break;
                                }
                                bufferedOutputStream.write(bArr, 0, i11);
                            }
                            C37574f.m154501c(bufferedOutputStream);
                            chosenFile.setOriginalPath(strGenerateFileName);
                            if (chosenFile.getMimeType() != null && chosenFile.getMimeType().contains("/*")) {
                                if (strGuessContentTypeFromStream == null || strGuessContentTypeFromStream.isEmpty()) {
                                    chosenFile.setMimeType(guessMimeTypeFromUrl(chosenFile.getOriginalPath(), chosenFile.getType()));
                                } else {
                                    chosenFile.setMimeType(strGuessContentTypeFromStream);
                                }
                            }
                            C37574f.m154499a(parcelFileDescriptorOpenFileDescriptor);
                            C37574f.m154501c(bufferedOutputStream);
                            C37574f.m154499a(bufferedOutputStream);
                            C37574f.m154499a(bufferedInputStream);
                            return chosenFile;
                        } catch (IOException e11) {
                            e = e11;
                            throw new PickerException(e);
                        } catch (Exception e12) {
                            e = e12;
                            throw new PickerException(e.getLocalizedMessage());
                        } catch (Throwable th2) {
                            th = th2;
                            parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                            C37574f.m154499a(parcelFileDescriptor);
                            C37574f.m154501c(bufferedOutputStream);
                            C37574f.m154499a(bufferedOutputStream);
                            C37574f.m154499a(bufferedInputStream);
                            throw th;
                        }
                    } catch (IOException e13) {
                        e = e13;
                    } catch (Exception e14) {
                        e = e14;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream = null;
                    }
                } catch (IOException e15) {
                    e = e15;
                } catch (Exception e16) {
                    e = e16;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedInputStream = null;
                    bufferedOutputStream = null;
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = null;
            }
        } catch (IOException e17) {
            e = e17;
        } catch (Exception e18) {
            e = e18;
        } catch (Throwable th6) {
            th = th6;
            bufferedInputStream = null;
            bufferedOutputStream = null;
            C37574f.m154499a(parcelFileDescriptor);
            C37574f.m154501c(bufferedOutputStream);
            C37574f.m154499a(bufferedOutputStream);
            C37574f.m154499a(bufferedInputStream);
            throw th;
        }
    }

    public ChosenFile getFromContentProviderAlternate(ChosenFile chosenFile) throws Throwable {
        BufferedInputStream bufferedInputStream;
        String strGuessContentTypeFromStream;
        String strGenerateFileName;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                InputStream inputStreamOpenInputStream = this.context.getContentResolver().openInputStream(Uri.parse(chosenFile.getOriginalPath()));
                bufferedInputStream = new BufferedInputStream(inputStreamOpenInputStream);
                try {
                    strGuessContentTypeFromStream = URLConnection.guessContentTypeFromStream(inputStreamOpenInputStream);
                    C37574f.m154507i(chosenFile.getOriginalPath(), bufferedInputStream);
                    strGenerateFileName = generateFileName(chosenFile);
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(strGenerateFileName));
                } catch (IOException e11) {
                    e = e11;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i11 = bufferedInputStream.read(bArr);
                    if (i11 <= 0) {
                        break;
                    }
                    bufferedOutputStream.write(bArr, 0, i11);
                }
                chosenFile.setOriginalPath(strGenerateFileName);
                if (chosenFile.getMimeType() != null && chosenFile.getMimeType().contains("/*")) {
                    if (strGuessContentTypeFromStream == null || strGuessContentTypeFromStream.isEmpty()) {
                        chosenFile.setMimeType(guessMimeTypeFromUrl(chosenFile.getOriginalPath(), chosenFile.getType()));
                    } else {
                        chosenFile.setMimeType(strGuessContentTypeFromStream);
                    }
                }
                C37574f.m154501c(bufferedOutputStream);
                C37574f.m154499a(bufferedInputStream);
                C37574f.m154499a(bufferedOutputStream);
                return chosenFile;
            } catch (IOException e12) {
                e = e12;
                throw new PickerException(e);
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream2 = bufferedOutputStream;
                C37574f.m154501c(bufferedOutputStream2);
                C37574f.m154499a(bufferedInputStream);
                C37574f.m154499a(bufferedOutputStream2);
                throw th;
            }
        } catch (IOException e13) {
            e = e13;
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = null;
        }
    }

    public int getOrientation(String str) {
        try {
            return new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 1;
        }
    }

    private void copyFileToFolder(ChosenFile chosenFile) throws PickerException {
        String str = TAG;
        C37572d.m154496a(str, "copyFileToFolder: folder: " + chosenFile.getDirectoryType());
        C37572d.m154496a(str, "copyFileToFolder: extension: " + chosenFile.getExtension());
        C37572d.m154496a(str, "copyFileToFolder: mimeType: " + chosenFile.getMimeType());
        C37572d.m154496a(str, "copyFileToFolder: type: " + chosenFile.getType());
        if (chosenFile.getType().equals("image")) {
            chosenFile.setDirectoryType(Environment.DIRECTORY_PICTURES);
        } else if (chosenFile.getType().equals("video")) {
            chosenFile.setDirectoryType(Environment.DIRECTORY_MOVIES);
        }
        String targetLocationToCopy = getTargetLocationToCopy(chosenFile);
        C37572d.m154496a(str, "copyFileToFolder: Out Path: " + targetLocationToCopy);
        if (targetLocationToCopy.equals(chosenFile.getOriginalPath())) {
            return;
        }
        try {
            File file = new File(chosenFile.getOriginalPath());
            File file2 = new File(targetLocationToCopy);
            C37570b.m154485c(file, file2);
            chosenFile.setOriginalPath(file2.getAbsolutePath());
        } catch (IOException e11) {
            e11.printStackTrace();
            throw new PickerException(e11);
        }
    }

    private ChosenFile downloadAndSaveFile(ChosenFile chosenFile) throws IOException {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(((HttpURLConnection) NBSInstrumentation.openConnection(new URL(chosenFile.getQueryUri()).openConnection())).getInputStream());
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(bufferedInputStream);
            String strGuessMimeTypeFromUrl = guessMimeTypeFromUrl(chosenFile.getQueryUri(), chosenFile.getType());
            if (strGuessMimeTypeFromUrl == null) {
                strGuessMimeTypeFromUrl = URLConnection.guessContentTypeFromStream(bufferedInputStream);
            }
            if (strGuessMimeTypeFromUrl == null && chosenFile.getQueryUri().contains(C3734b.f7400h)) {
                strGuessMimeTypeFromUrl = chosenFile.getType() + "/" + chosenFile.getQueryUri().substring(chosenFile.getQueryUri().lastIndexOf(C3734b.f7400h) + 1);
            }
            if (strGuessMimeTypeFromUrl == null) {
                strGuessMimeTypeFromUrl = chosenFile.getType() + "/*";
            }
            chosenFile.setMimeType(strGuessMimeTypeFromUrl);
            String strGenerateFileName = generateFileName(chosenFile);
            FileOutputStream fileOutputStream = new FileOutputStream(new File(strGenerateFileName));
            byte[] bArr = new byte[2048];
            while (true) {
                int i11 = bufferedInputStream2.read(bArr);
                if (i11 <= 0) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    bufferedInputStream2.close();
                    chosenFile.setOriginalPath(strGenerateFileName);
                    return chosenFile;
                }
                fileOutputStream.write(bArr, 0, i11);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return chosenFile;
        }
    }

    private ChosenFile getAbsolutePathIfAvailable(ChosenFile chosenFile) {
        String[] strArr = {"_data", "_display_name", "mime_type"};
        if (chosenFile.getQueryUri().startsWith("content://com.android.gallery3d.provider")) {
            chosenFile.setOriginalPath(Uri.parse(chosenFile.getQueryUri().replace("com.android.gallery3d", "com.google.android.gallery3d")).toString());
        } else {
            chosenFile.setOriginalPath(chosenFile.getQueryUri());
        }
        if (chosenFile.getOriginalPath().startsWith(CommonUtility.PREFIX_URI)) {
            try {
                Cursor cursorQuery = this.context.getContentResolver().query(Uri.parse(chosenFile.getOriginalPath()), strArr, null, null, null);
                cursorQuery.moveToFirst();
                try {
                    if (!chosenFile.getOriginalPath().contains("com.sec.android.gallery3d.provider")) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        C37572d.m154496a(TAG, "processFile: Path: " + string);
                        if (string != null) {
                            chosenFile.setOriginalPath(string);
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                try {
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                    if (string2 != null) {
                        chosenFile.setDisplayName(string2);
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                if (string3 != null) {
                    chosenFile.setMimeType(string3);
                }
                cursorQuery.close();
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
        if (chosenFile.getOriginalPath().startsWith("content:") && isDownloadsDocument(Uri.parse(chosenFile.getOriginalPath()))) {
            String[] pathAndMimeType = getPathAndMimeType(chosenFile);
            String str = pathAndMimeType[0];
            if (str != null) {
                chosenFile.setOriginalPath(str);
            }
            String str2 = pathAndMimeType[1];
            if (str2 != null) {
                chosenFile.setMimeType(str2);
            }
        }
        return chosenFile;
    }

    @TargetApi(19)
    private String[] getPathAndMimeType(ChosenFile chosenFile) {
        int i11 = Build.VERSION.SDK_INT;
        Uri uriWithAppendedId = Uri.parse(chosenFile.getOriginalPath());
        Uri uri = null;
        if (DocumentsContract.isDocumentUri(this.context, uriWithAppendedId)) {
            if (isDownloadsDocument(uriWithAppendedId)) {
                String documentId = DocumentsContract.getDocumentId(uriWithAppendedId);
                if (documentId.startsWith("raw:")) {
                    return new String[]{documentId.replaceFirst("raw:", ""), null};
                }
                if (i11 < 26) {
                    uriWithAppendedId = ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue());
                }
                return getDataAndMimeType(uriWithAppendedId, null, null, chosenFile.getType());
            }
            if (isMediaDocument(uriWithAppendedId)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uriWithAppendedId).split(Constants.COLON_SEPARATOR);
                String str = strArrSplit[0];
                if ("image".equals(str)) {
                    uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(str)) {
                    uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(str)) {
                    uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return getDataAndMimeType(uri, "_id=?", new String[]{strArrSplit[1]}, chosenFile.getType());
            }
        } else {
            if ("content".equalsIgnoreCase(uriWithAppendedId.getScheme())) {
                return getDataAndMimeType(uriWithAppendedId, null, null, chosenFile.getType());
            }
            if ("file".equalsIgnoreCase(uriWithAppendedId.getScheme())) {
                String path = uriWithAppendedId.getPath();
                return new String[]{path, guessMimeTypeFromUrl(path, chosenFile.getType())};
            }
        }
        return new String[]{null, null};
    }

    private boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    private boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    private boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    private void onDone() {
        try {
            if (this.callback != null) {
                ((Activity) this.context).runOnUiThread(new a());
            }
        } catch (NullPointerException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v7 */
    public String downScaleAndSaveImage(String str, int i11, int i12) throws Throwable {
        ?? r22;
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(str));
                Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(bufferedInputStream, null, options);
                if (bitmapDecodeStream != null) {
                    bitmapDecodeStream.recycle();
                }
                bufferedInputStream.close();
                int i13 = options.outWidth;
                int i14 = options.outHeight;
                int attributeInt = new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
                int i15 = attributeInt != 3 ? attributeInt != 6 ? attributeInt != 8 ? 0 : -90 : 90 : 180;
                if (i13 <= i14) {
                    i13 = i14;
                }
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                if (i13 > 3000) {
                    options2.inSampleSize = i11 * 6;
                } else if (i13 > 2000 && i13 <= 3000) {
                    options2.inSampleSize = i11 * 5;
                } else if (i13 > 1500 && i13 <= 2000) {
                    options2.inSampleSize = i11 * 4;
                } else if (i13 > 1000 && i13 <= 1500) {
                    options2.inSampleSize = i11 * 3;
                } else if (i13 <= 400 || i13 > 1000) {
                    options2.inSampleSize = i11;
                } else {
                    options2.inSampleSize = i11 * 2;
                }
                options2.inJustDecodeBounds = false;
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(str));
                Bitmap bitmapDecodeStream2 = NBSBitmapFactoryInstrumentation.decodeStream(bufferedInputStream2, null, options2);
                bufferedInputStream2.close();
                if (bitmapDecodeStream2 == null) {
                    C37574f.m154499a(null);
                    C37574f.m154501c(null);
                    C37574f.m154499a(null);
                    return null;
                }
                File file = new File(URLDecoder.decode(str, Charset.defaultCharset().name()));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(file.getParent());
                sb2.append(File.separator);
                sb2.append(file.getName().replace(C3734b.f7400h, "-scale-" + i11 + C3734b.f7400h));
                File file2 = new File(sb2.toString());
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                if (i15 != 0) {
                    try {
                        Matrix matrix = new Matrix();
                        matrix.setRotate(i15);
                        bitmapDecodeStream2 = Bitmap.createBitmap(bitmapDecodeStream2, 0, 0, bitmapDecodeStream2.getWidth(), bitmapDecodeStream2.getHeight(), matrix, false);
                    } catch (Exception unused) {
                        throw new PickerException("Error while generating thumbnail: " + i11 + " " + str);
                    }
                }
                bitmapDecodeStream2.compress(Bitmap.CompressFormat.JPEG, i12, fileOutputStream);
                String absolutePath = file2.getAbsolutePath();
                C37574f.m154499a(null);
                C37574f.m154501c(fileOutputStream);
                C37574f.m154499a(fileOutputStream);
                return absolutePath;
            } catch (Throwable th2) {
                th = th2;
                r22 = C3734b.f7400h;
                C37574f.m154499a(null);
                C37574f.m154501c(r22);
                C37574f.m154499a(r22);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
            r22 = 0;
            C37574f.m154499a(null);
            C37574f.m154501c(r22);
            C37574f.m154499a(r22);
            throw th;
        }
    }

    public ChosenImage ensureMaxWidthAndHeight(int i11, int i12, int i13, ChosenImage chosenImage) throws Throwable {
        Throwable th2;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(chosenImage.getOriginalPath()));
                    Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(bufferedInputStream, null, options);
                    if (bitmapDecodeStream != null) {
                        bitmapDecodeStream.recycle();
                    }
                    bufferedInputStream.close();
                    int i14 = options.outWidth;
                    int i15 = options.outHeight;
                    int[] iArrM154482a = C37569a.m154482a(i14, i15, i11, i12);
                    if (iArrM154482a[0] != i14 || iArrM154482a[1] != i15) {
                        String attribute = new ExifInterface(chosenImage.getOriginalPath()).getAttribute(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION);
                        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(chosenImage.getOriginalPath()));
                        options.inJustDecodeBounds = false;
                        Bitmap bitmapDecodeStream2 = NBSBitmapFactoryInstrumentation.decodeStream(bufferedInputStream2, null, options);
                        bufferedInputStream2.close();
                        if (bitmapDecodeStream2 != null) {
                            File file = new File(chosenImage.getOriginalPath());
                            chosenImage.setTempFile(file.getAbsolutePath());
                            File file2 = new File(file.getParent() + File.separator + file.getName().replace(C3734b.f7400h, "-resized."));
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                            try {
                                Matrix matrix = new Matrix();
                                matrix.postScale(iArrM154482a[0] / i14, iArrM154482a[1] / i15);
                                Bitmap.createBitmap(bitmapDecodeStream2, 0, 0, bitmapDecodeStream2.getWidth(), bitmapDecodeStream2.getHeight(), matrix, false).compress(Bitmap.CompressFormat.JPEG, i13, fileOutputStream2);
                                chosenImage.setOriginalPath(file2.getAbsolutePath());
                                ExifInterface exifInterface = new ExifInterface(file2.getAbsolutePath());
                                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, attribute);
                                exifInterface.saveAttributes();
                                chosenImage.setWidth(iArrM154482a[0]);
                                chosenImage.setHeight(iArrM154482a[1]);
                                fileOutputStream2.close();
                                fileOutputStream = fileOutputStream2;
                            } catch (Exception e11) {
                                e = e11;
                                fileOutputStream = fileOutputStream2;
                                e.printStackTrace();
                                C37574f.m154499a(fileOutputStream);
                                return chosenImage;
                            } catch (Throwable th3) {
                                th2 = th3;
                                fileOutputStream = fileOutputStream2;
                                try {
                                    C37574f.m154499a(fileOutputStream);
                                    throw th2;
                                } catch (PickerException e12) {
                                    e12.printStackTrace();
                                    throw th2;
                                }
                            }
                        }
                    }
                    C37574f.m154499a(fileOutputStream);
                    return chosenImage;
                } catch (PickerException e13) {
                    e13.printStackTrace();
                    return chosenImage;
                }
            } catch (Exception e14) {
                e = e14;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    public Activity getActivityFromContext() {
        return (Activity) this.context;
    }

    public SoftReference<Bitmap> getBitmapImage(String str) {
        return new SoftReference<>(NBSBitmapFactoryInstrumentation.decodeFile(Uri.fromFile(new File(str)).getPath()));
    }

    public String getHeightOfImage(String str) {
        String string = "";
        try {
            String attribute = new ExifInterface(str).getAttribute(androidx.exifinterface.media.ExifInterface.TAG_IMAGE_LENGTH);
            if (!"0".equals(attribute)) {
                return attribute;
            }
            SoftReference<Bitmap> bitmapImage = getBitmapImage(str);
            string = Integer.toString(bitmapImage.get().getHeight());
            bitmapImage.clear();
            return string;
        } catch (Exception e11) {
            e11.printStackTrace();
            return string;
        }
    }

    public String getTargetDirectory(String str) throws PickerException {
        int i11 = this.cacheLocation;
        return i11 != 100 ? i11 != 200 ? i11 != 300 ? i11 != 400 ? C37570b.m154492j(str, this.context) : C37570b.m154493k(this.context) : C37570b.m154490h(this.context) : C37570b.m154491i(str, this.context) : C37570b.m154492j(str, this.context);
    }

    public String getWidthOfImage(String str) {
        String string = "";
        try {
            String attribute = new ExifInterface(str).getAttribute(androidx.exifinterface.media.ExifInterface.TAG_IMAGE_WIDTH);
            if (!"0".equals(attribute)) {
                return attribute;
            }
            SoftReference<Bitmap> bitmapImage = getBitmapImage(str);
            string = Integer.toString(bitmapImage.get().getWidth());
            bitmapImage.clear();
            return string;
        } catch (Exception e11) {
            e11.printStackTrace();
            return string;
        }
    }

    public void postProcessFiles() {
        Iterator<? extends ChosenFile> it = this.files.iterator();
        while (it.hasNext()) {
            try {
                postProcess(it.next());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public void processFiles() throws Throwable {
        for (ChosenFile chosenFile : this.files) {
            try {
                chosenFile.setRequestId(this.requestId);
                String str = TAG;
                C37572d.m154496a(str, "processFile: Before: " + chosenFile.toString());
                processFile(chosenFile);
                postProcess(chosenFile);
                chosenFile.setSuccess(true);
                C37572d.m154496a(str, "processFile: Final Path: " + chosenFile.toString());
            } catch (PickerException e11) {
                e11.printStackTrace();
                chosenFile.setSuccess(false);
            }
        }
    }

    public void setFilePickerCallback(InterfaceC37274c interfaceC37274c) {
        this.callback = interfaceC37274c;
    }

    public void setRequestId(int i11) {
        this.requestId = i11;
    }

    public C28205b(Context context, List<? extends ChosenFile> list, int i11) {
        this.context = context;
        this.files = list;
        this.cacheLocation = i11;
    }

    private String generateFileName(ChosenFile chosenFile) throws PickerException {
        String str;
        String fileExtensionFromMimeType;
        String displayName = chosenFile.getDisplayName();
        if (displayName == null || displayName.isEmpty()) {
            displayName = UUID.randomUUID().toString();
        }
        if (!displayName.contains(C3734b.f7400h) && (fileExtensionFromMimeType = chosenFile.getFileExtensionFromMimeType()) != null && !fileExtensionFromMimeType.isEmpty()) {
            displayName = displayName + fileExtensionFromMimeType;
            chosenFile.setExtension(fileExtensionFromMimeType);
        }
        if (TextUtils.isEmpty(chosenFile.getMimeType())) {
            chosenFile.setMimeType(guessMimeTypeFromUrl(chosenFile.getOriginalPath(), chosenFile.getType()));
        }
        File file = new File(getTargetDirectory(chosenFile.getDirectoryType()) + File.separator + displayName);
        String str2 = displayName;
        int i11 = 0;
        while (file.exists()) {
            i11++;
            if (displayName.contains(C3734b.f7400h)) {
                int iLastIndexOf = displayName.lastIndexOf(C3734b.f7400h);
                str = displayName.substring(0, iLastIndexOf - 1) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i11 + C3734b.f7400h + displayName.substring(iLastIndexOf + 1);
            } else {
                str = displayName + "(" + i11 + ")";
            }
            str2 = str;
            file = new File(getTargetDirectory(chosenFile.getDirectoryType()) + File.separator + str2);
        }
        chosenFile.setDisplayName(str2);
        return getTargetDirectory(chosenFile.getDirectoryType()) + File.separator + str2;
    }

    private String getTargetLocationToCopy(ChosenFile chosenFile) throws PickerException {
        String fileExtensionFromMimeType;
        String displayName = chosenFile.getDisplayName();
        if (displayName == null || displayName.isEmpty()) {
            displayName = UUID.randomUUID().toString();
        }
        if (!displayName.contains(C3734b.f7400h) && (fileExtensionFromMimeType = chosenFile.getFileExtensionFromMimeType()) != null && !fileExtensionFromMimeType.isEmpty()) {
            displayName = displayName + fileExtensionFromMimeType;
            chosenFile.setExtension(fileExtensionFromMimeType);
        }
        return new File(getTargetDirectory(chosenFile.getDirectoryType()) + File.separator + displayName).getAbsolutePath();
    }

    private String guessExtensionFromUrl(String str) {
        try {
            return MimeTypeMap.getFileExtensionFromUrl(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private String guessMimeTypeFromUrl(String str, String str2) {
        String strGuessExtensionFromUrl = guessExtensionFromUrl(str);
        if (strGuessExtensionFromUrl == null || strGuessExtensionFromUrl.isEmpty()) {
            if (str.contains(C3734b.f7400h)) {
                strGuessExtensionFromUrl = str.substring(str.lastIndexOf(C3734b.f7400h) + 1);
            } else {
                strGuessExtensionFromUrl = "*";
            }
        }
        if (str2.equals("file")) {
            return C37573e.m154498a(strGuessExtensionFromUrl);
        }
        return str2 + "/" + strGuessExtensionFromUrl;
    }

    private void postProcess(ChosenFile chosenFile) throws PickerException {
        chosenFile.setCreatedAt(Calendar.getInstance().getTime());
        chosenFile.setSize(new File(chosenFile.getOriginalPath()).length());
        copyFileToFolder(chosenFile);
    }

    private void processFile(ChosenFile chosenFile) throws Throwable {
        String queryUri = chosenFile.getQueryUri();
        C37572d.m154496a(TAG, "processFile: uri" + queryUri);
        if (!queryUri.startsWith("file://") && !queryUri.startsWith("/")) {
            if (queryUri.startsWith("http")) {
                chosenFile = downloadAndSaveFile(chosenFile);
            } else if (queryUri.startsWith("content:")) {
                chosenFile = getAbsolutePathIfAvailable(chosenFile);
            }
        } else {
            chosenFile = sanitizeUri(chosenFile);
            chosenFile.setDisplayName(Uri.parse(chosenFile.getOriginalPath()).getLastPathSegment());
            chosenFile.setMimeType(guessMimeTypeFromUrl(chosenFile.getOriginalPath(), chosenFile.getType()));
        }
        if (chosenFile.getOriginalPath().startsWith("content:")) {
            chosenFile = getFromContentProvider(chosenFile);
        }
        if (chosenFile.getOriginalPath().startsWith("content:")) {
            chosenFile = getFromContentProviderAlternate(chosenFile);
        }
        try {
            String string = Uri.parse(Uri.decode(chosenFile.getOriginalPath())).toString();
            if (!string.equals(chosenFile.getOriginalPath())) {
                chosenFile.setOriginalPath(string);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private ChosenFile sanitizeUri(ChosenFile chosenFile) {
        if (chosenFile.getQueryUri().startsWith("file://")) {
            chosenFile.setOriginalPath(chosenFile.getQueryUri().substring(7));
        }
        return chosenFile;
    }

    public String generateFileNameForVideoPreviewImage() throws PickerException {
        return getTargetDirectory(Environment.DIRECTORY_PICTURES) + File.separator + (UUID.randomUUID().toString() + C19747o.f72588d);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        processFiles();
        if (this.callback != null) {
            onDone();
        }
    }
}
