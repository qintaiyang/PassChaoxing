package com.chaoxing.mobile.util;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.NetworkUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.clouddisk.C10298b0;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.downloadspecial.DialogC12073b;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.note.bean.FileRelation;
import com.chaoxing.mobile.note.dao.C17346r;
import com.chaoxing.mobile.note.p238ui.VideoSelectActivity;
import com.chaoxing.mobile.util.C22798v;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import ie.C33960f;
import io.agora.rtc2.internal.CommonUtility;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p047bk.C2987b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22784o {

    /* renamed from: e */
    public static final String f84163e = "UPLOADTASKSTATE";

    /* renamed from: h */
    public static final float f84166h = 0.2f;

    /* renamed from: i */
    public static final int f84167i = 65331;

    /* renamed from: j */
    public static final int f84168j = 65332;

    /* renamed from: a */
    public k f84169a;

    /* renamed from: b */
    public static Executor f84160b = C10881c.m41487g();

    /* renamed from: c */
    public static String f84161c = "";

    /* renamed from: d */
    public static C10298b0 f84162d = null;

    /* renamed from: f */
    public static int f84164f = 0;

    /* renamed from: g */
    public static int f84165g = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.o$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f84170a;

        /* renamed from: b */
        public final /* synthetic */ File f84171b;

        /* renamed from: c */
        public final /* synthetic */ MirrorConfig f84172c;

        /* renamed from: d */
        public final /* synthetic */ long f84173d;

        /* renamed from: e */
        public final /* synthetic */ long f84174e;

        /* renamed from: f */
        public final /* synthetic */ String f84175f;

        /* renamed from: g */
        public final /* synthetic */ String f84176g;

        /* renamed from: h */
        public final /* synthetic */ j f84177h;

        /* renamed from: i */
        public final /* synthetic */ View f84178i;

        public b(final Context val$mContext, final File val$file, final MirrorConfig val$mirror, final long val$duration, final long val$size, final String val$title, final String val$suffix, final j val$listener, final View val$view) {
            this.f84170a = val$mContext;
            this.f84171b = val$file;
            this.f84172c = val$mirror;
            this.f84173d = val$duration;
            this.f84174e = val$size;
            this.f84175f = val$title;
            this.f84176g = val$suffix;
            this.f84177h = val$listener;
            this.f84178i = val$view;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C22784o.m91399E(this.f84170a, this.f84171b, this.f84172c, this.f84173d, this.f84174e, this.f84175f, this.f84176g, this.f84177h, this.f84178i);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.o$d */
    public class d implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ long f84179a;

        /* renamed from: b */
        public final /* synthetic */ long f84180b;

        /* renamed from: c */
        public final /* synthetic */ long f84181c;

        /* renamed from: d */
        public final /* synthetic */ String f84182d;

        /* renamed from: e */
        public final /* synthetic */ String f84183e;

        /* renamed from: f */
        public final /* synthetic */ j f84184f;

        public d(final long val$startRecordTime, final long val$size, final long val$duration, final String val$title, final String val$suffix, final j val$listener) {
            this.f84179a = val$startRecordTime;
            this.f84180b = val$size;
            this.f84181c = val$duration;
            this.f84182d = val$title;
            this.f84183e = val$suffix;
            this.f84184f = val$listener;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            String resid;
            String objectId;
            if (result.getStatus() == 1) {
                try {
                    if (result.getData() != null) {
                        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                        if (cloudDiskFile1 == null || TextUtils.isEmpty(cloudDiskFile1.getObjectId())) {
                            resid = "";
                            objectId = resid;
                        } else {
                            objectId = cloudDiskFile1.getObjectId();
                            resid = cloudDiskFile1.getResid();
                        }
                        if (!C26117w.m106865q(objectId)) {
                            AttVideo attVideo = new AttVideo();
                            attVideo.setResid(resid);
                            attVideo.setCreateTime(this.f84179a);
                            attVideo.setFileLength(this.f84180b);
                            attVideo.setVideoLength(this.f84181c);
                            attVideo.setUrl("");
                            attVideo.setObjectId("");
                            attVideo.setObjectId2(objectId);
                            attVideo.setFileTitle(this.f84182d);
                            attVideo.setType(this.f84183e);
                            Attachment attachment = new Attachment();
                            attachment.setAttachmentType(29);
                            attachment.setAtt_video(attVideo);
                            j jVar = this.f84184f;
                            if (jVar != null) {
                                jVar.mo46807x(attachment);
                                return;
                            }
                            return;
                        }
                        j jVar2 = this.f84184f;
                        if (jVar2 != null) {
                            jVar2.mo46806a("上传失败!");
                            return;
                        }
                        return;
                    }
                    j jVar3 = this.f84184f;
                    if (jVar3 != null) {
                        jVar3.mo46806a("上传失败!");
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    j jVar4 = this.f84184f;
                    if (jVar4 != null) {
                        jVar4.mo46806a("解析数据异常!");
                        return;
                    }
                    return;
                }
            }
            j jVar5 = this.f84184f;
            if (jVar5 != null) {
                jVar5.mo46806a("解析数据异常!");
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.o$e */
    public class e implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ Context f84185a;

        /* renamed from: b */
        public final /* synthetic */ long f84186b;

        /* renamed from: c */
        public final /* synthetic */ long f84187c;

        /* renamed from: d */
        public final /* synthetic */ long f84188d;

        /* renamed from: e */
        public final /* synthetic */ MirrorConfig f84189e;

        /* renamed from: f */
        public final /* synthetic */ String f84190f;

        /* renamed from: g */
        public final /* synthetic */ String f84191g;

        /* renamed from: h */
        public final /* synthetic */ j f84192h;

        public e(final Context val$context, final long val$startRecordTime, final long val$size, final long val$duration, final MirrorConfig val$mirror, final String val$title, final String val$suffix, final j val$listener) {
            this.f84185a = val$context;
            this.f84186b = val$startRecordTime;
            this.f84187c = val$size;
            this.f84188d = val$duration;
            this.f84189e = val$mirror;
            this.f84190f = val$title;
            this.f84191g = val$suffix;
            this.f84192h = val$listener;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            String resid;
            String objectId;
            int i11;
            j jVar;
            C22784o.f84162d.m39297b();
            C22775j0.m91370i(this.f84185a, C22784o.f84163e, Boolean.FALSE);
            if (result.getStatus() == 1) {
                try {
                    if (result.getData() != null) {
                        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                        if (cloudDiskFile1 == null || TextUtils.isEmpty(cloudDiskFile1.getObjectId())) {
                            resid = "";
                            objectId = resid;
                        } else {
                            objectId = cloudDiskFile1.getObjectId();
                            resid = cloudDiskFile1.getResid();
                        }
                        if (!C26117w.m106865q(objectId)) {
                            AttVideo attVideo = new AttVideo();
                            attVideo.setResid(resid);
                            attVideo.setCreateTime(this.f84186b);
                            attVideo.setFileLength(this.f84187c);
                            attVideo.setVideoLength(this.f84188d);
                            attVideo.setUrl("");
                            attVideo.setObjectId("");
                            if (this.f84189e == null) {
                                i11 = 0;
                            } else {
                                i11 = 1;
                            }
                            attVideo.setIsMirror(i11);
                            MirrorConfig mirrorConfig = this.f84189e;
                            if (mirrorConfig != null && mirrorConfig.getIsMirror() == 1) {
                                attVideo.setFid(this.f84189e.getFid());
                                attVideo.setMirrorConfig(C2987b.m4488i(this.f84189e.getFid()));
                            }
                            attVideo.setObjectId2(objectId);
                            attVideo.setFileTitle(this.f84190f);
                            attVideo.setType(this.f84191g);
                            attVideo.setCoverUrl(C22784o.f84161c);
                            Attachment attachment = new Attachment();
                            attachment.setAttachmentType(29);
                            attachment.setAtt_video(attVideo);
                            j jVar2 = this.f84192h;
                            if (jVar2 != null) {
                                jVar2.mo46807x(attachment);
                                return;
                            }
                            return;
                        }
                        j jVar3 = this.f84192h;
                        if (jVar3 != null) {
                            jVar3.mo46806a("上传失败!");
                            return;
                        }
                        return;
                    }
                    j jVar4 = this.f84192h;
                    if (jVar4 != null) {
                        jVar4.mo46806a("上传失败!");
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    j jVar5 = this.f84192h;
                    if (jVar5 != null) {
                        jVar5.mo46806a("解析数据异常!");
                        return;
                    }
                    return;
                }
            }
            if (C33960f.m137136l(this.f84185a) && (jVar = this.f84192h) != null) {
                jVar.mo46806a("解析数据异常!");
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
            int unused = C22784o.f84164f = upload;
            int unused2 = C22784o.f84165g = total;
            C22784o.f84162d.m39301f(upload, total);
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            C22784o.f84162d.m39302g();
            C22775j0.m91370i(this.f84185a, C22784o.f84163e, Boolean.TRUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.o$f */
    public class f implements C10298b0.d {

        /* renamed from: a */
        public final /* synthetic */ Context f84193a;

        public f(final Context val$context) {
            this.f84193a = val$context;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10298b0.d
        /* renamed from: a */
        public void mo39303a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (C10807b.m41066p().m41072m() != null) {
                C10807b.m41066p().m41072m().cancel();
            }
            C22775j0.m91370i(this.f84193a, C22784o.f84163e, Boolean.FALSE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.o$g */
    public class g implements C10298b0.d {

        /* renamed from: a */
        public final /* synthetic */ Context f84194a;

        public g(final Context val$context) {
            this.f84194a = val$context;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10298b0.d
        /* renamed from: a */
        public void mo39303a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (C10807b.m41066p().m41072m() != null) {
                C10807b.m41066p().m41072m().cancel();
            }
            int unused = C22784o.f84164f = 0;
            int unused2 = C22784o.f84165g = 0;
            C22775j0.m91370i(this.f84194a, C22784o.f84163e, Boolean.FALSE);
            if (C22784o.f84162d != null) {
                C22784o.f84162d.m39297b();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.o$h */
    public interface h {
        /* renamed from: a */
        void m91427a(long downloadSize, boolean downloadOver);

        /* renamed from: b */
        void m91428b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.o$i */
    public interface i {
        /* renamed from: a */
        void m91429a(String errorMsg);

        /* renamed from: b */
        void m91430b(List<FileRelation> listUrl);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.o$j */
    public interface j {
        /* renamed from: a */
        void mo46806a(String errorMsg);

        /* renamed from: x */
        void mo46807x(Attachment attachment);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.o$k */
    public interface k {
        /* renamed from: a */
        void m91431a();

        /* renamed from: b */
        void m91432b();

        /* renamed from: c */
        void m91433c();
    }

    @RequiresApi(api = 19)
    /* renamed from: A */
    public static void m91395A(final Context context, Uri uri, j listener, View view, boolean needCompress) throws IllegalArgumentException {
        m91423x(context, uri, null, listener, view, needCompress);
    }

    @RequiresApi(api = 19)
    /* renamed from: B */
    public static void m91396B(final Context context, MirrorConfig mirror, Uri uri, j listener, View view) throws IllegalArgumentException {
        m91423x(context, uri, mirror, listener, view, true);
    }

    /* renamed from: s */
    public static String m91419s(String filePath) throws Exception {
        FileInputStream fileInputStream;
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(filePath);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[51200];
                    while (true) {
                        int i11 = fileInputStream.read(bArr);
                        if (i11 == -1) {
                            String str = new String(byteArrayOutputStream.toByteArray());
                            try {
                                fileInputStream.close();
                                byteArrayOutputStream.close();
                                return str;
                            } catch (IOException e11) {
                                e11.printStackTrace();
                                return str;
                            }
                        }
                        byteArrayOutputStream.write(bArr, 0, i11);
                    }
                } catch (Exception unused) {
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                            return "";
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    return "";
                } catch (Throwable th3) {
                    th2 = th3;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                            throw th2;
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    throw th2;
                }
            } catch (Exception unused2) {
                byteArrayOutputStream = null;
            } catch (Throwable th4) {
                th2 = th4;
                byteArrayOutputStream = null;
            }
        } catch (Exception unused3) {
            byteArrayOutputStream = null;
        } catch (Throwable th5) {
            fileInputStream = null;
            th2 = th5;
            byteArrayOutputStream = null;
        }
    }

    @RequiresApi(api = 19)
    /* renamed from: z */
    public static void m91425z(final Context context, Uri uri, j listener, View view) throws IllegalArgumentException {
        m91423x(context, uri, null, listener, view, true);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.o$a */
    public class a implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.o$c */
    public class c implements C22798v.m {
        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: b */
        public void mo29109b(List<String> listUrl) {
            Iterator<String> it = listUrl.iterator();
            while (it.hasNext()) {
                String unused = C22784o.f84161c = it.next();
            }
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: a */
        public void mo29108a(String errorMsg) {
        }
    }

    /* renamed from: C */
    public static void m91397C(Context mContext, final File file, MirrorConfig mirror, final long duration, final long size, final String title, final String suffix, j listener, View view) {
        if (size > 209715200) {
            if (listener != null) {
                listener.mo46806a("视频文件超过200M");
            }
        } else {
            if (!C33960f.m137135k(mContext) || size <= C28841g.f108548g) {
                m91399E(mContext, file, mirror, duration, size, title, suffix, listener, view);
                return;
            }
            new DialogC12073b(mContext).m46576p("正在使用非WiFi环境，将消耗" + m91412l(size) + "流量，是否继续").m46585y(C8207R.string.continuation, new b(mContext, file, mirror, duration, size, title, suffix, listener, view)).m46580t(C8207R.string.cancel, new a()).show();
        }
    }

    /* renamed from: D */
    public static void m91398D(final Context context, final File file, MirrorConfig mirror, final long duration, final long size, final String title, final String suffix, final j listener) {
        if (size > 209715200) {
            if (listener != null) {
                listener.mo46806a("视频文件超过200M");
            }
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C10807b.m41066p().m41082x(mirror);
            C10807b.m41066p().m41068B(Uri.fromFile(file), null, new d(jCurrentTimeMillis, size, duration, title, suffix, listener));
        }
    }

    /* renamed from: E */
    public static void m91399E(final Context context, final File file, MirrorConfig mirror, final long duration, final long size, final String title, final String suffix, final j listener, View view) {
        f84162d = new C10298b0(context, view);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C10807b.m41066p().m41082x(mirror);
        CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
        cloudUploadConfig.putRequestParams("srcAsHd", "1");
        C10807b.m41066p().m41068B(Uri.fromFile(file), cloudUploadConfig, new e(context, jCurrentTimeMillis, size, duration, mirror, title, suffix, listener));
        f84162d.m39299d(new f(context));
    }

    /* renamed from: F */
    public static void m91400F(final Context context, View view) {
        if (f84162d == null) {
            f84162d = new C10298b0(context, view);
        }
        f84162d.m39302g();
        f84162d.m39300e(f84164f, f84165g);
        f84162d.m39299d(new g(context));
    }

    /* renamed from: g */
    public static boolean m91407g() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str == null || !str.trim().contains(AndroidReferenceMatchers.SAMSUNG)) {
            return false;
        }
        return str2 == null || !str2.trim().toLowerCase().contains(C17346r.f61993d);
    }

    /* renamed from: h */
    public static void m91408h(File fromFile, File toFile) {
        try {
            FileInputStream fileInputStream = new FileInputStream(fromFile);
            FileChannel channel = fileInputStream.getChannel();
            File file = new File(toFile.getAbsoluteFile() + ".temp");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            FileChannel channel2 = fileOutputStream.getChannel();
            channel2.transferFrom(channel, 0L, channel.size());
            channel.close();
            fileInputStream.close();
            channel2.close();
            fileOutputStream.close();
            file.renameTo(toFile);
        } catch (Exception unused) {
        }
    }

    /* renamed from: l */
    public static String m91412l(long bytes) {
        long j11 = bytes / 1024;
        if (j11 <= 0) {
            return "" + bytes + NBSSpanMetricUnit.Byte;
        }
        long j12 = bytes / 1073741824;
        if (j12 > 0) {
            return "" + j12 + C3734b.f7400h + (((bytes % 1073741824) * 10) / 1073741824) + "GB";
        }
        long j13 = bytes / 1048576;
        if (j13 > 0) {
            return "" + j13 + C3734b.f7400h + (((bytes % 1048576) * 10) / 1048576) + NBSSpanMetricUnit.Megabytes;
        }
        return "" + j11 + C3734b.f7400h + (((bytes % 1024) * 10) / 1024) + NBSSpanMetricUnit.Kilobytes;
    }

    /* renamed from: n */
    public static Bitmap m91414n(String path) throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(path);
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
                try {
                    mediaMetadataRetriever.release();
                    return frameAtTime;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    return frameAtTime;
                }
            } catch (IOException e12) {
                e12.printStackTrace();
                return null;
            }
        } catch (Exception unused) {
            mediaMetadataRetriever.release();
            return null;
        } catch (Throwable th2) {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
            throw th2;
        }
    }

    /* renamed from: o */
    public static void m91415o(Activity context) {
        Intent intent = new Intent(context, (Class<?>) VideoSelectActivity.class);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivityForResult(intent, 65332);
    }

    /* renamed from: p */
    public static void m91416p(Fragment context) {
        Intent intent = new Intent(context.getContext(), (Class<?>) VideoSelectActivity.class);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivityForResult(intent, 65332);
    }

    /* renamed from: u */
    public static boolean m91421u(String filePath, String content) throws Exception {
        return m91420t(filePath, new ByteArrayInputStream(content.getBytes()), null);
    }

    /* renamed from: w */
    public static void m91422w(Context context, MirrorConfig mirror, Bitmap bitmap) {
        C22798v.m91505v(context, mirror, bitmap, new c());
    }

    @RequiresApi(api = 19)
    /* renamed from: x */
    public static void m91423x(final Context context, Uri uri, MirrorConfig mirror, j listener, View view, boolean needCompress) throws IllegalArgumentException {
        if (!NetworkUtils.isNetworkAvailable(context)) {
            C6518a.m23606k(context, "亲,请检查你的网络连接...").m23623s();
            return;
        }
        if (!uri.toString().startsWith(CommonUtility.PREFIX_URI)) {
            File file = new File(uri.getPath());
            if (file.isFile()) {
                try {
                    m91422w(context, mirror, m91414n(file.getPath()));
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(uri.getPath());
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                    String strSubstring = uri.getPath().substring(uri.getPath().lastIndexOf("/") + 1, uri.getPath().length());
                    m91397C(context, file, mirror, (long) Math.ceil(Double.parseDouble(strExtractMetadata) / 1000.0d), file.length(), file.getName(), strSubstring.substring(strSubstring.lastIndexOf(C3734b.f7400h) + 1, strSubstring.length()), listener, view);
                    return;
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            if (listener != null) {
                listener.mo46806a("解析视频文件失败!");
                return;
            }
            return;
        }
        Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                try {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("title"));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                    int i11 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("duration"));
                    long j11 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_size"));
                    if (!TextUtils.isEmpty(string2)) {
                        m91422w(context, mirror, m91414n(string2));
                        File file2 = new File(string2);
                        String strSubstring2 = string2.substring(string2.lastIndexOf("/") + 1, string2.length());
                        m91397C(context, file2, mirror, i11, j11, string, strSubstring2.substring(strSubstring2.lastIndexOf(C3734b.f7400h) + 1, strSubstring2.length()), listener, view);
                    } else if (listener != null) {
                        listener.mo46806a("解析视频文件失败!");
                    }
                } catch (Exception unused) {
                    cursorQuery.close();
                    m91411k(uri, context, listener, view);
                    return;
                }
            }
            cursorQuery.close();
        }
    }

    /* renamed from: v */
    public void m91426v(k mCompressListener) {
        this.f84169a = mCompressListener;
    }

    /* renamed from: i */
    public static void m91409i(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
            } else if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    if (file2 != null) {
                        m91409i(file2);
                    }
                }
            }
            file.delete();
        }
    }

    /* renamed from: j */
    public static String m91410j(String path) throws Exception {
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        File file = new File(path);
        if (!file.isFile()) {
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[(int) file.length()];
        fileInputStream.read(bArr);
        fileInputStream.close();
        return Base64.encodeToString(bArr, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @RequiresApi(api = 19)
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m91411k(Uri uri, Context context, j listener, View view) throws IllegalArgumentException {
        j jVar;
        String strExtractMetadata;
        String strSubstring;
        String strM91347b = C22770h.m91347b(context, uri);
        File file = new File(strM91347b);
        if (file.isFile()) {
            try {
                m91422w(context, null, m91414n(file.getPath()));
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(strM91347b);
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                strSubstring = uri.getPath().substring(uri.getPath().lastIndexOf("/") + 1, uri.getPath().length());
                jVar = listener;
            } catch (Exception e11) {
                e = e11;
                jVar = listener;
            }
            try {
                m91397C(context, file, null, (long) Math.ceil(Double.parseDouble(strExtractMetadata) / 1000.0d), file.length(), file.getName(), strSubstring.substring(strSubstring.lastIndexOf(C3734b.f7400h) + 1, strSubstring.length()), jVar, view);
                return;
            } catch (Exception e12) {
                e = e12;
                e.printStackTrace();
                if (jVar == null) {
                }
            }
        } else {
            jVar = listener;
        }
        if (jVar == null) {
            jVar.mo46806a("解析视频文件失败!");
        }
    }

    /* renamed from: m */
    public static long m91413m(File file) {
        long length;
        if (file.isFile()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        long j11 = 0;
        if (fileArrListFiles != null) {
            for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
                if (fileArrListFiles[i11].isDirectory()) {
                    length = m91413m(fileArrListFiles[i11]);
                } else {
                    length = fileArrListFiles[i11].length();
                }
                j11 += length;
            }
        }
        return j11;
    }

    /* renamed from: q */
    public static void m91417q(final Activity context) {
        m91415o(context);
    }

    /* renamed from: r */
    public static void m91418r(final Fragment context) {
        m91416p(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m91420t(String filePath, InputStream is2, h downloadListener) throws Exception {
        FileOutputStream fileOutputStream;
        Throwable th2;
        Exception e11;
        if (TextUtils.isEmpty(filePath)) {
            return false;
        }
        File file = new File(filePath);
        File file2 = new File(filePath + ".temp");
        if (file2.isFile()) {
            file2.delete();
        }
        File parentFile = file.getParentFile();
        if (!parentFile.isDirectory()) {
            parentFile.mkdirs();
        }
        try {
            fileOutputStream = new FileOutputStream(file2);
            try {
                try {
                    byte[] bArr = new byte[51200];
                    long j11 = 0;
                    while (true) {
                        int i11 = is2.read(bArr);
                        if (i11 == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i11);
                        j11 += i11;
                        if (downloadListener != null) {
                            downloadListener.m91427a(j11, false);
                        }
                    }
                    fileOutputStream.flush();
                    if (file.isFile()) {
                        file.delete();
                    }
                    file2.renameTo(file);
                    try {
                        fileOutputStream.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                    try {
                        is2.close();
                        return true;
                    } catch (IOException e13) {
                        e13.printStackTrace();
                        return true;
                    }
                } catch (Exception e14) {
                    e11 = e14;
                    e11.printStackTrace();
                    throw new Exception("download Error");
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e15) {
                        e15.printStackTrace();
                    }
                }
                if (is2 == null) {
                    try {
                        is2.close();
                        throw th2;
                    } catch (IOException e16) {
                        e16.printStackTrace();
                        throw th2;
                    }
                }
                throw th2;
            }
        } catch (Exception e17) {
            fileOutputStream = null;
            e11 = e17;
        } catch (Throwable th4) {
            fileOutputStream = null;
            th2 = th4;
            if (fileOutputStream != null) {
            }
            if (is2 == null) {
            }
        }
    }

    /* renamed from: y */
    public static void m91424y(final Context context, Uri uri, j listener) throws IllegalArgumentException {
        if (uri.toString().startsWith(CommonUtility.PREFIX_URI)) {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst()) {
                    try {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("title"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        int i11 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("duration"));
                        long j11 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_size"));
                        if (!TextUtils.isEmpty(string2)) {
                            File file = new File(string2);
                            String strSubstring = string2.substring(string2.lastIndexOf("/") + 1, string2.length());
                            m91398D(context, file, null, i11, j11, string, strSubstring.substring(strSubstring.lastIndexOf(C3734b.f7400h) + 1, strSubstring.length()), listener);
                        } else if (listener != null) {
                            listener.mo46806a("解析视频文件失败!");
                        }
                    } catch (Exception unused) {
                        cursorQuery.close();
                        if (listener != null) {
                            listener.mo46806a("解析视频文件失败!");
                            return;
                        }
                        return;
                    }
                }
                cursorQuery.close();
                return;
            }
            return;
        }
        File file2 = new File(uri.getPath());
        if (file2.isFile()) {
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(uri.getPath());
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                String strSubstring2 = uri.getPath().substring(uri.getPath().lastIndexOf("/") + 1, uri.getPath().length());
                m91398D(context, file2, null, (long) Math.ceil(Double.parseDouble(strExtractMetadata) / 1000.0d), file2.length(), file2.getName(), strSubstring2.substring(strSubstring2.lastIndexOf(C3734b.f7400h) + 1, strSubstring2.length()), listener);
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (listener != null) {
            listener.mo46806a("解析视频文件失败!");
        }
    }
}
