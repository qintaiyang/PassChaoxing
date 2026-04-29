package com.chaoxing.mobile.webapp.jsprotocal;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Parcelable;
import android.view.View;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import ax.C2815a;
import be.C2947a;
import bh.C2974a;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.volley.DefaultRetryPolicy;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.MediaMetadata;
import com.chaoxing.android.util.C6511a;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.camera.JCameraView;
import com.chaoxing.core.C6759c;
import com.chaoxing.fanya.aphone.p212ui.course.C7318b;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.clouddisk.C10349c0;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.ThirdCloudData;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.p219ui.UploadListActivity;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.clouddisk.upload.C10813h;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.downloadcenter.download.C12045c;
import com.chaoxing.mobile.exam.collect.FaceCollectManager;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.p238ui.VideoSelectActivity;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.jsprotocal.course.C22984e;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.record.manager.C23913a;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import hk.C33665n;
import ie.C33960f;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;
import p1063wv.C41243d;
import p1063wv.C41244e;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23017d {

    /* renamed from: c */
    public static final String f84930c = "CLIENT_CHOOSE_IMAGE_RESULT";

    /* renamed from: d */
    public static final String f84931d = "CLIENT_SELECT_RES";

    /* renamed from: e */
    public static final String f84932e = "CLIENT_SELECT_NOTE";

    /* renamed from: f */
    public static final String f84933f = "CLIENT_SELECT_CLOUDRES";

    /* renamed from: g */
    public static final String f84934g = "CLIENT_AUDIO_RECORD";

    /* renamed from: h */
    public static final String f84935h = "CLIENT_SELECT_GROUP";

    /* renamed from: i */
    public static final String f84936i = "CLIENT_SELECT_CHAT";

    /* renamed from: j */
    public static final int f84937j = 850;

    /* renamed from: k */
    public static final String f84938k = "name";

    /* renamed from: l */
    public static final String f84939l = "link";

    /* renamed from: b */
    public Handler f84941b = new Handler();

    /* renamed from: a */
    public MirrorConfig f84940a = new MirrorConfig();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$a */
    public class a implements Observer<List<UriFile>> {

        /* renamed from: a */
        public final /* synthetic */ Activity f84942a;

        /* renamed from: b */
        public final /* synthetic */ String f84943b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC22898a f84944c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$a$a, reason: collision with other inner class name */
        public class C42158a implements C10813h.c {
            public C42158a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.upload.C10813h.c
            public void onStart() {
                if (a.this.f84942a.isFinishing()) {
                    return;
                }
                a aVar = a.this;
                aVar.f84944c.f84533d.m106529L(aVar.f84942a.getString(C8207R.string.common_please_wait));
            }

            @Override // com.chaoxing.mobile.clouddisk.upload.C10813h.c
            /* renamed from: a */
            public void mo41180a(long bytesWritten, long contentLength, boolean done) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$a$b */
        public class b implements Observer<Result> {
            public b() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable Result result) {
                ArrayList arrayList;
                if (a.this.f84942a.isFinishing()) {
                    return;
                }
                if (result != null && result.getStatus() == 1 && (arrayList = (ArrayList) result.getData()) != null && !arrayList.isEmpty()) {
                    try {
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject = new JSONObject();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            JSONObject jSONObject2 = (JSONObject) it.next();
                            Iterator itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                jSONArray.put(jSONObject2);
                            }
                        }
                        if (jSONArray.length() > 0) {
                            jSONObject.put("files", jSONArray);
                            jSONObject.put("result", 1);
                            a.this.f84944c.m91917r(C23017d.f84930c, jSONObject.toString());
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                a.this.f84944c.f84533d.m106547q();
            }
        }

        public a(final Activity val$mActivity, final String val$upLoadUrl, final AbstractC22898a val$executor) {
            this.f84942a = val$mActivity;
            this.f84943b = val$upLoadUrl;
            this.f84944c = val$executor;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<UriFile> uriFiles) {
            if (uriFiles == null || uriFiles.isEmpty()) {
                return;
            }
            C10813h.m41171f().m41172c((LifecycleOwner) this.f84942a, this.f84943b, new C42158a(), uriFiles, new b());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$b */
    public class b extends AsyncTask<Void, String, List<String>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ AbstractC22898a val$executor;
        final /* synthetic */ List val$selectedImg;

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ List<String> doInBackground(Void[] params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<String> listDoInBackground2 = doInBackground2(params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listDoInBackground2;
        }

        public b(final AbstractC22898a val$executor, final List val$selectedImg, final Context val$appContext) {
            this.val$executor = val$executor;
            this.val$selectedImg = val$selectedImg;
            this.val$appContext = val$appContext;
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public List<String> doInBackground2(Void... params) {
            String name;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (AlbumItem albumItem : this.val$selectedImg) {
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                try {
                    String mediaPath = albumItem.getMediaPath();
                    if (albumItem.isUploadOriginal()) {
                        name = new File(mediaPath).getName();
                    } else {
                        File file = new File(C39258a.m159705g(this.val$appContext, "image", new String[0]).getDirectory(), new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date()) + C19747o.f72588d);
                        if (!file.getParentFile().exists()) {
                            file.getParentFile().mkdirs();
                        }
                        C23017d.this.m92390e(mediaPath, file.getAbsolutePath());
                        mediaPath = file.getAbsolutePath();
                        name = file.getName();
                        arrayList.add(mediaPath);
                    }
                    String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1);
                    jSONObject.put("name", name);
                    jSONObject.put("type", MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring));
                    jSONObject.put("data", C22784o.m91410j(mediaPath));
                    jSONArray.put(jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("files", jSONArray);
                    publishProgress(jSONObject2.toString());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(List<String> fils) {
            Iterator<String> it = fils.iterator();
            while (it.hasNext()) {
                File file = new File(it.next());
                if (file.exists()) {
                    file.delete();
                }
            }
            this.val$selectedImg.clear();
            this.val$executor.f84533d.m106547q();
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            this.val$executor.f84533d.m106529L(C6759c.m24571b(C8207R.string.common_please_wait));
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(String... values) {
            this.val$executor.m91917r(C23017d.f84930c, values[0]);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$c */
    public class c extends AsyncTask<Void, String, List<String>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ AbstractC22898a val$executor;
        final /* synthetic */ List val$selectedImg;

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ List<String> doInBackground(Void[] params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<String> listDoInBackground2 = doInBackground2(params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listDoInBackground2;
        }

        public c(final AbstractC22898a val$executor, final List val$selectedImg, final Context val$context) {
            this.val$executor = val$executor;
            this.val$selectedImg = val$selectedImg;
            this.val$context = val$context;
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public List<String> doInBackground2(Void... params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (Uri uri : this.val$selectedImg) {
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                try {
                    File file = new File(C41244e.m166805g(this.val$context, uri, 30.0d, 850));
                    String name = file.exists() ? file.getName() : "";
                    String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1);
                    jSONObject.put("name", name);
                    jSONObject.put("type", MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring));
                    jSONObject.put("data", C6511a.m23589b(this.val$context, uri));
                    jSONArray.put(jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("files", jSONArray);
                    publishProgress(jSONObject2.toString());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(List<String> fils) {
            Iterator<String> it = fils.iterator();
            while (it.hasNext()) {
                File file = new File(it.next());
                if (file.exists()) {
                    file.delete();
                }
            }
            this.val$selectedImg.clear();
            this.val$executor.f84533d.m106547q();
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            this.val$executor.f84533d.m106529L(C6759c.m24571b(C8207R.string.common_please_wait));
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(String... values) {
            this.val$executor.m91917r(C23017d.f84930c, values[0]);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$d */
    public class d extends C2815a<Map<String, String>> {
        public d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$e */
    public class e extends C2815a<Map<String, String>> {
        public e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$f */
    public class f implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ Activity f84950a;

        /* renamed from: b */
        public final /* synthetic */ C10349c0 f84951b;

        /* renamed from: c */
        public final /* synthetic */ File f84952c;

        /* renamed from: d */
        public final /* synthetic */ int f84953d;

        /* renamed from: e */
        public final /* synthetic */ long f84954e;

        /* renamed from: f */
        public final /* synthetic */ MirrorConfig f84955f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC22898a f84956g;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                FaceCollectManager.m46881Z().m46948t0();
                f.this.f84951b.m39404c();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$f$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                FaceCollectManager.m46881Z().m46948t0();
                f.this.f84951b.m39404c();
                C2947a.m4223g(C22984e.f84846m).postValue("101");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public f(final Activity val$mActivity, final C10349c0 val$progressWindow, final File val$uploadFile, final int val$camera, final long val$size, final MirrorConfig val$mirror, final AbstractC22898a val$executor) {
            this.f84950a = val$mActivity;
            this.f84951b = val$progressWindow;
            this.f84952c = val$uploadFile;
            this.f84953d = val$camera;
            this.f84954e = val$size;
            this.f84955f = val$mirror;
            this.f84956g = val$executor;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            if (this.f84950a.isFinishing()) {
                return;
            }
            try {
                if (result.getStatus() != 1) {
                    this.f84951b.m39407f();
                    C23017d.this.f84941b.postDelayed(new b(), 1000L);
                    return;
                }
                this.f84951b.m39410i();
                C23017d.this.f84941b.postDelayed(new a(), 1000L);
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                if (cloudDiskFile1 != null) {
                    String objectId = cloudDiskFile1.getObjectId();
                    String resid = cloudDiskFile1.getResid();
                    JSONObject jSONObject = new JSONObject();
                    String name = this.f84952c.getName();
                    jSONObject.put("name", name);
                    MediaMetadata mediaMetadataExtract = MediaMetadata.extract(this.f84950a, Uri.fromFile(this.f84952c));
                    jSONObject.put("duration", (long) Math.ceil(mediaMetadataExtract.duration / 1000.0d));
                    jSONObject.put("width", mediaMetadataExtract.videoWidth);
                    jSONObject.put("height", mediaMetadataExtract.videoHeight);
                    jSONObject.put(C12045c.f41447j, cloudDiskFile1.getThumbnail());
                    jSONObject.put("objectid", objectId);
                    jSONObject.put("resid", resid);
                    if (this.f84953d != -50) {
                        jSONObject.put("camare", this.f84953d + "");
                        jSONObject.put("camera", this.f84953d + "");
                    }
                    jSONObject.put("type", name.substring(name.lastIndexOf(C3734b.f7400h) + 1));
                    jSONObject.put("datasize", this.f84954e);
                    MirrorConfig mirrorConfig = this.f84955f;
                    if (mirrorConfig != null) {
                        jSONObject.put("isMirror", mirrorConfig.getIsMirror());
                        if (this.f84955f.getIsMirror() == 1) {
                            jSONObject.put("fid", this.f84955f.getFid());
                            jSONObject.put("mirrorConfig", C2987b.m4488i(this.f84955f.getFid()));
                        }
                    } else {
                        jSONObject.put("isMirror", 0);
                    }
                    jSONObject.put("result", 1);
                    this.f84956g.m91917r(C23017d.f84930c, jSONObject.toString());
                    C2947a.m4223g(C22984e.f84846m).postValue("101");
                }
            } catch (Exception unused) {
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
            if (this.f84950a.isFinishing()) {
                return;
            }
            this.f84951b.m39406e(upload, total);
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
            if (this.f84950a.isFinishing()) {
                return;
            }
            this.f84951b.m39409h(Color.parseColor("#33000000"));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$g */
    public class g implements C10349c0.c {

        /* renamed from: a */
        public final /* synthetic */ AbstractC22898a f84958a;

        /* renamed from: b */
        public final /* synthetic */ int f84959b;

        /* renamed from: c */
        public final /* synthetic */ Activity f84960c;

        /* renamed from: d */
        public final /* synthetic */ MirrorConfig f84961d;

        /* renamed from: e */
        public final /* synthetic */ File f84962e;

        /* renamed from: f */
        public final /* synthetic */ long f84963f;

        /* renamed from: g */
        public final /* synthetic */ String f84964g;

        /* renamed from: h */
        public final /* synthetic */ String f84965h;

        public g(final AbstractC22898a val$executor, final int val$camera, final Activity val$mActivity, final MirrorConfig val$mirror, final File val$uploadFile, final long val$size, final String val$uploadConfig, final String val$uploadParams) {
            this.f84958a = val$executor;
            this.f84959b = val$camera;
            this.f84960c = val$mActivity;
            this.f84961d = val$mirror;
            this.f84962e = val$uploadFile;
            this.f84963f = val$size;
            this.f84964g = val$uploadConfig;
            this.f84965h = val$uploadParams;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10349c0.c
        /* renamed from: b */
        public void mo39412b() {
            C23017d.this.m92388X(this.f84960c, this.f84961d, this.f84962e, this.f84963f, this.f84959b, this.f84958a, this.f84964g, this.f84965h);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10349c0.c
        /* renamed from: a */
        public void mo39411a() {
            if (C10807b.m41066p().m41072m() != null) {
                C10807b.m41066p().m41072m().cancel();
            }
            C23017d.this.m92384R(this.f84958a, this.f84959b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$h */
    public class h implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ Activity f84967a;

        /* renamed from: b */
        public final /* synthetic */ C10349c0 f84968b;

        /* renamed from: c */
        public final /* synthetic */ File f84969c;

        /* renamed from: d */
        public final /* synthetic */ long f84970d;

        /* renamed from: e */
        public final /* synthetic */ C7318b.i f84971e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                h.this.f84968b.m39404c();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$h$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                h.this.f84968b.m39404c();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public h(final Activity val$mActivity, final C10349c0 val$progressWindow, final File val$uploadFile, final long val$size, final C7318b.i val$callBack) {
            this.f84967a = val$mActivity;
            this.f84968b = val$progressWindow;
            this.f84969c = val$uploadFile;
            this.f84970d = val$size;
            this.f84971e = val$callBack;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            if (this.f84967a.isFinishing()) {
                return;
            }
            try {
                if (result.getStatus() != 1) {
                    this.f84968b.m39407f();
                    C23017d.this.f84941b.postDelayed(new b(), 1000L);
                    C6518a.m23606k(this.f84967a, result.getMessage()).m23623s();
                    return;
                }
                this.f84968b.m39410i();
                C23017d.this.f84941b.postDelayed(new a(), 1000L);
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                if (cloudDiskFile1 != null) {
                    String objectId = cloudDiskFile1.getObjectId();
                    String resid = cloudDiskFile1.getResid();
                    JSONObject jSONObject = new JSONObject();
                    String name = this.f84969c.getName();
                    jSONObject.put("name", name);
                    jSONObject.put("objectid", objectId);
                    jSONObject.put("resid", resid);
                    jSONObject.put("duration", (long) Math.ceil(MediaMetadata.extract(this.f84967a, Uri.fromFile(this.f84969c)).duration / 1000.0d));
                    jSONObject.put("camare", "2");
                    jSONObject.put("camera", "2");
                    jSONObject.put("type", name.substring(name.lastIndexOf(C3734b.f7400h) + 1));
                    jSONObject.put("datasize", this.f84970d);
                    String string = jSONObject.toString();
                    C6335d.m22919d().mo22907e("BottomPaneUtilVideo ", string);
                    C7318b.i iVar = this.f84971e;
                    if (iVar != null) {
                        iVar.mo27197a(string);
                    }
                }
            } catch (Exception unused) {
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
            if (this.f84967a.isFinishing()) {
                return;
            }
            this.f84968b.m39406e(upload, total);
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
            if (this.f84967a.isFinishing()) {
                return;
            }
            this.f84968b.m39409h(Color.parseColor("#33000000"));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$i */
    public class i implements C10349c0.c {

        /* renamed from: a */
        public final /* synthetic */ Activity f84973a;

        /* renamed from: b */
        public final /* synthetic */ File f84974b;

        /* renamed from: c */
        public final /* synthetic */ long f84975c;

        /* renamed from: d */
        public final /* synthetic */ C7318b.i f84976d;

        /* renamed from: e */
        public final /* synthetic */ View f84977e;

        public i(final Activity val$mActivity, final File val$uploadFile, final long val$size, final C7318b.i val$callBack, final View val$parentView) {
            this.f84973a = val$mActivity;
            this.f84974b = val$uploadFile;
            this.f84975c = val$size;
            this.f84976d = val$callBack;
            this.f84977e = val$parentView;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10349c0.c
        /* renamed from: b */
        public void mo39412b() {
            C23017d.this.m92389Y(this.f84973a, this.f84974b, this.f84975c, this.f84976d, this.f84977e);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10349c0.c
        /* renamed from: a */
        public void mo39411a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$j */
    public class j implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ Activity f84979a;

        /* renamed from: b */
        public final /* synthetic */ String f84980b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC22898a f84981c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$j$a */
        public class a implements C10813h.c {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.upload.C10813h.c
            public void onStart() {
                if (j.this.f84979a.isFinishing()) {
                    return;
                }
                j jVar = j.this;
                jVar.f84981c.f84533d.m106529L(jVar.f84979a.getString(C8207R.string.common_please_wait));
            }

            @Override // com.chaoxing.mobile.clouddisk.upload.C10813h.c
            /* renamed from: a */
            public void mo41180a(long bytesWritten, long contentLength, boolean done) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.d$j$b */
        public class b implements Observer<Result> {
            public b() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable Result result) {
                ArrayList arrayList;
                if (j.this.f84979a.isFinishing()) {
                    return;
                }
                if (result != null && result.getStatus() == 1 && (arrayList = (ArrayList) result.getData()) != null && !arrayList.isEmpty()) {
                    JSONObject jSONObject = (JSONObject) arrayList.get(0);
                    try {
                        jSONObject.put("result", 1);
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                    j.this.f84981c.m91917r(C23017d.f84930c, jSONObject.toString());
                }
                j.this.f84981c.f84533d.m106547q();
            }
        }

        public j(final Activity val$mActivity, final String val$upLoadUrl, final AbstractC22898a val$executor) {
            this.f84979a = val$mActivity;
            this.f84980b = val$upLoadUrl;
            this.f84981c = val$executor;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            if (uriFile != null) {
                if (uriFile.length() > C28841g.f108548g) {
                    C6518a.m23606k(this.f84979a, "视频文件超过100M").m23623s();
                } else {
                    C10813h.m41171f().m41179k((LifecycleOwner) this.f84979a, this.f84980b, new a(), uriFile, new b());
                }
            }
        }
    }

    /* renamed from: K */
    public void m92377K(Activity mActivity, final Uri uri, AbstractC22898a executor) {
        m92381O(mActivity, null, uri, executor, null, null);
    }

    /* renamed from: L */
    public void m92378L(Activity mActivity, MirrorConfig mirror, final Uri uri, int camera, long maxVideoSize, AbstractC22898a executor) {
        m92379M(mActivity, mirror, uri, camera, maxVideoSize, executor, null);
    }

    /* renamed from: M */
    public void m92379M(Activity mActivity, MirrorConfig mirror, final Uri uri, int camera, long maxVideoSize, AbstractC22898a executor, String config) {
        m92380N(mActivity, mirror, uri, camera, maxVideoSize, executor, config, null);
    }

    /* renamed from: S */
    public final void m92385S(int cameraQuality, JCameraConfig.C13697b builder) {
        if (cameraQuality == 1) {
            builder.m52634i(1200);
        } else if (cameraQuality != 3) {
            builder.m52634i(1900);
        } else {
            builder.m52634i(DefaultRetryPolicy.DEFAULT_TIMEOUT_MS);
        }
    }

    /* renamed from: e */
    public final void m92390e(String filePath, String result) {
        Bitmap bitmapDecodeFile = null;
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                options.inJustDecodeBounds = true;
                NBSBitmapFactoryInstrumentation.decodeFile(filePath, options);
                float fMax = Math.max(options.outWidth, options.outHeight) / 850.0f;
                if (fMax > 8.0f) {
                    fMax = 16.0f;
                } else if (fMax >= 6.0f) {
                    fMax = 8.0f;
                } else if (fMax >= 3.0f) {
                    fMax = 4.0f;
                } else if (fMax > 1.5d) {
                    fMax = 2.0f;
                }
                if (fMax >= 2.0f) {
                    options.inSampleSize = (int) fMax;
                }
                options.inJustDecodeBounds = false;
                bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(filePath, options);
                C26119y.m106933l0(bitmapDecodeFile, result, Bitmap.CompressFormat.JPEG, 30);
                if (bitmapDecodeFile != null) {
                    bitmapDecodeFile.recycle();
                }
            } catch (OutOfMemoryError e11) {
                e11.printStackTrace();
                if (bitmapDecodeFile != null) {
                    bitmapDecodeFile.recycle();
                }
            }
        } catch (Throwable th2) {
            if (bitmapDecodeFile != null) {
                bitmapDecodeFile.recycle();
            }
            throw th2;
        }
    }

    /* renamed from: j */
    public void m92393j(Fragment fragment, int maxImage, int isCropCover, int jCameraStatus, int requestCode) {
        m92394k(fragment, maxImage, isCropCover, jCameraStatus, 2, 1, -1.0d, 0, 0, requestCode);
    }

    /* renamed from: m */
    public void m92396m(Fragment fragment, int showIdCard, int maxImage, int isCropCover, int aspectRatioX, int aspectRatioY, int jCameraStatus, int cameraQuality, int saveGallery, int saveVideoGallery, double compressQuality, int maxVideoDuration, int clickRecord, int requestCode) {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(maxImage);
        if (isCropCover == 1) {
            c13697b.m52629d(1);
        }
        if (aspectRatioX > -1 && aspectRatioY > -1) {
            JCameraConfig.CutImageConfig cutImageConfig = new JCameraConfig.CutImageConfig();
            cutImageConfig.aspectX = aspectRatioX;
            cutImageConfig.aspectY = aspectRatioY;
            c13697b.m52631f(cutImageConfig);
        }
        m92385S(cameraQuality, c13697b);
        c13697b.m52632g(maxVideoDuration * 1000);
        if (compressQuality == -1.0d || compressQuality > 1.0d) {
            c13697b.m52628c(100);
        } else {
            c13697b.m52628c((int) (100.0d * compressQuality));
        }
        c13697b.m52630e(clickRecord);
        c13697b.m52636k(saveGallery);
        c13697b.m52637l(saveVideoGallery);
        C23913a c23913aM97492h0 = C23913a.m97492h0();
        c13697b.m52641p(jCameraStatus);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52640o("正在语音通话，请稍后再试");
        } else if (c23913aM97492h0 != null && c23913aM97492h0.m97565n0() == 1) {
            c13697b.m52640o("正在录音，请稍后再试");
        }
        if (showIdCard > 0) {
            c13697b.m52639n(showIdCard);
        } else if (clickRecord == 1) {
            c13697b.m52639n(JCameraView.CameraSupportType.SHOW_MODE_WITH_CLICK_CAPTURE.ordinal());
        }
        JCameraActivity.m58701k6(fragment, c13697b.m52626a(), requestCode);
    }

    /* renamed from: V */
    public static void m92359V(Activity mActivity, int common_requestCode, int other_requestCode) {
        mActivity.startActivityForResult(new Intent(mActivity, (Class<?>) VideoSelectActivity.class), other_requestCode);
    }

    /* renamed from: W */
    public static void m92360W(Fragment fragment, int common_requestCode, int other_requestCode) {
        fragment.startActivityForResult(new Intent(fragment.getContext(), (Class<?>) VideoSelectActivity.class), other_requestCode);
    }

    /* renamed from: A */
    public void m92367A(Fragment fragment, MirrorConfig mirror, final List<Uri> selectedImg, int requestCode, String uploadParams, String uploadConfig) {
        if (selectedImg == null) {
            return;
        }
        UploadListActivity.m40973w6(fragment, mirror, selectedImg, uploadParams, uploadConfig, requestCode);
    }

    /* renamed from: B */
    public void m92368B(Context context, final List<Uri> selectedImg, final AbstractC22898a executor) {
        if (selectedImg == null) {
            return;
        }
        new c(executor, selectedImg, context).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* renamed from: C */
    public void m92369C(final Activity mActivity, final List<Uri> imgPaths, final AbstractC22898a executor) {
        if (imgPaths == null || imgPaths.isEmpty()) {
            return;
        }
        UriFile.factory().mo22841d().mo22829b(C8104e.m30969l().m30979m(), imgPaths).observeForever(new a(mActivity, C21883s.m87279u8(), executor));
    }

    /* renamed from: D */
    public void m92370D(Context context, List<Parcelable> selected, AbstractC22898a executor, int canSelectFile) {
        if (selected == null) {
            return;
        }
        executor.m91917r(f84932e, m92391f(context, selected, canSelectFile));
    }

    /* renamed from: E */
    public void m92371E(ArrayList<ConversationInfo> listChatGroup, AbstractC22898a executor) {
        if (listChatGroup == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<ConversationInfo> it = listChatGroup.iterator();
            while (it.hasNext()) {
                ConversationInfo next = it.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("groupId", next.getId());
                jSONObject2.put(C14164z.f48667f, next.getTitle());
                jSONObject2.put("listPic", (Object) next.getListPic());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("selectInfo", jSONArray.toString());
            executor.m91917r(f84936i, jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: F */
    public void m92372F(List<Resource> selectedResource, AbstractC22898a executor) {
        if (selectedResource == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(selectedResource);
        try {
            String strM107913D = C41243d.m166798a().m107913D(arrayList);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("selectInfo", strM107913D);
            executor.m91917r(f84931d, jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: G */
    public void m92373G(ThirdCloudData cloudData, final AbstractC22898a executor) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("html", cloudData.getHtml());
            jSONObject.put("size", cloudData.getSize());
            jSONObject.put("duration", cloudData.getDuration());
            executor.m91917r(f84934g, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    /* renamed from: H */
    public void m92374H(List<CloudDiskFile1> list, int type, AbstractC22898a executor) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("camera", type);
            jSONObject.put("files", C0133a.m642g(list));
            jSONObject.put("result", 1);
            executor.m91917r(f84930c, jSONObject.toString());
            C2947a.m4223g(C22984e.f84846m).postValue("101");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: O */
    public void m92381O(Activity mActivity, MirrorConfig mirror, final Uri uri, AbstractC22898a executor, String config, String uploadParams) {
        m92380N(mActivity, mirror, uri, -50, 0L, executor, config, uploadParams);
    }

    /* renamed from: P */
    public void m92382P(List<Object> selectedCloud, AbstractC22898a executor) {
        if (selectedCloud == null) {
            return;
        }
        try {
            String strM107913D = C41243d.m166798a().m107913D(selectedCloud);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("selectInfo", strM107913D);
            executor.m91917r(f84933f, jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Q */
    public void m92383Q(ArrayList<CloudDiskFile1> selectedCloud, AbstractC22898a executor) {
        if (selectedCloud == null) {
            return;
        }
        try {
            String strM107913D = C41243d.m166798a().m107913D(selectedCloud);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("selectInfo", strM107913D);
            executor.m91917r(f84933f, jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: R */
    public final void m92384R(AbstractC22898a executor, int camera) {
        if (executor != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", -1);
                jSONObject.put("camera", camera);
                executor.m91917r(executor.f84532c, jSONObject.toString());
                C2947a.m4223g(C22984e.f84846m).postValue("102");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: T */
    public void m92386T(String fid) {
        this.f84940a.setFid(fid);
    }

    /* renamed from: U */
    public void m92387U(int isMirror) {
        this.f84940a.setIsMirror(isMirror);
    }

    /* renamed from: X */
    public final void m92388X(final Activity mActivity, MirrorConfig mirror, final File uploadFile, final long size, final int camera, final AbstractC22898a executor, String uploadConfig, String uploadParams) {
        String str;
        String str2;
        C10349c0 c10349c0 = new C10349c0(mActivity, executor.f84533d.m106541k());
        CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
        cloudUploadConfig.putRequestParams("srcAsHd", "1");
        if (C33960f.m137137m(uploadConfig)) {
            str = uploadConfig;
            cloudUploadConfig.setUploadConfigs((Map) C0133a.m638c(str, new d().m2969g()));
        } else {
            str = uploadConfig;
        }
        if (C33960f.m137137m(uploadParams)) {
            str2 = uploadParams;
            Map map = (Map) C0133a.m638c(str2, new e().m2969g());
            for (String str3 : map.keySet()) {
                cloudUploadConfig.putRequestParams(str3, (String) map.get(str3));
            }
        } else {
            str2 = uploadParams;
        }
        C10807b.m41066p().m41082x(mirror);
        C10807b.m41066p().m41068B(Uri.fromFile(uploadFile), cloudUploadConfig, new f(mActivity, c10349c0, uploadFile, camera, size, mirror, executor));
        c10349c0.m39405d(new g(executor, camera, mActivity, mirror, uploadFile, size, str, str2));
    }

    /* renamed from: Y */
    public void m92389Y(final Activity mActivity, final File uploadFile, final long size, final C7318b.i callBack, View parentView) {
        C10349c0 c10349c0 = new C10349c0(mActivity, parentView);
        CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
        cloudUploadConfig.putRequestParams("srcAsHd", "1");
        C10807b.m41066p().m41068B(Uri.fromFile(uploadFile), cloudUploadConfig, new h(mActivity, c10349c0, uploadFile, size, callBack));
        c10349c0.m39405d(new i(mActivity, uploadFile, size, callBack, parentView));
    }

    /* renamed from: f */
    public final String m92391f(Context context, List<Parcelable> list, int canSelectFile) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            for (Parcelable parcelable : list) {
                if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                    Note note = (Note) parcelable;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("name", note.getNoteTitle(context));
                    jSONObject2.put("link", String.format("https://sharewh.chaoxing.com/share/%s?t=3", note.getCid()));
                    jSONObject2.put("title", note.getTitle());
                    jSONObject2.put("noteCid", note.getCid());
                    jSONObject2.put(C33665n.f128659s, note.getShareUrl());
                    if (note instanceof NoteInfo) {
                        NoteInfo noteInfo = (NoteInfo) note;
                        jSONObject2.put("createrName", noteInfo.getCreaterName());
                        jSONObject2.put("createrId ", noteInfo.getCreaterId());
                        jSONObject2.put("createrPuid ", noteInfo.getCreaterPuid());
                    }
                    jSONArray.put(jSONObject2);
                } else if (parcelable instanceof NoteBook) {
                    if (canSelectFile != 0) {
                        NoteBook noteBook = (NoteBook) parcelable;
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("cid", noteBook.getCid());
                        jSONObject3.put("introduce", noteBook.getIntroduce());
                        jSONObject3.put("isNoteFile", 1);
                        jSONObject3.put("name", noteBook.getName());
                        jSONObject3.put("openedState", noteBook.getOpenedState());
                        jSONArray.put(jSONObject3);
                    }
                } else if (parcelable instanceof Attachment) {
                    Attachment attachment = (Attachment) parcelable;
                    if (attachment.getAtt_note() != null) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("name", attachment.getAtt_note().getNoteTitle());
                        jSONObject4.put("link", String.format("https://sharewh.chaoxing.com/share/%s?t=3", attachment.getAtt_note().getCid()));
                        jSONObject4.put("title", attachment.getAtt_note().getTitle());
                        jSONObject4.put("noteCid", attachment.getAtt_note().getCid());
                        jSONObject4.put(C33665n.f128659s, attachment.getAtt_note().getShareUrl());
                        jSONObject4.put("createrName", attachment.getAtt_note().getCreatorName());
                        jSONObject4.put("createrId ", attachment.getAtt_note().getCreatorId());
                        jSONObject4.put("createrPuid ", attachment.getAtt_note().getCreaterPuid());
                        jSONArray.put(jSONObject4);
                    }
                }
            }
            jSONObject.put("selectInfo", jSONArray.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: i */
    public void m92392i(Activity mActivity, int maxImage, int requestCode) {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(maxImage);
        c13697b.m52641p(257);
        C23913a c23913aM97492h0 = C23913a.m97492h0();
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52640o("正在语音通话，请稍后再试");
        } else if (c23913aM97492h0 != null && c23913aM97492h0.m97565n0() == 1) {
            c13697b.m52640o("正在录音，请稍后再试");
        }
        JCameraActivity.m58700j6(mActivity, c13697b.m52626a(), requestCode);
    }

    /* renamed from: k */
    public void m92394k(Fragment fragment, int maxImage, int isCropCover, int jCameraStatus, int cameraQuality, int saveGallery, double compressQuality, int maxVideoDuration, int clickRecord, int requestCode) {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(maxImage);
        if (isCropCover == 1) {
            c13697b.m52629d(1);
        }
        m92385S(cameraQuality, c13697b);
        if (compressQuality == -1.0d || compressQuality > 1.0d) {
            c13697b.m52628c(100);
        } else {
            c13697b.m52628c((int) (compressQuality * 100.0d));
        }
        c13697b.m52630e(clickRecord);
        c13697b.m52632g(maxVideoDuration * 1000);
        c13697b.m52636k(saveGallery);
        C23913a c23913aM97492h0 = C23913a.m97492h0();
        c13697b.m52641p(jCameraStatus);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52640o("正在语音通话，请稍后再试");
        } else if (c23913aM97492h0 != null && c23913aM97492h0.m97565n0() == 1) {
            c13697b.m52640o("正在录音，请稍后再试");
        }
        if (clickRecord == 1) {
            c13697b.m52639n(JCameraView.CameraSupportType.SHOW_MODE_WITH_CLICK_CAPTURE.ordinal());
        }
        JCameraActivity.m58701k6(fragment, c13697b.m52626a(), requestCode);
    }

    /* renamed from: l */
    public void m92395l(Fragment fragment, int maxImage, int jCameraStatus, int cameraQuality, int saveGallery, int saveVideoGallery, double compressQuality, int requestCode) {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(maxImage);
        m92385S(cameraQuality, c13697b);
        if (compressQuality == -1.0d || compressQuality > 1.0d) {
            c13697b.m52628c(100);
        } else {
            c13697b.m52628c((int) (compressQuality * 100.0d));
        }
        c13697b.m52636k(saveGallery);
        c13697b.m52637l(saveVideoGallery);
        C23913a c23913aM97492h0 = C23913a.m97492h0();
        c13697b.m52641p(jCameraStatus);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52640o("正在语音通话，请稍后再试");
        } else if (c23913aM97492h0 != null && c23913aM97492h0.m97565n0() == 1) {
            c13697b.m52640o("正在录音，请稍后再试");
        }
        c13697b.m52641p(257);
        c13697b.m52639n(JCameraView.CameraSupportType.SHOW_MODE_WITH_MULTI_IMAGES.ordinal());
        JCameraActivity.m58701k6(fragment, c13697b.m52626a(), requestCode);
    }

    /* renamed from: n */
    public void m92397n(String str_attachment, final AbstractC22898a executor) {
        executor.m91917r(f84934g, str_attachment);
    }

    /* renamed from: o */
    public void m92398o(List<Group> selectedGroup, AbstractC22898a executor) {
        if (selectedGroup == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            for (Group group : selectedGroup) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("bbsid", group.getBbsid());
                jSONObject2.put("id", group.getId());
                jSONObject2.put("imgUrl", group.getLogo());
                jSONObject2.put("name ", group.getName());
                jSONObject2.put("ctype", group.getCtype());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("selectInfo", jSONArray.toString());
            executor.m91917r(f84935h, jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: p */
    public void m92399p(WebAppViewerFragment fragment, MirrorConfig mirror, List<AlbumItem> selectAlbum, int requestCode, String uploadParams, String uploadConfig) {
        if (selectAlbum == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AlbumItem> it = selectAlbum.iterator();
        while (it.hasNext()) {
            arrayList.add(Uri.fromFile(new File(it.next().getMediaPath())));
        }
        UploadListActivity.m40965s6(fragment, arrayList, mirror, uploadParams, uploadConfig, requestCode);
    }

    /* renamed from: q */
    public void m92400q(WebAppViewerFragment fragment, MirrorConfig mirror, double compressQuality, List<Uri> selectAlbum, int requestCode, String uploadParams, String uploadConfig) {
        if (selectAlbum == null) {
            return;
        }
        UploadListActivity.m40962q6(fragment, selectAlbum, compressQuality, mirror, uploadParams, uploadConfig, requestCode);
    }

    /* renamed from: r */
    public void m92401r(WebAppViewerFragment fragment, MirrorConfig mirror, List<Uri> selectAlbum, int requestCode, String uploadParams, String uploadConfig) {
        if (selectAlbum == null) {
            return;
        }
        UploadListActivity.m40965s6(fragment, selectAlbum, mirror, uploadParams, uploadConfig, requestCode);
    }

    /* renamed from: s */
    public void m92402s(Context context, final List<AlbumItem> selectedImg, final AbstractC22898a executor) {
        if (selectedImg == null) {
            return;
        }
        new b(executor, selectedImg, context.getApplicationContext()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* renamed from: t */
    public void m92403t(Fragment fragment, MirrorConfig mirror, final List<AlbumItem> selectedImg, int requestCode, String uploadParams, String uploadConfig) {
        if (selectedImg == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AlbumItem> it = selectedImg.iterator();
        while (it.hasNext()) {
            arrayList.add(Uri.fromFile(new File(it.next().getMediaPath())));
        }
        UploadListActivity.m40973w6(fragment, mirror, arrayList, uploadParams, uploadConfig, requestCode);
    }

    /* renamed from: u */
    public void m92404u(String imagesJson, int type, AbstractC22898a executor) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("camera", type);
            jSONObject.put("files", imagesJson);
            jSONObject.put("result", 1);
            executor.m91917r(f84930c, jSONObject.toString());
            C2947a.m4223g(C22984e.f84846m).postValue("101");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: v */
    public void m92405v(Fragment fragment, MirrorConfig mirror, double compressQuality, final List<Uri> list, int requestCode, String uploadParams, String uploadConfig) {
        if (list == null) {
            return;
        }
        UploadListActivity.m40971v6(fragment, mirror, compressQuality, list, uploadParams, uploadConfig, requestCode);
    }

    /* renamed from: w */
    public void m92406w(Context context, MirrorConfig mirror, final List<Uri> selectedImg, int requestCode) {
        if (selectedImg == null) {
            return;
        }
        UploadListActivity.m40969u6(context, mirror, selectedImg, null, null, requestCode);
    }

    /* renamed from: x */
    public void m92407x(Context context, final List<Uri> selectedImg, int requestCode) {
        if (selectedImg == null) {
            return;
        }
        UploadListActivity.m40969u6(context, null, selectedImg, null, null, requestCode);
    }

    /* renamed from: y */
    public void m92408y(Fragment fragment, MirrorConfig mirror, double imageCompressQuality, final List<Uri> selectedImg, int requestCode, String uploadParams, String uploadConfig) {
        if (selectedImg == null) {
            return;
        }
        UploadListActivity.m40971v6(fragment, mirror, imageCompressQuality, selectedImg, uploadParams, uploadConfig, requestCode);
    }

    /* renamed from: z */
    public void m92409z(Fragment fragment, MirrorConfig mirror, final List<Uri> selectedImg, int requestCode) {
        if (selectedImg == null) {
            return;
        }
        UploadListActivity.m40975x6(fragment, selectedImg, mirror, requestCode);
    }

    /* renamed from: g */
    public static HashMap<String, Object> m92365g(Activity mActivity, final Uri uri) {
        String string;
        if (uri.toString().startsWith(CommonUtility.PREFIX_URI)) {
            Cursor cursorQuery = mActivity.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst()) {
                    HashMap<String, Object> map = new HashMap<>();
                    int columnIndex = cursorQuery.getColumnIndex("_data");
                    if (columnIndex > -1) {
                        string = cursorQuery.getString(columnIndex);
                        map.put("path", string);
                    } else {
                        string = "";
                    }
                    int columnIndex2 = cursorQuery.getColumnIndex("_size");
                    if (columnIndex2 > -1) {
                        map.put("size", Long.valueOf(cursorQuery.getLong(columnIndex2)));
                    }
                    m92366h(mActivity, map, string);
                    return map;
                }
                cursorQuery.close();
                return null;
            }
            return null;
        }
        File file = new File(uri.getPath());
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("path", file.getAbsolutePath());
        map2.put("size", Long.valueOf(file.length()));
        m92366h(mActivity, map2, uri.getPath());
        return map2;
    }

    /* renamed from: h */
    public static void m92366h(Context context, HashMap<String, Object> data, String videoPath) {
        if (C26117w.m106865q(videoPath)) {
            return;
        }
        MediaMetadata mediaMetadataExtract = MediaMetadata.extract(context, Uri.fromFile(new File(videoPath)));
        data.put("duration", Long.valueOf((long) Math.ceil(mediaMetadataExtract.duration / 1000.0d)));
        data.put("width", Integer.valueOf(mediaMetadataExtract.videoWidth));
        data.put("height", Integer.valueOf(mediaMetadataExtract.videoHeight));
    }

    /* renamed from: I */
    public void m92375I(final Activity mActivity, Uri uri, final AbstractC22898a executor) {
        UriFile.factory().mo22841d().mo22828a(C8104e.m30969l().m30979m(), uri).observeForever(new j(mActivity, C21883s.m87279u8(), executor));
    }

    /* renamed from: J */
    public void m92376J(Activity mActivity, final Uri uri, C7318b.i callBack, View parentView) {
        String str;
        HashMap<String, Object> mapM92365g = m92365g(mActivity, uri);
        if (mapM92365g.containsKey("path")) {
            str = (String) mapM92365g.get("path");
        } else {
            str = "";
        }
        if (C26117w.m106865q(str)) {
            C6518a.m23606k(mActivity, mActivity.getResources().getString(C8207R.string.video_no_tip)).m23623s();
        } else {
            m92389Y(mActivity, new File(str), ((Long) mapM92365g.get("size")).longValue(), callBack, parentView);
        }
    }

    /* renamed from: N */
    public void m92380N(Activity mActivity, MirrorConfig mirror, final Uri uri, int camera, long maxVideoSize, AbstractC22898a executor, String config, String uploadParams) {
        String str;
        HashMap<String, Object> mapM92365g = m92365g(mActivity, uri);
        if (mapM92365g.containsKey("path")) {
            str = (String) mapM92365g.get("path");
        } else {
            str = "";
        }
        if (C26117w.m106865q(str)) {
            C6518a.m23606k(mActivity, mActivity.getResources().getString(C8207R.string.video_no_tip)).m23623s();
            return;
        }
        long jLongValue = ((Long) mapM92365g.get("size")).longValue();
        if (maxVideoSize != 0 && jLongValue > maxVideoSize) {
            C6518a.m23606k(mActivity, "视频文件超过" + C2974a.m4387b(maxVideoSize)).m23623s();
            m92384R(executor, camera);
            return;
        }
        m92388X(mActivity, mirror, new File(str), jLongValue, camera, executor, config, uploadParams);
    }
}
