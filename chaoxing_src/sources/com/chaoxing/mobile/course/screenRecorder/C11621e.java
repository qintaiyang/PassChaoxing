package com.chaoxing.mobile.course.screenRecorder;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.media.MediaMetadata;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.MeetingFeedBackWebViewActivity;
import com.chaoxing.mobile.conferencesw.bean.CloudDiskScreenFile;
import com.chaoxing.mobile.course.screenRecorder.C11622f;
import com.chaoxing.mobile.course.screenRecorder.ScreenCaptureFloat4FeedbackWindow;
import com.chaoxing.mobile.course.screenRecorder.ScreenCaptureFloatWindow;
import com.chaoxing.mobile.course.suke.FunConfig;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.fanya.C12267f;
import com.chaoxing.mobile.util.C22798v;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.record.manager.C23916d;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.task.AsyncTaskC26059c;
import com.fanzhou.util.C26099e;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ga.C33328b;
import ie.C33960f;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.screenRecorder.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11621e {

    /* renamed from: l */
    public static C11621e f39843l;

    /* renamed from: a */
    public ScreenCaptureFloatWindow f39844a;

    /* renamed from: b */
    public ScreenCaptureFloat4FeedbackWindow f39845b;

    /* renamed from: c */
    public Context f39846c;

    /* renamed from: d */
    public FunConfig f39847d;

    /* renamed from: e */
    public String f39848e;

    /* renamed from: f */
    public WebClient f39849f;

    /* renamed from: h */
    public int f39851h;

    /* renamed from: i */
    public String f39852i;

    /* renamed from: g */
    public int f39850g = 1;

    /* renamed from: j */
    public InterfaceC8103d f39853j = new i();

    /* renamed from: k */
    public final C11622f.b f39854k = new j();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f39856a;

        public b(final Activity val$activity) {
            this.f39856a = val$activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            if (C11621e.this.f39844a != null) {
                C11621e.this.f39844a.m44732f();
            }
            if (C11621e.this.f39845b != null) {
                C11621e.this.f39845b.m44719f();
            }
            C11621e.this.m44788F(this.f39856a);
            C11622f.m44825i().m44842v();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$c */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f39858a;

        public c(final Activity val$activity) {
            this.f39858a = val$activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            C12267f.m47335l().m47338A(this.f39858a, C23916d.m97581f().m97585h());
            C12267f.m47335l().m47341D("");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$d */
    public class d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f39860a;

        /* renamed from: b */
        public final /* synthetic */ String f39861b;

        public d(final Activity val$activity, final String val$videoPath) {
            this.f39860a = val$activity;
            this.f39861b = val$videoPath;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            C11621e.this.m44807t(this.f39860a, this.f39861b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$e */
    public class e implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Activity f39863a;

        /* renamed from: b */
        public final /* synthetic */ String f39864b;

        public e(final Activity val$context, final String val$filePath) {
            this.f39863a = val$context;
            this.f39864b = val$filePath;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C11621e c11621e = C11621e.this;
            c11621e.m44806X(this.f39863a, c11621e.f39848e, chooseFolder, rootFolder, this.f39864b);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
            C12267f.m47335l().m47338A(this.f39863a, C23916d.m97581f().m97585h());
            C12267f.m47335l().m47341D("");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$f */
    public class f implements C10400s.g0 {

        /* renamed from: a */
        public final /* synthetic */ File f39866a;

        /* renamed from: b */
        public final /* synthetic */ Activity f39867b;

        /* renamed from: c */
        public final /* synthetic */ String f39868c;

        /* renamed from: d */
        public final /* synthetic */ CloudDiskFile1 f39869d;

        /* renamed from: e */
        public final /* synthetic */ CloudDiskFile1 f39870e;

        @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
        /* renamed from: a */
        public void mo34947a(int code, String message) throws InterruptedException {
            if (code == 1) {
                C11621e.this.m44809v(this.f39867b, this.f39868c, this.f39866a, this.f39869d, this.f39870e);
            } else {
                C6518a.m23606k(this.f39867b, message).m23623s();
            }
        }

        public f(final File val$file, final Activity val$activity, final String val$uniqueId, final CloudDiskFile1 val$folder, final CloudDiskFile1 val$rootFolder) {
            this.f39866a = val$file;
            this.f39867b = val$activity;
            this.f39868c = val$uniqueId;
            this.f39869d = val$folder;
            this.f39870e = val$rootFolder;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.g0
        /* renamed from: b */
        public void mo39701b(int code, CloudDiskFile1 cloudDiskFile1) throws InterruptedException {
            C11618b.m44760a(this.f39866a, false);
            C12267f.m47335l().m47340C(this.f39867b, C11621e.this.m44784B(cloudDiskFile1));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$g */
    public class g implements ScreenCaptureFloatWindow.InterfaceC11614e {
        public g() {
        }

        @Override // com.chaoxing.mobile.course.screenRecorder.ScreenCaptureFloatWindow.InterfaceC11614e
        public void onStop() {
            C11621e.this.m44787E();
        }

        @Override // com.chaoxing.mobile.course.screenRecorder.ScreenCaptureFloatWindow.InterfaceC11614e
        /* renamed from: a */
        public void mo44739a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$h */
    public class h implements ScreenCaptureFloat4FeedbackWindow.InterfaceC11609c {
        public h() {
        }

        @Override // com.chaoxing.mobile.course.screenRecorder.ScreenCaptureFloat4FeedbackWindow.InterfaceC11609c
        /* renamed from: a */
        public void mo44726a() {
            C11621e.this.m44787E();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$i */
    public class i extends C8115p {
        public i() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            C11621e.this.m44802T();
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            C11621e.this.m44786D();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$j */
    public class j implements C11622f.b {
        public j() {
        }

        @Override // com.chaoxing.mobile.course.screenRecorder.C11622f.b
        /* renamed from: a */
        public void mo44813a(String msg) {
            C6518a.m23606k(C11621e.this.f39846c, msg).m23623s();
            if (C11621e.this.f39851h == C10883e.f36872o0) {
                C11621e.this.m44808u();
                return;
            }
            C11621e.this.m44789G(3);
            C12267f.m47335l().m47341D("");
            C11621e.this.m44808u();
        }

        @Override // com.chaoxing.mobile.course.screenRecorder.C11622f.b
        /* renamed from: b */
        public void mo44814b() throws InterruptedException {
            if (C11621e.this.f39851h == C10883e.f36872o0) {
                return;
            }
            C12267f.m47335l().m47341D(C11621e.this.f39848e);
            C12267f.m47335l().m47340C(C8104e.m30969l().m30979m(), C12267f.m47336o(C11621e.this.f39847d != null ? C0133a.m642g(C11621e.this.f39847d) : ""));
            C12267f.m47335l().m47340C(C8104e.m30969l().m30979m(), C11621e.this.m44783A());
            C11621e.this.m44789G(1);
        }

        @Override // com.chaoxing.mobile.course.screenRecorder.C11622f.b
        /* renamed from: c */
        public void mo44815c(String timeTip) {
            if (C11621e.this.f39844a != null) {
                C11621e.this.f39844a.m44738l(timeTip);
            }
            if (C11621e.this.f39845b != null) {
                C11621e.this.f39845b.m44725l(timeTip);
            }
        }

        @Override // com.chaoxing.mobile.course.screenRecorder.C11622f.b
        /* renamed from: d */
        public void mo44816d(String videoPath) {
            if (C11621e.this.f39851h == C10883e.f36872o0) {
                C11621e.this.m44804V(videoPath);
                return;
            }
            C11621e.this.m44789G(2);
            C11621e.this.m44808u();
            C11621e.this.m44801S(videoPath);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$k */
    public class k implements InterfaceC40499d<TDataList<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f39876a;

        public k(final String val$videoPath) {
            this.f39876a = val$videoPath;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C11621e.this.m44805W(this.f39876a, "");
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TDataList<String> tDataList) {
            String str;
            if (tDataList.getResult() == 1 && tDataList.getData() != null && tDataList.getData().getList() != null && !tDataList.getData().getList().isEmpty()) {
                str = tDataList.getData().getList().get(0);
            } else {
                str = "";
            }
            C11621e.this.m44805W(this.f39876a, str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$l */
    public class l implements InterfaceC40498c<TDataList<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f39878a;

        public l(final String val$videoPath) {
            this.f39878a = val$videoPath;
        }

        /* renamed from: a */
        public TDataList<String> m44818a() {
            TDataList<String> tDataList;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM91542g = C22802x.m91542g(C11621e.this.m44785C(this.f39878a), UUID.randomUUID().toString());
                if (!C26117w.m106867s(strM91542g)) {
                    File file = new File(strM91542g);
                    if (file.exists()) {
                        String strM91502s = C22798v.m91502s(C11621e.this.f39846c, file);
                        if (!C26117w.m106867s(strM91502s)) {
                            tDataList = new TDataList<>();
                            tDataList.setResult(1);
                            TList<String> tList = new TList<>();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(strM91502s);
                            tList.setList(arrayList);
                            tDataList.setData(tList);
                        } else {
                            tDataList = new TDataList<>();
                            tDataList.setResult(0);
                            TList<String> tList2 = new TList<>();
                            tList2.setList(new ArrayList());
                            tDataList.setData(tList2);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return tDataList;
                    }
                    TDataList<String> tDataListGenerateErrorResult = AsyncTaskC26059c.generateErrorResult(C11621e.this.f39846c, null, C11621e.this.f39846c.getString(C25727R.string.exception_data_is_empty));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return tDataListGenerateErrorResult;
                }
                TDataList<String> tDataListGenerateErrorResult2 = AsyncTaskC26059c.generateErrorResult(C11621e.this.f39846c, null, C11621e.this.f39846c.getString(C25727R.string.exception_data_json_error));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataListGenerateErrorResult2;
            } catch (Exception e11) {
                e11.printStackTrace();
                TDataList<String> tDataListGenerateErrorResult3 = AsyncTaskC26059c.generateErrorResult(C11621e.this.f39846c, e11, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataListGenerateErrorResult3;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TDataList<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TDataList<String> tDataListM44818a = m44818a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataListM44818a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$m */
    public class m implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ String f39880a;

        public m(final String val$videoPath) {
            this.f39880a = val$videoPath;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            C11621e.this.m44805W(this.f39880a, s11);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$n */
    public class n implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ String f39882a;

        public n(final String val$videoPath) {
            this.f39882a = val$videoPath;
        }

        /* renamed from: a */
        public String m44820a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM44781s = C11621e.m44781s(C11621e.this.m44785C(this.f39882a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM44781s;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM44820a = m44820a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM44820a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.e$o */
    public class o implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ String f39884a;

        /* renamed from: b */
        public final /* synthetic */ File f39885b;

        public o(final String val$conver, final File val$file) {
            this.f39884a = val$conver;
            this.f39885b = val$file;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            CloudDiskFile1 cloudDiskFile1;
            if (result.getStatus() == 1 && (cloudDiskFile1 = (CloudDiskFile1) result.getData()) != null) {
                CloudDiskScreenFile cloudDiskScreenFileConvert = CloudDiskScreenFile.convert(cloudDiskFile1);
                if (!C26117w.m106867s(this.f39884a)) {
                    cloudDiskScreenFileConvert.setThumbnail(this.f39884a);
                }
                if (C11621e.this.f39849f != null && C11621e.this.f39849f.m106541k() != null && !C26119y.m106919e0(C11621e.this.f39849f.m106541k().getContext())) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("screenrecord", new JSONObject(C41243d.m166798a().m107913D(cloudDiskScreenFileConvert)));
                        C11621e.this.f39849f.m106555y("CLIENT_CLOUD_KETANG_RESULT", jSONObject.toString());
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                } else if (LessonOnlineManager.m41792q5()) {
                    LessonOnlineManager.m41732W3(C11621e.this.f39846c).m41924M8(cloudDiskScreenFileConvert);
                }
            }
            C26099e.m106604b(this.f39885b);
            C11621e.this.m44808u();
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0022: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:35), block:B:8:0x0022 */
    /* renamed from: s */
    public static String m44781s(Bitmap bitmap) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        String strEncodeToString;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
            if (bitmap != null) {
                try {
                    byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream2);
                        byteArrayOutputStream2.flush();
                        byteArrayOutputStream2.close();
                        strEncodeToString = Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 0);
                        byteArrayOutputStream3 = byteArrayOutputStream2;
                    } catch (IOException e11) {
                        e = e11;
                        e.printStackTrace();
                        if (byteArrayOutputStream2 == null) {
                            return null;
                        }
                        try {
                            byteArrayOutputStream2.flush();
                            byteArrayOutputStream2.close();
                            return null;
                        } catch (IOException e12) {
                            e12.printStackTrace();
                            return null;
                        }
                    }
                } catch (IOException e13) {
                    e = e13;
                    byteArrayOutputStream2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayOutputStream3 != null) {
                        try {
                            byteArrayOutputStream3.flush();
                            byteArrayOutputStream3.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    throw th;
                }
            } else {
                strEncodeToString = null;
            }
            if (byteArrayOutputStream3 != null) {
                try {
                    byteArrayOutputStream3.flush();
                    byteArrayOutputStream3.close();
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
            }
            return strEncodeToString;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream3 = byteArrayOutputStream;
        }
    }

    /* renamed from: H */
    public void m44790H() {
        this.f39849f = null;
    }

    /* renamed from: z */
    public static C11621e m44782z() {
        if (f39843l == null) {
            synchronized (C11621e.class) {
                try {
                    if (f39843l == null) {
                        f39843l = new C11621e();
                    }
                } finally {
                }
            }
        }
        return f39843l;
    }

    /* renamed from: A */
    public final String m44783A() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 4);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("logType", 1);
            jSONObject2.put("videoName", C11622f.m44825i().m44830h());
            jSONObject.put("data", jSONObject2.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: B */
    public final String m44784B(CloudDiskFile1 cloudDiskFile1) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 4);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("logType", 0);
            jSONObject2.put("fileType", 1);
            jSONObject2.put("objectId", cloudDiskFile1.getObjectId());
            jSONObject.put("data", jSONObject2.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: D */
    public final void m44786D() {
        ScreenCaptureFloatWindow screenCaptureFloatWindow = this.f39844a;
        if (screenCaptureFloatWindow != null) {
            screenCaptureFloatWindow.m44732f();
        }
        ScreenCaptureFloat4FeedbackWindow screenCaptureFloat4FeedbackWindow = this.f39845b;
        if (screenCaptureFloat4FeedbackWindow != null) {
            screenCaptureFloat4FeedbackWindow.m44719f();
        }
    }

    /* renamed from: F */
    public final void m44788F(Activity activity) {
        String strM41839C3 = LessonOnlineManager.m41732W3(this.f39846c).m41839C3();
        String strConcat = strM41839C3.contains("?") ? strM41839C3.concat("&qrcode=").concat(LessonOnlineManager.m41732W3(this.f39846c).m42149n3()).concat("&meetViewUuid=").concat(LessonOnlineManager.m41732W3(this.f39846c).m42141m4()) : strM41839C3.concat("?qrcode=").concat(LessonOnlineManager.m41732W3(this.f39846c).m42149n3()).concat("&meetViewUuid=").concat(LessonOnlineManager.m41732W3(this.f39846c).m42141m4());
        Intent intent = new Intent(activity, (Class<?>) MeetingFeedBackWebViewActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle("问题反馈");
        webViewerParams.setUrl(strConcat);
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        intent.addFlags(131072);
        activity.startActivity(intent);
    }

    /* renamed from: G */
    public final void m44789G(int status) {
        if (this.f39851h == C10883e.f36872o0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", status);
            WebClient webClient = this.f39849f;
            if (webClient != null) {
                webClient.m106555y("CLIENT_SCREEN_RECORDER_STATUS", jSONObject.toString());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: I */
    public void m44791I(String fileName) {
        this.f39852i = fileName;
    }

    /* renamed from: J */
    public void m44792J(int from) {
        this.f39851h = from;
    }

    /* renamed from: L */
    public void m44794L(final Activity activity, int requestCode, int resultCode, Intent resultData) {
        if (requestCode == 2001 && resultCode == -1) {
            if (resultData == null) {
                m44789G(2);
                C6518a.m23606k(C8104e.m30969l().m30979m(), "请允许屏幕录制").m23623s();
            } else {
                if (!C33328b.m135101a(activity)) {
                    new AlertDialog.Builder(activity).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.course.screenRecorder.c
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i11) {
                            Activity activity2 = activity;
                            activity2.startActivity(C33328b.m135102b(activity2));
                        }
                    }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
                    return;
                }
                if (this.f39851h == C10883e.f36872o0) {
                    m44798P();
                } else {
                    m44799Q();
                }
                C11622f.m44825i().m44840t(resultCode, resultData);
            }
        }
    }

    /* renamed from: M */
    public void m44795M(int showFloatWindow) {
        this.f39850g = showFloatWindow;
        m44802T();
    }

    /* renamed from: N */
    public void m44796N(String uniqueId) {
        this.f39848e = uniqueId;
    }

    /* renamed from: O */
    public void m44797O(WebClient webClient) {
        this.f39849f = webClient;
    }

    /* renamed from: T */
    public final void m44802T() {
        ScreenCaptureFloatWindow screenCaptureFloatWindow = this.f39844a;
        if (screenCaptureFloatWindow != null) {
            if (this.f39850g == 0) {
                screenCaptureFloatWindow.m44732f();
            } else {
                screenCaptureFloatWindow.m44737k();
            }
        }
        ScreenCaptureFloat4FeedbackWindow screenCaptureFloat4FeedbackWindow = this.f39845b;
        if (screenCaptureFloat4FeedbackWindow != null) {
            if (this.f39850g == 0) {
                screenCaptureFloat4FeedbackWindow.m44719f();
            } else {
                screenCaptureFloat4FeedbackWindow.m44724k();
            }
        }
    }

    /* renamed from: W */
    public void m44805W(String videoPath, String conver) {
        File file = new File(videoPath);
        CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
        cloudUploadConfig.putRequestParams("srcAsHd", "1");
        C10807b.m41066p().m41068B(Uri.fromFile(file), cloudUploadConfig, new o(conver, file));
    }

    /* renamed from: t */
    public final void m44807t(Activity context, String filePath) {
        C10365p.m39542b(context, 119, new e(context, filePath));
    }

    /* renamed from: u */
    public void m44808u() {
        ScreenCaptureFloatWindow screenCaptureFloatWindow = this.f39844a;
        if (screenCaptureFloatWindow != null) {
            screenCaptureFloatWindow.m44736j();
            this.f39844a = null;
            C8104e.m30969l().m30988v(this.f39853j);
        }
        ScreenCaptureFloat4FeedbackWindow screenCaptureFloat4FeedbackWindow = this.f39845b;
        if (screenCaptureFloat4FeedbackWindow != null) {
            screenCaptureFloat4FeedbackWindow.m44723j();
            this.f39845b = null;
            C8104e.m30969l().m30988v(this.f39853j);
        }
        if (this.f39854k != null) {
            C11622f.m44825i().m44839s(this.f39854k);
        }
        C11622f.m44825i().m44829g();
        f39843l = null;
    }

    /* renamed from: x */
    public String m44811x() {
        return this.f39852i;
    }

    /* renamed from: y */
    public int m44812y() {
        return this.f39851h;
    }

    /* renamed from: C */
    public Bitmap m44785C(String videoPath) throws IOException {
        if (!TextUtils.isEmpty(videoPath) && !new File(videoPath).exists()) {
            return MediaMetadata.getVideoFrameAtTime(this.f39846c, Uri.parse(videoPath));
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(videoPath);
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

    /* renamed from: E */
    public void m44787E() {
        if (C11622f.m44825i().m44832k()) {
            if (C11622f.m44825i().m44831j()) {
                m44800R();
            } else {
                m44790H();
            }
        }
    }

    /* renamed from: K */
    public void m44793K(String funConfig) {
        if (C33960f.m137137m(funConfig)) {
            this.f39847d = (FunConfig) C0133a.m637b(funConfig, FunConfig.class);
        }
    }

    /* renamed from: P */
    public final void m44798P() {
        C8104e.m30969l().m30971d(this.f39853j);
        if (this.f39845b == null) {
            ScreenCaptureFloat4FeedbackWindow screenCaptureFloat4FeedbackWindow = new ScreenCaptureFloat4FeedbackWindow(this.f39846c);
            this.f39845b = screenCaptureFloat4FeedbackWindow;
            screenCaptureFloat4FeedbackWindow.setup(true);
        }
        this.f39845b.setOnClickListener(new h());
        m44802T();
    }

    /* renamed from: Q */
    public final void m44799Q() {
        C8104e.m30969l().m30971d(this.f39853j);
        if (this.f39844a == null) {
            ScreenCaptureFloatWindow screenCaptureFloatWindow = new ScreenCaptureFloatWindow(this.f39846c);
            this.f39844a = screenCaptureFloatWindow;
            screenCaptureFloatWindow.setup(true);
        }
        this.f39844a.setOnClickListener(new g());
        m44802T();
    }

    /* renamed from: R */
    public final void m44800R() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null && !C26119y.m106919e0(activityM30980n)) {
            new DialogC8106g(activityM30980n).m31017B("结束录制?").m31028M("结束", new b(activityM30980n)).m31023H(EditorForHtmlFragment.f41743O1, new a()).show();
        }
    }

    /* renamed from: S */
    public final void m44801S(String videoPath) {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null && !C26119y.m106919e0(activityM30980n)) {
            new DialogC8106g(activityM30980n).m31017B("是否保存速课至云盘?").m31028M("保存", new d(activityM30980n, videoPath)).m31023H(EditorForHtmlFragment.f41743O1, new c(activityM30980n)).show();
        }
    }

    /* renamed from: U */
    public void m44803U(final FragmentActivity activity) {
        String pptName;
        this.f39846c = activity.getApplicationContext();
        if (!C11622f.m44826l()) {
            m44789G(2);
            C6518a.m23606k(C8104e.m30969l().m30979m(), "系统版本太低,暂不支持").m23623s();
            return;
        }
        if (C11622f.m44825i().m44831j()) {
            m44789G(2);
            C6518a.m23606k(C8104e.m30969l().m30979m(), "有录制正在进行").m23623s();
            return;
        }
        if (!C33328b.m135101a(activity)) {
            new AlertDialog.Builder(activity).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.course.screenRecorder.d
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    FragmentActivity fragmentActivity = activity;
                    fragmentActivity.startActivity(C33328b.m135102b(fragmentActivity));
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
            return;
        }
        C11617a.m44759d(activity);
        if (this.f39851h == C10883e.f36872o0) {
            C11622f.m44825i().m44838r(activity, this.f39852i, 2001);
        } else {
            C11622f c11622fM44825i = C11622f.m44825i();
            FunConfig funConfig = this.f39847d;
            if (funConfig == null) {
                pptName = "";
            } else {
                pptName = funConfig.getPptName();
            }
            c11622fM44825i.m44838r(activity, pptName, 2001);
        }
        C11622f.m44825i().m44827e(this.f39854k);
    }

    /* renamed from: V */
    public void m44804V(String videoPath) {
        if (C26117w.m106867s(videoPath)) {
            m44808u();
        } else {
            C40496a.m164886b().mo31222a(new l(videoPath)).mo31205b(new k(videoPath));
        }
    }

    /* renamed from: X */
    public void m44806X(Activity activity, String uniqueId, CloudDiskFile1 folder, CloudDiskFile1 rootFolder, String filePath) {
        if (C26117w.m106867s(filePath)) {
            C6518a.m23606k(activity, "录屏文件不存在").m23623s();
            return;
        }
        File file = new File(filePath);
        if (file.isFile()) {
            C10400s.m39658n(activity).m39687z(activity, Uri.fromFile(file), folder, rootFolder, new f(file, activity, uniqueId, folder, rootFolder));
        } else {
            C6518a.m23606k(activity, "录音文件不存在").m23623s();
        }
    }

    /* renamed from: v */
    public final void m44809v(Activity activity, String uniqueId, File file, CloudDiskFile1 folder, CloudDiskFile1 rootFolder) throws InterruptedException {
        C12267f.m47335l().m47340C(activity, C12267f.m47334j());
        C12267f.m47335l().m47348K(activity, uniqueId, folder);
    }

    /* renamed from: w */
    public void m44810w(String videoPath) {
        C40496a.m164886b().mo31222a(new n(videoPath)).mo31205b(new m(videoPath));
    }
}
