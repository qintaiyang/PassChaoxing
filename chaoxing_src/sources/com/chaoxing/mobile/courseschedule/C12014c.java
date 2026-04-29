package com.chaoxing.mobile.courseschedule;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.bean.EditorUpdateResponse;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e;
import com.chaoxing.mobile.study.api.Data;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22801w0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26099e;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import p010a9.C0112b;
import p584ft.C33154n;
import p878q9.C39258a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.courseschedule.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12014c extends C10880b {

    /* renamed from: e */
    public static final String f41303e = "CourseScheduleManager";

    /* renamed from: f */
    public static C12014c f41304f = null;

    /* renamed from: g */
    public static final String f41305g = "SP_COURSE_SCHEDULE_VERSION";

    /* renamed from: h */
    public static final int f41306h = 0;

    /* renamed from: b */
    public Handler f41307b;

    /* renamed from: c */
    public File f41308c;

    /* renamed from: d */
    public int f41309d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.courseschedule.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C12014c.this.m46304e();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.courseschedule.c$b */
    public class b implements Observer<C32518b<Data<EditorUpdateResponse>>> {
        public b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data<EditorUpdateResponse>> apiResponse) {
            EditorUpdateResponse editorUpdateResponse;
            if (apiResponse.m132376g() && (editorUpdateResponse = (EditorUpdateResponse) apiResponse.f125855c.getData()) != null && editorUpdateResponse.getVersion() != 0) {
                boolean zIsFile = new File(C12014c.this.f41308c, "/schedule.html").isFile();
                int iM46306i = C12014c.this.m46306i();
                AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(!zIsFile);
                sb2.append(" = checkUpdate.getCurrentVersion. = ");
                sb2.append(iM46306i);
                abstractC6346oM23008u.mo22909i(C12014c.f41303e, sb2.toString());
                if (!zIsFile || iM46306i != editorUpdateResponse.getVersion()) {
                    C12014c.this.m46305h(editorUpdateResponse);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.courseschedule.c$c */
    public class c implements InterfaceC12047e {

        /* renamed from: a */
        public final /* synthetic */ String f41311a;

        /* renamed from: b */
        public final /* synthetic */ EditorUpdateResponse f41312b;

        public c(final String val$taskId, final EditorUpdateResponse val$editorUpdateResponse) {
            this.f41311a = val$taskId;
            this.f41312b = val$editorUpdateResponse;
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: e */
        public void mo737e(String filepath, String id2) {
            if (TextUtils.equals(id2, this.f41311a)) {
                C12014c.this.m46301o(new File(filepath), this.f41312b);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: a */
        public void mo733a(String id2) {
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: b */
        public void mo734b(String id2) {
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: c */
        public void mo735c(String id2) {
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: f */
        public void mo738f(String id2) {
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: d */
        public void mo736d(long finishedSize, long totalSize, int speed, String id2) {
        }
    }

    /* renamed from: l */
    public static C12014c m46298l(Context context) {
        if (f41304f == null) {
            f41304f = new C12014c(context.getApplicationContext());
        }
        return f41304f;
    }

    /* renamed from: n */
    private static boolean m46300n(String string) {
        return string.contains(C3734b.f7400h);
    }

    /* renamed from: q */
    private boolean m46302q(File tempDir) throws IOException {
        File file = new File(tempDir, "md5.txt");
        if (!file.isFile()) {
            return false;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
            }
            JSONObject jSONObject = new JSONObject(sb2.toString());
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str = (String) itKeys.next();
                String string = jSONObject.getString(str);
                File file2 = new File(tempDir, str);
                if (!file2.isFile() || !TextUtils.equals(string, C33154n.m134638c(file2))) {
                    return false;
                }
            }
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: i */
    public final int m46306i() {
        return C22775j0.m91364c(this.f36805a, f41305g, 0);
    }

    public C12014c(Context context) {
        super(context);
        this.f41307b = new Handler(Looper.getMainLooper());
        this.f41309d = 0;
        this.f41308c = new File(context.getFilesDir(), "schedule");
    }

    /* renamed from: f */
    public static void m46295f(Context context, String assetsFilePath, String targetFileFullPath) {
        try {
            C26099e.m106612j(targetFileFullPath, context.getAssets().open(assetsFilePath), null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g */
    public static void m46296g(Context context, String rootDirFullPath, String targetDirFullPath) throws IOException {
        try {
            for (String str : context.getAssets().list(rootDirFullPath)) {
                if (m46300n(str)) {
                    m46295f(context, rootDirFullPath + "/" + str, targetDirFullPath + "/" + str);
                } else {
                    String str2 = rootDirFullPath + "/" + str;
                    String str3 = targetDirFullPath + "/" + str;
                    new File(str3).mkdirs();
                    m46296g(context, str2, str3);
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: j */
    private int m46297j() {
        int iM46306i = m46306i();
        if (iM46306i < 0) {
            return 0;
        }
        return iM46306i;
    }

    /* renamed from: m */
    private File m46299m(String htmlFile) throws IOException {
        if (!C0112b.m561b()) {
            return null;
        }
        int i11 = this.f41309d;
        if (i11 == 2) {
            C26099e.m106604b(C39258a.m159707i(this.f36805a, "schedule", new String[0]).getDirectory());
            C22775j0.m91369h(this.f36805a, "sp_course_schedule_status", 0);
            return null;
        }
        if (i11 == 0) {
            int iM91364c = C22775j0.m91364c(this.f36805a, "sp_course_schedule_status", 0);
            if (iM91364c == 0 || iM91364c == 2) {
                return null;
            }
        } else {
            C22775j0.m91369h(this.f36805a, "sp_course_schedule_status", 1);
        }
        File directory = C39258a.m159707i(this.f36805a, "schedule", new String[0]).getDirectory();
        if (!directory.isDirectory()) {
            directory.mkdirs();
        }
        String[] list = directory.list();
        if (list == null || list.length == 0) {
            m46296g(this.f36805a, "schedule", directory.getPath());
        }
        return new File(directory, htmlFile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m46301o(File zipFile, EditorUpdateResponse editorUpdateResponse) {
        C6335d.m22919d().m23008u().mo22909i(f41303e, "onDownLoadFinished..");
        if (zipFile != null && zipFile.isFile()) {
            try {
                File file = new File(this.f36805a.getFilesDir(), "temp_" + this.f41308c.getName());
                C26099e.m106604b(file);
                file.mkdirs();
                String path = file.getPath();
                String str = File.separator;
                if (!path.endsWith(str)) {
                    path = path + str;
                }
                C22801w0.m91535b(zipFile, path);
                if (!m46302q(file)) {
                    C6335d.m22919d().m23008u().mo22909i(f41303e, "downLoad.finish.!verifyMd5File");
                    return;
                }
                C26099e.m106604b(this.f41308c);
                boolean zRenameTo = file.renameTo(this.f41308c);
                C6335d.m22919d().m23008u().mo22909i(f41303e, "onDownLoadFinished rename = " + zRenameTo);
                if (zRenameTo) {
                    m46308p(editorUpdateResponse.getVersion());
                    m46304e();
                    EventBus.getDefault().post(new C12015d());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                C6335d.m22919d().m23008u().mo22909i(f41303e, "onDownLoadFinished e = " + e11);
            }
        }
    }

    /* renamed from: d */
    public void m46303d(long delayedTime) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        this.f41307b.postDelayed(new a(), delayedTime);
    }

    /* renamed from: e */
    public void m46304e() {
        C6335d.m22919d().m23008u().mo22909i(f41303e, "checkUpdate..");
        ((InterfaceC12011b) C32535s.m132434f(InterfaceC12011b.f41301a).m160426g(InterfaceC12011b.class)).m46280d(AccountManager.m97946E().m97969F().getPuid(), m46297j() + "").observeForever(new b());
    }

    /* renamed from: h */
    public void m46305h(EditorUpdateResponse editorUpdateResponse) {
        C6335d.m22919d().m23008u().mo22909i(f41303e, "downLoad..");
        String downloadUrl = editorUpdateResponse.getDownloadUrl();
        String string = UUID.randomUUID().toString();
        C40307a.m163714h().mo63282a(string, downloadUrl, new File(this.f36805a.getFilesDir(), "temp/tempSchedule.zip"), new c(string, editorUpdateResponse));
    }

    /* renamed from: k */
    public String m46307k() throws IOException {
        File file;
        C6335d.m22919d().m23008u().mo22909i(f41303e, "getHtmlUrl..");
        File fileM46299m = m46299m("schedule.html");
        if (fileM46299m != null && fileM46299m.isFile()) {
            C6335d.m22919d().m23008u().mo22909i(f41303e, "getHtmlUrl..testFile = ");
            return Uri.fromFile(fileM46299m).toString();
        }
        if (!C0112b.m563d() && m46306i() > 0 && (file = this.f41308c) != null && file.exists()) {
            File file2 = new File(this.f41308c, "/schedule.html");
            if (file2.isFile()) {
                C6335d.m22919d().m23008u().mo22909i(f41303e, "getHtmlUrl..testFile file.getPath = ");
                return Uri.fromFile(file2).toString();
            }
            return "file:///android_asset/schedule/schedule.html";
        }
        return "file:///android_asset/schedule/schedule.html";
    }

    /* renamed from: p */
    public final void m46308p(int version) {
        C6335d.m22919d().m23008u().mo22909i(f41303e, "updateCurrentVersion = " + version);
        C22775j0.m91369h(this.f36805a, f41305g, version);
    }
}
