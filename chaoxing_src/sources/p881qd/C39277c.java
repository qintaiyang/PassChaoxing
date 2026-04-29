package p881qd;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import ca.C3168a;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.media.MediaMetadata;
import com.chaoxing.android.provider.columns.MediaColumns;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.fanzhou.util.C26119y;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import p620ha.C33617e;
import p878q9.C39258a;
import p878q9.C39260c;
import p878q9.C39261d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qd.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39277c {

    /* renamed from: a */
    public static final int f142765a = 104857600;

    /* renamed from: b */
    public static Handler f142766b = new Handler(Looper.getMainLooper());

    /* JADX WARN: Removed duplicated region for block: B:53:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long m159849d(Context context, Uri uri) throws Throwable {
        MediaMetadataRetriever mediaMetadataRetriever;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = null;
        try {
            mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                    mediaMetadataRetriever.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    long j11 = (long) (Double.parseDouble(mediaMetadataRetriever.extractMetadata(9)) / 1000.0d);
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                    try {
                        mediaMetadataRetriever.release();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                    return j11;
                } catch (Exception e13) {
                    e = e13;
                    e.printStackTrace();
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    if (mediaMetadataRetriever == null) {
                        return 0L;
                    }
                    try {
                        mediaMetadataRetriever.release();
                        return 0L;
                    } catch (IOException e15) {
                        e15.printStackTrace();
                        return 0L;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (IOException e16) {
                        e16.printStackTrace();
                    }
                }
                if (mediaMetadataRetriever != null) {
                    throw th;
                }
                try {
                    mediaMetadataRetriever.release();
                    throw th;
                } catch (IOException e17) {
                    e17.printStackTrace();
                    throw th;
                }
            }
        } catch (Exception e18) {
            e = e18;
            mediaMetadataRetriever = null;
        } catch (Throwable th3) {
            th = th3;
            mediaMetadataRetriever = null;
            if (parcelFileDescriptorOpenFileDescriptor != null) {
            }
            if (mediaMetadataRetriever != null) {
            }
        }
    }

    /* renamed from: c */
    public static UploadAttachment m159848c(final Context context, UriFile uriFile, String str, int i11) throws Throwable {
        long jM159849d;
        if (uriFile != null && uriFile.getUri() != null) {
            String name = uriFile.getName();
            String strM159710c = C39260c.m159710c(uriFile.getName());
            long length = uriFile.length();
            Uri uri = uriFile.getUri();
            boolean z11 = true;
            double d11 = 0.0d;
            if (UriFile.isMediaUri(uriFile.getUri())) {
                MediaColumns mediaColumnsM135928w = C33617e.m135928w(context, uri, MediaColumns.SIMPLE_PROJECTION);
                if (mediaColumnsM135928w != null) {
                    double duration = mediaColumnsM135928w.getDuration() / 1000;
                    if (duration == 0.0d) {
                        jM159849d = m159849d(context, uri);
                        d11 = jM159849d;
                    } else {
                        d11 = duration;
                    }
                } else {
                    z11 = false;
                }
            } else {
                if (UriFile.isFileUri(uri)) {
                    String path = uri.getPath();
                    if (C33960f.m137137m(path) && new File(path).exists()) {
                        jM159849d = m159849d(context, uri);
                        d11 = jM159849d;
                    }
                }
                z11 = false;
            }
            if (z11) {
                Attachment attachment = new Attachment();
                attachment.setAttachmentType(29);
                AttVideo attVideo = new AttVideo();
                attVideo.setFileLength(length);
                attVideo.setFile_path(uri.toString());
                attVideo.setFileTitle(name);
                attVideo.setVideoLength((long) Math.ceil(d11));
                attVideo.setType(strM159710c);
                m159850e(context, uri, attVideo);
                attachment.setAtt_video(attVideo);
                UploadAttachment uploadAttachment = new UploadAttachment();
                uploadAttachment.setAttachment(attachment);
                uploadAttachment.setAttachmentType(29);
                uploadAttachment.setIsUploaded(0);
                uploadAttachment.setId(str);
                uploadAttachment.setFrom(i11);
                return uploadAttachment;
            }
            f142766b.post(new Runnable() { // from class: qd.b
                @Override // java.lang.Runnable
                public final void run() {
                    C6518a.m23606k(context, "无效视频文件").m23623s();
                }
            });
        }
        return null;
    }

    /* renamed from: b */
    public static long m159847b(Context context, Uri uri, int i11, long j11) {
        try {
            return C3168a.m5384c(context, uri, i11);
        } catch (Exception e11) {
            e11.printStackTrace();
            return j11;
        }
    }

    /* renamed from: e */
    public static void m159850e(Context context, Uri uri, AttVideo attVideo) throws IOException {
        MediaMetadata mediaMetadataExtract = MediaMetadata.extract(context, uri);
        attVideo.setVideoWidth(mediaMetadataExtract.videoWidth);
        attVideo.setVideoHeight(mediaMetadataExtract.videoHeight);
        Bitmap videoFrameAtTime = MediaMetadata.getVideoFrameAtTime(context, uri);
        if (videoFrameAtTime != null) {
            String absolutePath = new File(C39258a.m159704f(context).createDirectory("images").getDirectory(), C39261d.m159734k(C19747o.f72588d)).getAbsolutePath();
            if (C26119y.m106933l0(videoFrameAtTime, absolutePath, Bitmap.CompressFormat.JPEG, 100)) {
                attVideo.setCoverUrl(absolutePath);
            }
            videoFrameAtTime.recycle();
        }
    }
}
