package com.chaoxing.mobile.util;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.media.MediaMetadata;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22795t0 {

    /* renamed from: a */
    public static Handler f84216a = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.t0$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public a(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6518a.m23606k(this.val$context, "无效视频文件").m23623s();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.t0$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public b(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6518a.m23606k(this.val$context, "视频文件超过200M").m23623s();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.t0$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public c(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6518a.m23606k(this.val$context, "无效视频文件").m23623s();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01b4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0115 -> B:95:0x0132). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Attachment m91471a(Context context, Uri videoUri) throws IOException {
        Attachment attachment;
        File file;
        MediaMetadataRetriever mediaMetadataRetriever;
        String strExtractMetadata;
        String strSubstring;
        double d11;
        if (videoUri == null) {
            return null;
        }
        String string = videoUri.toString();
        String strSubstring2 = CommonUtility.PREFIX_URI;
        String name = "";
        double d12 = 0.0d;
        long length = 0;
        if (string.startsWith(CommonUtility.PREFIX_URI)) {
            Cursor cursorQuery = context.getContentResolver().query(videoUri, null, null, null, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                attachment = null;
                strSubstring = "";
                file = null;
            } else {
                try {
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("title"));
                    try {
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        d12 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("duration"));
                        length = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_size"));
                        if (TextUtils.isEmpty(string3)) {
                            attachment = null;
                            d11 = 1000.0d;
                            file = null;
                        } else {
                            file = new File(string3);
                            attachment = null;
                            d11 = 1000.0d;
                            try {
                                String strSubstring3 = string3.substring(string3.lastIndexOf("/") + 1, string3.length());
                                name = strSubstring3.substring(strSubstring3.lastIndexOf(C3734b.f7400h) + 1, strSubstring3.length());
                            } catch (Exception unused) {
                                strSubstring = name;
                                name = string2;
                                cursorQuery.close();
                                String strM91347b = C22770h.m91347b(context, videoUri);
                                file = new File(strM91347b);
                                if (file.isFile()) {
                                    mediaMetadataRetriever = new MediaMetadataRetriever();
                                    try {
                                        try {
                                            try {
                                                mediaMetadataRetriever.setDataSource(strM91347b);
                                                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(9);
                                                String strSubstring4 = videoUri.getPath().substring(videoUri.getPath().lastIndexOf("/") + 1, videoUri.getPath().length());
                                                strSubstring = strSubstring4.substring(strSubstring4.lastIndexOf(C3734b.f7400h) + 1, strSubstring4.length());
                                                name = file.getName();
                                                length = file.length();
                                                d12 = Double.parseDouble(strExtractMetadata2) / d11;
                                                mediaMetadataRetriever.release();
                                            } catch (Exception e11) {
                                                e11.printStackTrace();
                                                mediaMetadataRetriever.release();
                                            }
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                        }
                                    } finally {
                                    }
                                }
                                strSubstring2 = strSubstring;
                                if (file != null) {
                                }
                                f84216a.post(new c(context));
                                return attachment;
                            }
                        }
                        cursorQuery.close();
                        strSubstring = name;
                        name = string2;
                    } catch (Exception unused2) {
                        attachment = null;
                        d11 = 1000.0d;
                    }
                } catch (Exception unused3) {
                    attachment = null;
                    d11 = 1000.0d;
                    strSubstring = "";
                }
            }
            strSubstring2 = strSubstring;
        } else {
            attachment = null;
            file = new File(videoUri.getPath());
            if (file.isFile()) {
                mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    try {
                        try {
                            mediaMetadataRetriever.setDataSource(videoUri.getPath());
                            strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                            strSubstring2 = videoUri.getPath().substring(videoUri.getPath().lastIndexOf("/") + 1, videoUri.getPath().length());
                        } catch (Exception e13) {
                            e = e13;
                            strSubstring2 = "";
                        }
                        try {
                            strSubstring2 = strSubstring2.substring(strSubstring2.lastIndexOf(C3734b.f7400h) + 1, strSubstring2.length());
                            name = file.getName();
                            length = file.length();
                            d12 = Double.parseDouble(strExtractMetadata) / 1000.0d;
                            mediaMetadataRetriever.release();
                        } catch (Exception e14) {
                            e = e14;
                            e.printStackTrace();
                            mediaMetadataRetriever.release();
                            if (file != null) {
                            }
                            f84216a.post(new c(context));
                            return attachment;
                        }
                    } finally {
                    }
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
            } else {
                strSubstring2 = "";
            }
        }
        if (file != null || !file.isFile()) {
            f84216a.post(new c(context));
            return attachment;
        }
        if (file.length() > 209715200) {
            f84216a.post(new b(context));
            return attachment;
        }
        Attachment attachment2 = new Attachment();
        attachment2.setAttachmentType(29);
        AttVideo attVideo = new AttVideo();
        attVideo.setFileLength(length);
        attVideo.setFile_path(file.getPath());
        attVideo.setFileTitle(name);
        attVideo.setVideoLength((long) Math.ceil(d12));
        attVideo.setType(strSubstring2);
        m91473c(context, file.getPath(), attVideo);
        attachment2.setAtt_video(attVideo);
        return attachment2;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x01bc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0112 -> B:89:0x012f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x019e -> B:82:0x01ba). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static UploadAttachment m91472b(Context context, Uri videoUri, String note_cid, int from) {
        UploadAttachment uploadAttachment;
        File file;
        MediaMetadataRetriever mediaMetadataRetriever;
        String strExtractMetadata;
        String strSubstring;
        double d11;
        if (videoUri == null) {
            return null;
        }
        String string = videoUri.toString();
        String strSubstring2 = CommonUtility.PREFIX_URI;
        String name = "";
        double d12 = 0.0d;
        long length = 0;
        if (string.startsWith(CommonUtility.PREFIX_URI)) {
            Cursor cursorQuery = context.getContentResolver().query(videoUri, null, null, null, null);
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst()) {
                    try {
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("title"));
                        try {
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            d12 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("duration"));
                            length = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_size"));
                            if (TextUtils.isEmpty(string3)) {
                                uploadAttachment = null;
                                d11 = 1000.0d;
                                file = null;
                            } else {
                                file = new File(string3);
                                uploadAttachment = null;
                                d11 = 1000.0d;
                                try {
                                    String strSubstring3 = string3.substring(string3.lastIndexOf("/") + 1, string3.length());
                                    name = strSubstring3.substring(strSubstring3.lastIndexOf(C3734b.f7400h) + 1, strSubstring3.length());
                                } catch (Exception unused) {
                                    strSubstring = name;
                                    name = string2;
                                    String strM91347b = C22770h.m91347b(context, videoUri);
                                    file = new File(strM91347b);
                                    if (file.isFile()) {
                                        mediaMetadataRetriever = new MediaMetadataRetriever();
                                        try {
                                            try {
                                                try {
                                                    mediaMetadataRetriever.setDataSource(strM91347b);
                                                    String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(9);
                                                    String strSubstring4 = videoUri.getPath().substring(videoUri.getPath().lastIndexOf("/") + 1, videoUri.getPath().length());
                                                    strSubstring = strSubstring4.substring(strSubstring4.lastIndexOf(C3734b.f7400h) + 1, strSubstring4.length());
                                                    name = file.getName();
                                                    length = file.length();
                                                    d12 = Double.parseDouble(strExtractMetadata2) / d11;
                                                    mediaMetadataRetriever.release();
                                                } finally {
                                                }
                                            } catch (Exception e11) {
                                                e11.printStackTrace();
                                                mediaMetadataRetriever.release();
                                            }
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                        }
                                    }
                                    cursorQuery.close();
                                    strSubstring2 = strSubstring;
                                    if (file != null) {
                                    }
                                    f84216a.post(new a(context));
                                    return uploadAttachment;
                                }
                            }
                            cursorQuery.close();
                            strSubstring = name;
                            name = string2;
                        } catch (Exception unused2) {
                            uploadAttachment = null;
                            d11 = 1000.0d;
                        }
                    } catch (Exception unused3) {
                        uploadAttachment = null;
                        d11 = 1000.0d;
                        strSubstring = "";
                    }
                } else {
                    uploadAttachment = null;
                    strSubstring = "";
                    file = null;
                }
                try {
                    cursorQuery.close();
                } catch (Exception unused4) {
                }
            } else {
                uploadAttachment = null;
                strSubstring = "";
                file = null;
            }
            strSubstring2 = strSubstring;
        } else {
            uploadAttachment = null;
            file = new File(videoUri.getPath());
            if (file.isFile()) {
                mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    try {
                        try {
                            mediaMetadataRetriever.setDataSource(videoUri.getPath());
                            strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                            strSubstring2 = videoUri.getPath().substring(videoUri.getPath().lastIndexOf("/") + 1, videoUri.getPath().length());
                        } finally {
                        }
                    } catch (Exception e13) {
                        e = e13;
                        strSubstring2 = "";
                    }
                    try {
                        strSubstring2 = strSubstring2.substring(strSubstring2.lastIndexOf(C3734b.f7400h) + 1, strSubstring2.length());
                        name = file.getName();
                        length = file.length();
                        d12 = Double.parseDouble(strExtractMetadata) / 1000.0d;
                        mediaMetadataRetriever.release();
                    } catch (Exception e14) {
                        e = e14;
                        e.printStackTrace();
                        mediaMetadataRetriever.release();
                        if (file != null) {
                        }
                        f84216a.post(new a(context));
                        return uploadAttachment;
                    }
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
            } else {
                strSubstring2 = "";
            }
        }
        if (file != null || !file.isFile()) {
            f84216a.post(new a(context));
            return uploadAttachment;
        }
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(29);
        AttVideo attVideo = new AttVideo();
        attVideo.setFileLength(length);
        attVideo.setFile_path(file.getPath());
        attVideo.setFileTitle(name);
        attVideo.setVideoLength((long) Math.ceil(d12));
        attVideo.setType(strSubstring2);
        m91473c(context, file.getPath(), attVideo);
        attachment.setAtt_video(attVideo);
        UploadAttachment uploadAttachment2 = new UploadAttachment();
        uploadAttachment2.setAttachment(attachment);
        uploadAttachment2.setAttachmentType(29);
        uploadAttachment2.setIsUploaded(0);
        uploadAttachment2.setId(note_cid);
        uploadAttachment2.setFrom(from);
        return uploadAttachment2;
    }

    /* renamed from: c */
    public static void m91473c(Context context, String path, AttVideo attVideo) throws IOException {
        Uri uriFromFile = Uri.fromFile(new File(path));
        MediaMetadata mediaMetadataExtract = MediaMetadata.extract(context, uriFromFile);
        attVideo.setVideoWidth(mediaMetadataExtract.videoWidth);
        attVideo.setVideoHeight(mediaMetadataExtract.videoHeight);
        Bitmap videoFrameAtTime = MediaMetadata.getVideoFrameAtTime(context, uriFromFile);
        if (videoFrameAtTime != null) {
            String strM4697f = C3030c.m4697f(path);
            if (C26119y.m106933l0(videoFrameAtTime, strM4697f, Bitmap.CompressFormat.JPEG, 100)) {
                attVideo.setCoverUrl(strM4697f);
            }
            videoFrameAtTime.recycle();
        }
    }
}
