package com.chaoxing.mobile.chat.manager;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import bw.C3030c;
import ca.C3168a;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.MediaMetadata;
import com.chaoxing.android.media.composer.C6431e;
import com.chaoxing.android.media.composer.C6438l;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.chat.C8619e;
import com.chaoxing.mobile.chat.manager.C8775r3;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10808c;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.downloadspecial.DialogC12073b;
import com.chaoxing.mobile.note.bean.FileRelation;
import com.chaoxing.mobile.note.dao.C17333e;
import com.chaoxing.mobile.util.C22798v;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.hyphenate.chat.EMMessage;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.EventBus;
import p005a4.InterfaceC0070f;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1144z3.AbstractC41861n;
import p510da.C32512d;
import p514df.C32559k0;
import p878q9.C39260c;
import p878q9.C39261d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.r3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8775r3 {

    /* renamed from: e */
    public static String f29244e = "VideoUploadManager";

    /* renamed from: f */
    public static C8775r3 f29245f = null;

    /* renamed from: g */
    public static final Executor f29246g = Executors.newSingleThreadExecutor();

    /* renamed from: h */
    public static final int f29247h = 104857600;

    /* renamed from: a */
    public Context f29248a;

    /* renamed from: b */
    public Map<String, n> f29249b = new HashMap();

    /* renamed from: c */
    public Map<String, n> f29250c = new HashMap();

    /* renamed from: d */
    public List<m> f29251d = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$a */
    public class a extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ File f29252d;

        public a(final File val$filePath) {
            this.f29252d = val$filePath;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) throws IOException {
            if (!this.f29252d.isFile()) {
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.f29252d));
                    resource.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
            EventBus.getDefault().post(new C32559k0());
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            super.mo5114o(errorDrawable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$b */
    public class b implements C6438l.c {

        /* renamed from: a */
        public final /* synthetic */ n f29254a;

        /* renamed from: b */
        public final /* synthetic */ n f29255b;

        /* renamed from: c */
        public final /* synthetic */ Uri f29256c;

        public b(final n val$videoInfo, final n val$originalVideoInfo, final Uri val$srcVideoUri) {
            this.f29254a = val$videoInfo;
            this.f29255b = val$originalVideoInfo;
            this.f29256c = val$srcVideoUri;
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: b */
        public void mo23414b(@NonNull File outputFile) {
            try {
                C8775r3 c8775r3 = C8775r3.this;
                n nVarM33981y = c8775r3.m33981y(c8775r3.f29248a, Uri.fromFile(outputFile));
                C8775r3.this.m33965K(this.f29254a, nVarM33981y);
                this.f29254a.m34006p(nVarM33981y.m33994d());
                Uri uriFromFile = Uri.fromFile(outputFile);
                this.f29254a.m34004n(uriFromFile.toString());
                C8775r3.this.f29249b.put(this.f29254a.m33996f(), this.f29254a);
                C8775r3.this.m33970P(this.f29254a, uriFromFile);
            } catch (Exception e11) {
                e11.printStackTrace();
                C8775r3.this.m33955A(this.f29254a, "压缩失败!");
            }
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: c */
        public void mo23415c(@Nullable Exception e11) {
            try {
                n nVar = this.f29255b;
                if (nVar != null) {
                    this.f29254a.m34006p(nVar.m33994d());
                }
                C8775r3.this.m33970P(this.f29254a, this.f29256c);
            } catch (Exception unused) {
                C8775r3.this.m33955A(this.f29254a, "压缩失败!");
            }
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: a */
        public void mo23413a(long l11) {
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        public void onProgress(double v11) {
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        public void onCanceled() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$c */
    public class c implements C10808c.k {

        /* renamed from: a */
        public final /* synthetic */ n f29258a;

        public c(final n val$videoInfo) {
            this.f29258a = val$videoInfo;
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.C10808c.k
        /* renamed from: a */
        public void mo33984a(long bytesWritten, long contentLength, boolean done) {
            this.f29258a.m34005o(bytesWritten);
            C8775r3.this.m33956B(this.f29258a);
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.C10808c.k
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$d */
    public class d implements InterfaceC40499d<Long> {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f29260a;

        /* renamed from: b */
        public final /* synthetic */ Uri f29261b;

        /* renamed from: c */
        public final /* synthetic */ String f29262c;

        public d(final FragmentActivity val$activity, final Uri val$uri, final String val$msgId) {
            this.f29260a = val$activity;
            this.f29261b = val$uri;
            this.f29262c = val$msgId;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Long fileSize) {
            C8775r3.this.m33976r(this.f29260a, fileSize.longValue(), this.f29261b, this.f29262c);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$e */
    public class e implements InterfaceC40498c<Long> {

        /* renamed from: a */
        public final /* synthetic */ Uri f29264a;

        /* renamed from: b */
        public final /* synthetic */ Context f29265b;

        public e(final Uri val$uri, final Context val$appContext) {
            this.f29264a = val$uri;
            this.f29265b = val$appContext;
        }

        /* renamed from: a */
        public Long m33986a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f29264a);
            Long lValueOf = Long.valueOf(C8775r3.this.m33961G(this.f29265b, arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Long doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lM33986a = m33986a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lM33986a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$f */
    public class f implements DialogInterface.OnClickListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$g */
    public class g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f29268a;

        /* renamed from: b */
        public final /* synthetic */ Uri f29269b;

        /* renamed from: c */
        public final /* synthetic */ String f29270c;

        public g(final FragmentActivity val$activity, final Uri val$uri, final String val$msgId) {
            this.f29268a = val$activity;
            this.f29269b = val$uri;
            this.f29270c = val$msgId;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C8775r3.this.m33968N(this.f29268a, this.f29269b, this.f29270c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$h */
    public class h implements InterfaceC40499d<Long> {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f29272a;

        /* renamed from: b */
        public final /* synthetic */ List f29273b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.r3$h$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.r3$h$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                h hVar = h.this;
                C8775r3.this.m33982z(hVar.f29272a, hVar.f29273b);
            }
        }

        public h(final FragmentActivity val$activity, final List val$uriList) {
            this.f29272a = val$activity;
            this.f29273b = val$uriList;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Long totalFileSize) {
            if (C33960f.m137142r(C8775r3.this.f29248a) || !C33960f.m137136l(C8775r3.this.f29248a) || totalFileSize.longValue() <= C28841g.f108548g) {
                C8775r3.this.m33982z(this.f29272a, this.f29273b);
            } else {
                new DialogC8106g(this.f29272a).m31017B(String.format(C8775r3.this.f29248a.getString(C8207R.string.cloud_upload_consumption_flow), C10849w.m41364a(totalFileSize.longValue()))).m31026K(C8207R.string.continuation, new b()).m31021F(C8207R.string.cancel, new a()).show();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$i */
    public class i implements InterfaceC40498c<Long> {

        /* renamed from: a */
        public final /* synthetic */ Context f29277a;

        /* renamed from: b */
        public final /* synthetic */ List f29278b;

        public i(final Context val$appContext, final List val$uriList) {
            this.f29277a = val$appContext;
            this.f29278b = val$uriList;
        }

        /* renamed from: a */
        public Long m33988a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lValueOf = Long.valueOf(C8775r3.this.m33961G(this.f29277a, this.f29278b));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Long doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lM33988a = m33988a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lM33988a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$j */
    public class j implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f29280a;

        /* renamed from: b */
        public final /* synthetic */ Map f29281b;

        public j(final MutableLiveData val$liveData, final Map val$data) {
            this.f29280a = val$liveData;
            this.f29281b = val$data;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean complete) {
            this.f29280a.postValue(this.f29281b);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            this.f29280a.postValue(this.f29281b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$k */
    public class k implements InterfaceC40731c<n> {

        /* renamed from: a */
        public final /* synthetic */ Context f29283a;

        /* renamed from: b */
        public final /* synthetic */ Uri f29284b;

        public k(final Context val$context, final Uri val$uri) {
            this.f29283a = val$context;
            this.f29284b = val$uri;
        }

        /* renamed from: a */
        public n m33990a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            n nVarM33981y = C8775r3.this.m33981y(this.f29283a, this.f29284b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return nVarM33981y;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ n doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            n nVarM33990a = m33990a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return nVarM33990a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$l */
    public class l implements C22798v.m {

        /* renamed from: a */
        public final /* synthetic */ n f29286a;

        /* renamed from: b */
        public final /* synthetic */ Bitmap f29287b;

        public l(final n val$videoInfo, final Bitmap val$bitmap1) {
            this.f29286a = val$videoInfo;
            this.f29287b = val$bitmap1;
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: b */
        public void mo29109b(List<String> listUrl) {
            Iterator<String> it = listUrl.iterator();
            if (it.hasNext()) {
                String next = it.next();
                this.f29286a.m34012v(next);
                C8775r3.this.m33964J(new File(C3030c.m4697f(next)), next);
                this.f29287b.recycle();
            }
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: a */
        public void mo29108a(String errorMsg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$m */
    public interface m {
        /* renamed from: G8 */
        void mo32722G8(n videoInfo);

        /* renamed from: N5 */
        void mo32723N5(n videoInfo, String errorMsg);

        /* renamed from: W3 */
        void mo32724W3(n videoInfo, Attachment attachment);

        /* renamed from: a9 */
        void mo32725a9(n videoInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.r3$n */
    public static class n {

        /* renamed from: a */
        public String f29289a;

        /* renamed from: b */
        public String f29290b;

        /* renamed from: c */
        public String f29291c;

        /* renamed from: d */
        public Bitmap f29292d;

        /* renamed from: e */
        public long f29293e;

        /* renamed from: f */
        public long f29294f;

        /* renamed from: g */
        public String f29295g;

        /* renamed from: h */
        public long f29296h = -1;

        /* renamed from: i */
        public int f29297i;

        /* renamed from: j */
        public int f29298j;

        /* renamed from: k */
        public String f29299k;

        /* renamed from: l */
        public String f29300l;

        /* renamed from: a */
        public Bitmap m33991a() {
            return this.f29292d;
        }

        /* renamed from: b */
        public String m33992b() {
            return this.f29290b;
        }

        /* renamed from: c */
        public long m33993c() {
            return this.f29296h;
        }

        /* renamed from: d */
        public long m33994d() {
            return this.f29294f;
        }

        /* renamed from: e */
        public int m33995e() {
            return this.f29298j;
        }

        /* renamed from: f */
        public String m33996f() {
            return this.f29289a;
        }

        /* renamed from: g */
        public String m33997g() {
            return this.f29295g;
        }

        /* renamed from: h */
        public String m33998h() {
            return this.f29299k;
        }

        /* renamed from: i */
        public String m33999i() {
            return this.f29300l;
        }

        /* renamed from: j */
        public String m34000j() {
            return this.f29291c;
        }

        /* renamed from: k */
        public long m34001k() {
            return this.f29293e;
        }

        /* renamed from: l */
        public int m34002l() {
            return this.f29297i;
        }

        /* renamed from: m */
        public void m34003m(Bitmap bitmapCover) {
            this.f29292d = bitmapCover;
        }

        /* renamed from: n */
        public void m34004n(String compressUri) {
            this.f29290b = compressUri;
        }

        /* renamed from: o */
        public void m34005o(long curPos) {
            this.f29296h = curPos;
        }

        /* renamed from: p */
        public void m34006p(long fileSize) {
            this.f29294f = fileSize;
        }

        /* renamed from: q */
        public void m34007q(int height) {
            this.f29298j = height;
        }

        /* renamed from: r */
        public void m34008r(String localUri) {
            this.f29289a = localUri;
        }

        /* renamed from: s */
        public void m34009s(String msgId) {
            this.f29295g = msgId;
        }

        /* renamed from: t */
        public void m34010t(String name) {
            this.f29299k = name;
        }

        /* renamed from: u */
        public void m34011u(String suffix) {
            this.f29300l = suffix;
        }

        /* renamed from: v */
        public void m34012v(String thumbnails_url) {
            this.f29291c = thumbnails_url;
        }

        /* renamed from: w */
        public void m34013w(long totalLength) {
            this.f29293e = totalLength;
        }

        /* renamed from: x */
        public void m34014x(int width) {
            this.f29297i = width;
        }
    }

    /* renamed from: z */
    public final void m33982z(Activity activity, List<Uri> uriList) {
        if (C33960f.m137131g(uriList)) {
            return;
        }
        Iterator<Uri> it = uriList.iterator();
        while (it.hasNext()) {
            m33968N(activity, it.next(), null);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m33942b(C8775r3 c8775r3, long j11, n nVar, Uri uri, Object obj) throws InterruptedException {
        String resid;
        String objectId;
        if (!(obj instanceof Result)) {
            c8775r3.m33955A(nVar, "解析数据异常!");
            return;
        }
        c8775r3.getClass();
        Result result = (Result) obj;
        if (result.getStatus() != 1) {
            c8775r3.m33955A(nVar, "上传失败!");
            return;
        }
        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
        if (cloudDiskFile1 == null || TextUtils.isEmpty(cloudDiskFile1.getObjectId())) {
            resid = "";
            objectId = resid;
        } else {
            objectId = cloudDiskFile1.getObjectId();
            resid = cloudDiskFile1.getResid();
        }
        if (C26117w.m106865q(objectId)) {
            c8775r3.m33955A(nVar, "上传失败!");
            return;
        }
        AttVideo attVideo = new AttVideo();
        attVideo.setResid(resid);
        attVideo.setCreateTime(j11);
        attVideo.setFileLength(nVar.m33994d());
        attVideo.setVideoLength(nVar.m34001k());
        attVideo.setUrl("");
        attVideo.setObjectId("");
        attVideo.setObjectId2(objectId);
        attVideo.setFileTitle(nVar.m33998h());
        attVideo.setType(nVar.m33999i());
        attVideo.setVideoWidth(nVar.m34002l());
        attVideo.setVideoHeight(nVar.m33995e());
        attVideo.setCoverUrl(nVar.m34000j());
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(29);
        attachment.setAtt_video(attVideo);
        c8775r3.m33963I(attVideo, uri);
        c8775r3.m33958D(nVar, attachment);
    }

    /* renamed from: c */
    public static /* synthetic */ void m33943c(C8775r3 c8775r3, n nVar, Uri uri, n nVar2) {
        if (nVar2 == null) {
            c8775r3.m33955A(nVar, "解析视频文件失败!");
            return;
        }
        c8775r3.m33965K(nVar, nVar2);
        c8775r3.m33967M(nVar, nVar.m33991a());
        c8775r3.m33977s(nVar, uri, nVar2);
    }

    /* renamed from: d */
    public static /* synthetic */ n m33944d(CallData callData) {
        if (callData != null) {
            return (n) callData.getData();
        }
        return null;
    }

    @NonNull
    /* renamed from: t */
    public static String m33953t(@NonNull String fileExtension) {
        return String.format("%s.%s", new SimpleDateFormat("yyyyMMddHHmmssSSS"), fileExtension);
    }

    /* renamed from: v */
    public static C8775r3 m33954v(Context mContext) {
        if (f29245f == null) {
            f29245f = new C8775r3(mContext);
        }
        return f29245f;
    }

    /* renamed from: H */
    public void m33962H(m listener) {
        if (listener == null) {
            return;
        }
        this.f29251d.remove(listener);
    }

    /* renamed from: I */
    public final void m33963I(AttVideo attVideo, Uri videoUri) throws InterruptedException {
        FileRelation fileRelation = new FileRelation();
        fileRelation.setLocalUri(videoUri.toString());
        fileRelation.setUrl(attVideo.getUrl());
        fileRelation.setCrc(attVideo.getObjectId());
        fileRelation.setObjectid(attVideo.getObjectId2());
        C17333e c17333eM67158m = C17333e.m67158m(this.f29248a);
        if (!C26117w.m106867s(fileRelation.getObjectid()) && c17333eM67158m.m67163k(fileRelation.getObjectid()) != null) {
            c17333eM67158m.m67167p(fileRelation);
            return;
        }
        if (!C26117w.m106867s(fileRelation.getCrc()) && c17333eM67158m.m67162j(fileRelation.getCrc()) != null) {
            c17333eM67158m.m67166o(fileRelation);
        } else if (C26117w.m106867s(fileRelation.getUrl()) || c17333eM67158m.m67164l(fileRelation.getUrl()) == null) {
            c17333eM67158m.m67165n(fileRelation);
        } else {
            c17333eM67158m.m67168q(fileRelation);
        }
    }

    /* renamed from: J */
    public void m33964J(final File filePath, String url) {
        if (C26119y.m106919e0(this.f29248a)) {
            return;
        }
        ComponentCallbacks2C5403c.m17354E(this.f29248a.getApplicationContext()).mo17592t().load(url).m17544j1(new a(filePath));
    }

    /* renamed from: L */
    public final void m33966L(String path, n videoInfo) {
        Uri uriFromFile = Uri.fromFile(new File(path));
        MediaMetadata mediaMetadataExtract = MediaMetadata.extract(this.f29248a, uriFromFile);
        videoInfo.m34014x(mediaMetadataExtract.videoWidth);
        videoInfo.m34007q(mediaMetadataExtract.videoHeight);
        videoInfo.m34003m(MediaMetadata.getVideoFrameAtTime(this.f29248a, uriFromFile));
        videoInfo.m34013w((long) Math.ceil(mediaMetadataExtract.duration / 1000.0d));
    }

    /* renamed from: M */
    public final void m33967M(final n videoInfo, Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
        C22798v.m91504u(this.f29248a, bitmapCreateBitmap, new l(videoInfo, bitmapCreateBitmap));
    }

    /* renamed from: O */
    public void m33969O(Uri uri, n finalVideoInfo, n newInfo) {
        if (newInfo != null) {
            m33967M(finalVideoInfo, finalVideoInfo.m33991a());
            m33977s(finalVideoInfo, uri, newInfo);
        } else {
            m33955A(finalVideoInfo, "解析视频文件失败!");
            C6335d.m22919d().m23008u().mo22907e(f29244e, "解析视频文件失败");
        }
    }

    /* renamed from: m */
    public void m33971m(m listener) {
        if (listener == null) {
            return;
        }
        if (!this.f29251d.contains(listener)) {
            this.f29251d.add(listener);
        }
        m33975q();
    }

    /* renamed from: n */
    public final LiveData<n> m33972n(Context context, Uri uri) {
        return Transformations.map(C40729a.m165575a(new k(context, uri), f29246g).execute(), new InterfaceC39210l() { // from class: com.chaoxing.mobile.chat.manager.n3
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C8775r3.m33944d((CallData) obj);
            }
        });
    }

    /* renamed from: o */
    public LiveData<Map<String, ChatRecordManager.C8648x>> m33973o(final Map<Uri, EMMessage> mapUrl) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        final HashMap map = new HashMap();
        if (mapUrl == null || mapUrl.isEmpty()) {
            mutableLiveData.postValue(map);
            return mutableLiveData;
        }
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.o3
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C8775r3.m33941a(this.f29086a, mapUrl, map);
            }
        }).mo31205b(new j(mutableLiveData, map));
        return mutableLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public final void m33974p(m listener) {
        if (listener == 0) {
            return;
        }
        if (listener instanceof View) {
            if (C26119y.m106919e0(((View) listener).getContext())) {
                this.f29251d.remove(listener);
            }
        } else if ((listener instanceof Context) && C26119y.m106919e0((Context) listener)) {
            this.f29251d.remove(listener);
        }
    }

    /* renamed from: q */
    public void m33975q() {
        for (int size = this.f29251d.size() - 1; size >= 0; size--) {
            m33974p(this.f29251d.get(size));
        }
    }

    /* renamed from: r */
    public final void m33976r(FragmentActivity activity, long uploadFileSize, final Uri uri, final String msgId) {
        if (C33960f.m137142r(this.f29248a) || !C33960f.m137136l(this.f29248a) || uploadFileSize <= C28841g.f108548g) {
            m33968N(activity, uri, msgId);
        } else {
            new DialogC12073b(activity).m46576p(String.format(this.f29248a.getString(C8207R.string.cloud_upload_consumption_flow), C10849w.m41364a(uploadFileSize))).m46585y(C8207R.string.continuation, new g(activity, uri, msgId)).m46580t(C8207R.string.cancel, new f()).show();
        }
    }

    /* renamed from: u */
    public String m33978u(long bytes) {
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

    /* renamed from: w */
    public n m33979w(String localUrl) {
        n nVar = this.f29250c.get(localUrl);
        if (nVar == null) {
            nVar = new n();
            this.f29250c.put(localUrl, nVar);
            File file = new File(localUrl);
            if (!file.isFile()) {
                return null;
            }
            m33966L(localUrl, nVar);
            nVar.m34006p(file.length());
        }
        return nVar;
    }

    /* renamed from: x */
    public n m33980x(String localUrl) {
        return this.f29249b.get(localUrl);
    }

    public C8775r3(Context mContext) {
        this.f29248a = mContext.getApplicationContext();
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m33941a(C8775r3 c8775r3, Map map, Map map2) {
        c8775r3.getClass();
        ArrayList arrayList = new ArrayList(map.keySet());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            try {
                Uri uri = (Uri) arrayList.get(i11);
                String string = uri.toString();
                if (c8775r3.f29249b.get(string) == null) {
                    EMMessage eMMessage = (EMMessage) map.get(uri);
                    n nVar = new n();
                    nVar.m34008r(string);
                    nVar.m34009s(eMMessage.getMsgId());
                    c8775r3.f29249b.put(string, nVar);
                    c8775r3.f29250c.remove(string);
                    n nVarM33981y = c8775r3.m33981y(c8775r3.f29248a, uri);
                    if (nVarM33981y != null) {
                        c8775r3.m33965K(nVar, nVarM33981y);
                    }
                    map2.put(string, ChatRecordManager.m32570J0(eMMessage, uri, nVar, nVarM33981y));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return Boolean.TRUE;
    }

    /* renamed from: A */
    public final void m33955A(n videoInfo, String errorMsg) {
        m33975q();
        videoInfo.m34005o(-1L);
        this.f29249b.remove(videoInfo.m33996f());
        for (int size = this.f29251d.size() - 1; size >= 0; size--) {
            this.f29251d.get(size).mo32723N5(videoInfo, errorMsg);
        }
    }

    /* renamed from: B */
    public final void m33956B(n videoInfo) {
        m33975q();
        for (int size = this.f29251d.size() - 1; size >= 0; size--) {
            this.f29251d.get(size).mo32725a9(videoInfo);
        }
    }

    /* renamed from: C */
    public final void m33957C(n videoInfo) {
        m33975q();
        videoInfo.m34005o(0L);
        for (int size = this.f29251d.size() - 1; size >= 0; size--) {
            this.f29251d.get(size).mo32722G8(videoInfo);
        }
    }

    /* renamed from: D */
    public final void m33958D(n videoInfo, Attachment attachment) {
        m33975q();
        videoInfo.m34005o(-1L);
        this.f29249b.remove(videoInfo.m33996f());
        for (int size = this.f29251d.size() - 1; size >= 0; size--) {
            this.f29251d.get(size).mo32724W3(videoInfo, attachment);
        }
    }

    /* renamed from: E */
    public void m33959E(FragmentActivity activity, final Uri uri, final String msgId) {
        C40496a.m164887c().mo31222a(new e(uri, activity.getApplicationContext())).mo31204a(activity, new d(activity, uri, msgId));
    }

    /* renamed from: F */
    public void m33960F(FragmentActivity activity, List<Uri> uriList) {
        C40496a.m164887c().mo31222a(new i(activity.getApplicationContext(), uriList)).mo31204a(activity, new h(activity, uriList));
    }

    /* renamed from: G */
    public long m33961G(Context context, List<Uri> uriList) {
        long statSize;
        long j11 = 0;
        for (Uri uri : uriList) {
            try {
                statSize = C3168a.m5384c(context, uri, 540);
            } catch (Exception e11) {
                e11.printStackTrace();
                statSize = 0;
            }
            if (statSize == 0) {
                try {
                    statSize = context.getContentResolver().openFileDescriptor(uri, "r").getStatSize();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            j11 += statSize;
        }
        return j11;
    }

    /* renamed from: K */
    public final void m33965K(n oldVideoInfo, n newVideoInfo) {
        oldVideoInfo.m34014x(newVideoInfo.m34002l());
        oldVideoInfo.m34007q(newVideoInfo.m33995e());
        oldVideoInfo.m34003m(newVideoInfo.m33991a());
        oldVideoInfo.m34013w(newVideoInfo.m34001k());
        oldVideoInfo.m34010t(newVideoInfo.m33998h());
        oldVideoInfo.m34011u(newVideoInfo.m33999i());
    }

    /* renamed from: N */
    public void m33968N(Context context, final Uri uri, String msgId) {
        String string = uri.toString();
        if (this.f29249b.get(string) != null) {
            return;
        }
        final n nVar = new n();
        nVar.m34008r(string);
        nVar.m34009s(msgId);
        this.f29249b.put(string, nVar);
        this.f29250c.remove(string);
        m33972n(context, uri).observeForever(new Observer() { // from class: com.chaoxing.mobile.chat.manager.p3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C8775r3.m33943c(this.f29097a, nVar, uri, (C8775r3.n) obj);
            }
        });
    }

    /* renamed from: P */
    public final void m33970P(final n videoInfo, final Uri videoUri) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f29248a instanceof LifecycleOwner) {
            CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
            cloudUploadConfig.putRequestParams("srcAsHd", "1");
            C10808c.m41099q().m41104E((LifecycleOwner) this.f29248a, new c(videoInfo), cloudUploadConfig, videoUri, new Observer() { // from class: com.chaoxing.mobile.chat.manager.q3
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) throws InterruptedException {
                    C8775r3.m33942b(this.f29230a, jCurrentTimeMillis, videoInfo, videoUri, obj);
                }
            });
        }
    }

    /* renamed from: s */
    public final void m33977s(final n videoInfo, final Uri srcVideoUri, n originalVideoInfo) {
        if (TextUtils.isEmpty(videoInfo.m33997g())) {
            m33957C(videoInfo);
        }
        C6431e.m23383b(this.f29248a).m23370d(srcVideoUri).m23407f(new File(((C8619e) C32512d.m132358b(C8619e.class)).m132348b().m132352b("video_transcoding"), C39261d.m159734k("mp4"))).m23402a(540).m23405d(new b(videoInfo, originalVideoInfo, srcVideoUri)).m23410i();
    }

    /* renamed from: y */
    public n m33981y(Context context, Uri uri) {
        try {
            Application applicationM30979m = C8104e.m30969l().m30979m();
            n nVar = new n();
            UriFile uriFileMo22838a = UriFile.factory().mo22838a(context, uri);
            if (uriFileMo22838a != null) {
                nVar.m34010t(uriFileMo22838a.getName());
                nVar.m34011u(C39260c.m159710c(uriFileMo22838a.getName()));
                nVar.m34006p(uriFileMo22838a.length());
            }
            MediaMetadata mediaMetadataExtract = MediaMetadata.extract(context, uri);
            nVar.m34014x(mediaMetadataExtract.videoWidth);
            nVar.m34007q(mediaMetadataExtract.videoHeight);
            nVar.m34003m(MediaMetadata.getVideoFrameAtTime(applicationM30979m, uri));
            nVar.m34013w((long) Math.ceil(mediaMetadataExtract.duration / 1000.0d));
            return nVar;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }
}
