package com.chaoxing.mobile.chat.util;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22803x0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26099e;
import com.fanzhou.util.C26108n;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.analytics.process.InterfaceC30862a;
import de.C32518b;
import de.C32535s;
import eg.InterfaceC32814d;
import hk.C33662k;
import hk.C33665n;
import hk.C33666o;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import p1063wv.C41243d;
import p878q9.C39258a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import tg.C40292k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LogcatUtils {

    /* renamed from: d */
    public static final String f33423d = "LogcatUtils";

    /* renamed from: e */
    public static final String f33424e = "PUSH_ALL";

    /* renamed from: f */
    public static final String f33425f = "PUSH_LOG_AGORA";

    /* renamed from: g */
    public static final String f33426g = "PUSH_LOG_RONGKE";

    /* renamed from: h */
    public static final String f33427h = "PUSH_LOG_IM";

    /* renamed from: i */
    public static final String f33428i = "1";

    /* renamed from: j */
    public static final String f33429j = "2";

    /* renamed from: k */
    public static final String f33430k = "3";

    /* renamed from: l */
    public static final String f33431l = "5";

    /* renamed from: m */
    public static LogcatUtils f33432m = null;

    /* renamed from: n */
    public static boolean f33433n = false;

    /* renamed from: o */
    public static boolean f33434o = true;

    /* renamed from: a */
    public List<InterfaceC10001c> f33435a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b */
    public final Handler f33436b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public ConcurrentHashMap<SdkType, C10000b> f33437c = new ConcurrentHashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.LogcatUtils$a */
    public class C9999a implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ C10000b f33439a;

        /* renamed from: b */
        public final /* synthetic */ String f33440b;

        /* renamed from: c */
        public final /* synthetic */ File f33441c;

        public C9999a(final C10000b val$pushConfig, final String val$path, final File val$file) {
            this.f33439a = val$pushConfig;
            this.f33440b = val$path;
            this.f33441c = val$file;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            if (result != null) {
                int status = result.getStatus();
                if (status == 1) {
                    C6335d.m22919d().m23008u().mo22909i(LogcatUtils.f33423d, "uploadLog2Cloud.success..");
                    LogcatUtils.this.m38140x(this.f33439a, (CloudDiskFile1) result.getData(), this.f33440b);
                } else {
                    C6335d.m22919d().m23008u().mo22907e(LogcatUtils.f33423d, status + " = uploadLog2Cloud = " + result.getMessage());
                    if (LogcatUtils.this.f33435a != null) {
                        Iterator it = LogcatUtils.this.f33435a.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC10001c) it.next()).mo38143a(status, result.getMessage());
                        }
                    }
                    LogcatUtils.this.m38138v();
                }
            }
            C26099e.m106604b(this.f33441c);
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
    /* renamed from: com.chaoxing.mobile.chat.util.LogcatUtils$b */
    public static class C10000b {

        /* renamed from: a */
        public String f33443a;

        /* renamed from: b */
        public boolean f33444b;

        /* renamed from: c */
        public boolean f33445c;

        /* renamed from: d */
        public int f33446d;

        /* renamed from: e */
        public boolean f33447e;

        /* renamed from: f */
        public boolean f33448f;

        /* renamed from: g */
        public long f33449g;

        /* renamed from: h */
        public long f33450h;

        /* renamed from: i */
        public String f33451i;

        /* renamed from: j */
        public String f33452j;

        /* renamed from: k */
        public boolean f33453k;

        /* renamed from: l */
        public boolean f33454l;

        public C10000b() {
            this.f33446d = -1;
        }

        public String toString() {
            return "Config{sdkType=" + this.f33446d + ", im=" + this.f33445c + ", lesson=" + this.f33448f + ", startTime=" + this.f33449g + '}';
        }

        public /* synthetic */ C10000b(C9999a c9999a) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.LogcatUtils$c */
    public interface InterfaceC10001c {
        /* renamed from: a */
        void mo38143a(int code, String msg);

        /* renamed from: b */
        void mo38144b();

        void onSuccess(String path);
    }

    /* renamed from: F */
    public final synchronized LiveData<String> m38125F(@NonNull final C10000b config) {
        try {
            final MutableLiveData mutableLiveData = new MutableLiveData();
            List<InterfaceC10001c> list = this.f33435a;
            if (list != null) {
                Iterator<InterfaceC10001c> it = list.iterator();
                while (it.hasNext()) {
                    it.next().mo38144b();
                }
            }
            if (f33433n) {
                return mutableLiveData;
            }
            f33433n = true;
            C6335d.m22919d().m23008u().mo22909i(f33423d, "zipLogcat..." + config.f33449g);
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.util.s
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return LogcatUtils.m38110a(this.f33562a, config, mutableLiveData);
                }
            }).execute();
            return mutableLiveData;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SdkType {
        NONE(-2),
        ALL(-1),
        AGORA(0),
        RONGKE(1),
        IM(2);

        public int code;

        public static SdkType getFrom(int code) {
            return code != -2 ? code != -1 ? code != 0 ? code != 1 ? code != 2 ? NONE : IM : RONGKE : AGORA : ALL : NONE;
        }

        SdkType(int code) {
            this.code = code;
        }
    }

    /* renamed from: t */
    public static LogcatUtils m38119t() {
        if (f33432m == null) {
            synchronized (LogcatUtils.class) {
                try {
                    if (f33432m == null) {
                        f33432m = new LogcatUtils();
                    }
                } finally {
                }
            }
        }
        return f33432m;
    }

    /* renamed from: C */
    public void m38122C(long start, long end, String description, boolean isWithSqliteData) {
        m38128k("", SdkType.IM, true, true, false, false, start, end, description, "5", isWithSqliteData, false);
    }

    /* renamed from: j */
    public void m38127j(SdkType sdkType, C10000b config) {
        if (config != null) {
            C6335d.m22919d().m23008u().mo22909i(f33423d, "addPushTask..." + sdkType);
            this.f33437c.put(sdkType, config);
        }
    }

    /* renamed from: k */
    public void m38128k(String feedBackIdStr, SdkType sdkType, boolean fromUser, boolean im2, boolean lesson, boolean curriculum, long startTime, long endTime, String description, String reportType, boolean isUploadContactSqlData, boolean isUploadNoticeSqlData) {
        C10000b c10000b = new C10000b(null);
        c10000b.f33443a = feedBackIdStr;
        c10000b.f33446d = sdkType.code;
        c10000b.f33444b = fromUser;
        c10000b.f33445c = im2;
        c10000b.f33448f = lesson;
        c10000b.f33447e = curriculum;
        c10000b.f33449g = startTime;
        c10000b.f33450h = endTime;
        c10000b.f33451i = description;
        c10000b.f33452j = reportType;
        c10000b.f33453k = isUploadContactSqlData;
        c10000b.f33454l = isUploadNoticeSqlData;
        m38127j(sdkType, c10000b);
        m38130m(sdkType, c10000b);
        m38138v();
    }

    /* renamed from: l */
    public void m38129l(String feedBackIdStr, SdkType sdkType, boolean fromUser, boolean im2, boolean lesson, boolean curriculum, long startTime, long endTime, String description, String reportType, boolean isUploadContactSqlData, boolean isUploadNoticeSqlData) {
        C10000b c10000b = new C10000b(null);
        c10000b.f33443a = feedBackIdStr;
        c10000b.f33446d = sdkType.code;
        c10000b.f33444b = fromUser;
        c10000b.f33445c = im2;
        c10000b.f33448f = lesson;
        c10000b.f33447e = curriculum;
        c10000b.f33449g = startTime;
        c10000b.f33450h = endTime;
        c10000b.f33451i = description;
        c10000b.f33452j = reportType;
        c10000b.f33453k = isUploadContactSqlData;
        c10000b.f33454l = isUploadNoticeSqlData;
        m38130m(sdkType, c10000b);
    }

    /* renamed from: o */
    public void m38132o(InterfaceC10001c onlineListener) {
        this.f33435a.add(onlineListener);
    }

    /* renamed from: p */
    public final void m38133p(File sourceDb, File targetDb) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(sourceDb);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(targetDb);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i11 = fileInputStream.read(bArr);
                    if (i11 <= 0) {
                        fileOutputStream.flush();
                        C6335d.m22919d().m23008u().mo22905d(f33423d, "Database copied from " + sourceDb.getPath() + " to " + targetDb.getPath());
                        fileOutputStream.close();
                        fileInputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i11);
                }
            } finally {
            }
        } catch (Throwable th2) {
            try {
                fileInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: r */
    public void m38135r(String zipPath, String password) throws Throwable {
        SQLiteDatabase sQLiteDatabaseOpenDatabase;
        File file;
        File file2;
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            try {
                sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(C6759c.m24570a().getDatabasePath(C40292k.f146771a).getPath(), null, 1);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e11) {
            e = e11;
            sQLiteDatabaseOpenDatabase = null;
            file2 = null;
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabaseOpenDatabase = null;
            file = null;
        }
        try {
            File file3 = new File(C39258a.m159704f(C6759c.m24570a()).getDirectory(), "db_export");
            if (!file3.exists()) {
                file3.mkdirs();
            }
            file2 = new File(file3, "notice_tables_" + System.currentTimeMillis() + InterfaceC30862a.f118723d);
            try {
                sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file2, (SQLiteDatabase.CursorFactory) null);
                String[] strArr = {C6759c.m24570a().getDatabasePath(C40292k.f146771a).getPath()};
                if (C0264s.m968a(sQLiteDatabaseOpenOrCreateDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, "ATTACH DATABASE ? AS source", strArr);
                } else {
                    sQLiteDatabaseOpenOrCreateDatabase.execSQL("ATTACH DATABASE ? AS source", strArr);
                }
                m38136s(sQLiteDatabaseOpenOrCreateDatabase, C33666o.f128696d);
                m38136s(sQLiteDatabaseOpenOrCreateDatabase, C33662k.f128567d);
                m38136s(sQLiteDatabaseOpenOrCreateDatabase, C33665n.f128644d);
                if (C0264s.m968a(sQLiteDatabaseOpenOrCreateDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, "DETACH DATABASE source");
                } else {
                    sQLiteDatabaseOpenOrCreateDatabase.execSQL("DETACH DATABASE source");
                }
                C22803x0.m91566l(file2.getPath(), zipPath, password);
                C6335d.m22919d().m23008u().mo22909i(f33423d, "zip notice tables finish: " + zipPath);
                if (sQLiteDatabaseOpenOrCreateDatabase != null) {
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
                if (sQLiteDatabaseOpenDatabase != null) {
                    sQLiteDatabaseOpenDatabase.close();
                }
                if (file2.exists()) {
                    C26099e.m106604b(file2);
                }
            } catch (Exception e12) {
                e = e12;
                C6335d.m22919d().m23008u().mo22908e(f33423d, "Export notice tables failed", e);
                if (sQLiteDatabaseOpenOrCreateDatabase != null) {
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
                if (sQLiteDatabaseOpenDatabase != null) {
                    sQLiteDatabaseOpenDatabase.close();
                }
                if (file2 == null || !file2.exists()) {
                    return;
                }
                C26099e.m106604b(file2);
            }
        } catch (Exception e13) {
            e = e13;
            file2 = null;
        } catch (Throwable th4) {
            th = th4;
            file = null;
            if (0 != 0) {
                sQLiteDatabaseOpenOrCreateDatabase.close();
            }
            if (sQLiteDatabaseOpenDatabase != null) {
                sQLiteDatabaseOpenDatabase.close();
            }
            if (file != null && file.exists()) {
                C26099e.m106604b(file);
            }
            throw th;
        }
    }

    /* renamed from: s */
    public final void m38136s(SQLiteDatabase exportDb, String tableName) {
        Cursor cursor = null;
        try {
            try {
                String[] strArr = {tableName};
                Cursor cursorRawQuery = !C0264s.m968a(exportDb) ? exportDb.rawQuery("SELECT sql FROM source.sqlite_master WHERE type='table' AND name=?", strArr) : NBSSQLiteInstrumentation.rawQuery(exportDb, "SELECT sql FROM source.sqlite_master WHERE type='table' AND name=?", strArr);
                if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                    C6335d.m22919d().m23008u().mo22911w(f33423d, "Table not found: " + tableName);
                } else {
                    String string = cursorRawQuery.getString(0);
                    if (C0264s.m968a(exportDb)) {
                        NBSSQLiteInstrumentation.execSQL(exportDb, string);
                    } else {
                        exportDb.execSQL(string);
                    }
                    cursorRawQuery.close();
                    String str = "INSERT INTO " + tableName + " SELECT * FROM source." + tableName;
                    if (C0264s.m968a(exportDb)) {
                        NBSSQLiteInstrumentation.execSQL(exportDb, str);
                    } else {
                        exportDb.execSQL(str);
                    }
                    C6335d.m22919d().m23008u().mo22909i(f33423d, "Exported table: " + tableName);
                }
                if (cursorRawQuery == null || cursorRawQuery.isClosed()) {
                    return;
                }
                cursorRawQuery.close();
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(f33423d, "Export table failed: " + tableName, e11);
                if (0 == 0 || cursor.isClosed()) {
                    return;
                }
                cursor.close();
            }
        } catch (Throwable th2) {
            if (0 != 0 && !cursor.isClosed()) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* renamed from: u */
    public void m38137u() {
        m38131n(f33424e);
        m38131n(f33425f);
        m38131n(f33426g);
        m38131n(f33427h);
        m38138v();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006c -> B:21:0x008f). Please report as a decompilation issue!!! */
    /* renamed from: v */
    public final void m38138v() {
        if (f33433n || this.f33437c.isEmpty()) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f33423d, "loop = " + this.f33437c.size());
        try {
            final C10000b c10000b = (C10000b) new ArrayList(this.f33437c.values()).remove(0);
            this.f33437c.remove(SdkType.getFrom(c10000b.f33446d));
            try {
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    this.f33436b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.util.x
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f33576a.m38141y(c10000b);
                        }
                    });
                } else {
                    m38141y(c10000b);
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(f33423d, "loop error", e11);
            }
        } catch (Exception e12) {
            C6335d.m22919d().m23008u().mo22908e(f33423d, "loop error ", e12);
            f33433n = false;
            m38138v();
        }
    }

    /* renamed from: w */
    public void m38139w() {
        m38128k("", SdkType.IM, false, true, false, false, System.currentTimeMillis(), 0L, "", "2", false, false);
    }

    /* renamed from: x */
    public final void m38140x(final C10000b config, CloudDiskFile1 cloudDiskFile1, final String path) {
        if (cloudDiskFile1 == null) {
            List<InterfaceC10001c> list = this.f33435a;
            if (list != null) {
                Iterator<InterfaceC10001c> it = list.iterator();
                while (it.hasNext()) {
                    it.next().mo38143a(-1, "pushLog cloudDiskFile1 is null");
                }
            }
            m38138v();
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f33423d, config.f33446d + " = pushLog  = " + cloudDiskFile1.getObjectId());
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133455H(AccountManager.m97946E().m97969F().getPuid(), "6.7.5", 1, cloudDiskFile1.getObjectId(), Build.VERSION.RELEASE, Build.MODEL, config.f33443a, config.f33451i, config.f33452j).observeForever(new Observer() { // from class: com.chaoxing.mobile.chat.util.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                LogcatUtils.m38114e(this.f33573a, path, config, (C32518b) obj);
            }
        });
    }

    /* renamed from: z */
    public void m38142z(InterfaceC10001c onlineListener) {
        this.f33435a.remove(onlineListener);
    }

    /* renamed from: a */
    public static /* synthetic */ String m38110a(LogcatUtils logcatUtils, C10000b c10000b, MutableLiveData mutableLiveData) throws Throwable {
        String strM91566l;
        File databasePath;
        logcatUtils.getClass();
        File file = new File(C39258a.m159704f(C6759c.m24570a()).getDirectory(), "log");
        try {
            if (!c10000b.f33444b && f33434o) {
                f33434o = false;
                Thread.sleep(5000L);
            }
            for (File file2 : file.listFiles()) {
                if (file2 != null && file2.getName() != null && file2.getName().contains("feedback") && file2.getName().contains(".zip")) {
                    C26099e.m106604b(file2);
                    C6335d.m22919d().m23008u().mo22905d(f33423d, "delete zipCache = " + file2.getName());
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f33423d, "deleteZipCache..e = ", e11);
        }
        String str = file.getPath() + File.separator + "feedback_" + AccountManager.m97946E().m97969F().getPuid() + "_" + DateUtils.getNowDataFormat("MMdd-HHmmss") + ".zip";
        try {
            long j11 = c10000b.f33449g;
            if (j11 > 0) {
                long jCurrentTimeMillis = c10000b.f33450h;
                if (jCurrentTimeMillis == 0 || jCurrentTimeMillis < j11) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                Iterator<File> it = C6335d.m22918c(c10000b.f33449g, jCurrentTimeMillis).iterator();
                strM91566l = "";
                while (it.hasNext()) {
                    strM91566l = C22803x0.m91566l(it.next().getPath(), str, "");
                }
            } else {
                strM91566l = C22803x0.m91566l(file.getPath(), str, "");
            }
            C6335d.m22919d().m23008u().mo22909i(f33423d, "cache/log finish");
            C22803x0.m91566l(C39258a.m159707i(C6759c.m24570a(), CrashHianalyticsData.EVENT_ID_CRASH, new String[0]).getDirectory().getPath(), str, "");
            C6335d.m22919d().m23008u().mo22909i(f33423d, "files/crash finish");
            C22803x0.m91566l(C39258a.m159707i(C6759c.m24570a(), "log/crash", new String[0]).getDirectory().getPath(), str, "");
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(!TextUtils.isEmpty(strM91566l));
            sb2.append("; zip  fileLogcat");
            abstractC6346oM23008u.mo22909i(f33423d, sb2.toString());
            if (c10000b.f33445c) {
                C22803x0.m91566l(new File(C39258a.m159704f(C6759c.m24570a()).getDirectory().getParent(), "cx-dev#cxstudy/core_log").getPath(), str, "");
                C6335d.m22919d().m23008u().mo22909i(f33423d, "core_log finish");
            }
            SdkType from = SdkType.getFrom(c10000b.f33446d);
            SdkType sdkType = SdkType.ALL;
            if (from == sdkType || from == SdkType.AGORA || (from == SdkType.IM && c10000b.f33448f)) {
                logcatUtils.m38124E(str, "");
            }
            if (from == sdkType || from == SdkType.RONGKE || (from == SdkType.IM && c10000b.f33448f)) {
                logcatUtils.m38126G(str, "");
            }
            if (c10000b.f33447e) {
                C22803x0.m91566l(new File(C6759c.m24570a().getFilesDir(), "schedule").getPath(), str, "");
                AbstractC6346o abstractC6346oM23008u2 = C6335d.m22919d().m23008u();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(!TextUtils.isEmpty(strM91566l));
                sb3.append("; zip  schedule");
                abstractC6346oM23008u2.mo22909i(f33423d, sb3.toString());
            }
            if (c10000b.f33453k && (databasePath = C6759c.m24570a().getDatabasePath(C40292k.f146774d)) != null && databasePath.exists()) {
                File file3 = new File(C39258a.m159704f(C6759c.m24570a()).getDirectory(), "db_export");
                if (!file3.exists()) {
                    file3.mkdirs();
                }
                File file4 = new File(file3, "chaoxing_contact_" + System.currentTimeMillis() + InterfaceC30862a.f118723d);
                logcatUtils.m38133p(databasePath, file4);
                C22803x0.m91566l(file4.getPath(), str, "");
                C6335d.m22919d().m23008u().mo22909i(f33423d, "zip contact.db finish");
                C26099e.m106604b(file4);
            }
            if (c10000b.f33454l) {
                logcatUtils.m38135r(str, "");
            }
        } catch (Exception e12) {
            C6335d.m22919d().m23008u().mo22908e(f33423d, "zipDump..e = ", e12);
        }
        f33433n = false;
        mutableLiveData.postValue(str);
        return str;
    }

    /* renamed from: c */
    public static /* synthetic */ void m38112c(LogcatUtils logcatUtils, C10000b c10000b, String str) {
        logcatUtils.getClass();
        logcatUtils.m38120A(SdkType.getFrom(c10000b.f33446d), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static /* synthetic */ void m38114e(LogcatUtils logcatUtils, String str, C10000b c10000b, C32518b c32518b) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        logcatUtils.getClass();
        if (c32518b.m132376g()) {
            if (((TData) c32518b.f125855c).getResult() == 1) {
                C6335d.m22919d().m23008u().mo22909i(f33423d, "pushLog.success..");
                List<InterfaceC10001c> list = logcatUtils.f33435a;
                if (list != null) {
                    Iterator<InterfaceC10001c> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onSuccess(str);
                    }
                }
            } else {
                C6335d.m22919d().m23008u().mo22907e(f33423d, "pushLog = " + ((TData) c32518b.f125855c).getErrorMsg());
                List<InterfaceC10001c> list2 = logcatUtils.f33435a;
                if (list2 != null) {
                    Iterator<InterfaceC10001c> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        it2.next().mo38143a(-2, ((TData) c32518b.f125855c).getErrorMsg());
                    }
                }
            }
            logcatUtils.m38134q(SdkType.getFrom(c10000b.f33446d));
            logcatUtils.m38138v();
            return;
        }
        if (c32518b.m132373d()) {
            C6335d.m22919d().m23008u().mo22909i(f33423d, "pushLog.isError..");
            List<InterfaceC10001c> list3 = logcatUtils.f33435a;
            if (list3 != null) {
                Iterator<InterfaceC10001c> it3 = list3.iterator();
                while (it3.hasNext()) {
                    it3.next().mo38143a(-3, c32518b.f125856d.getMessage());
                }
            }
            logcatUtils.m38138v();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static /* synthetic */ void m38115f(LogcatUtils logcatUtils, String str, File file, SdkType sdkType, C32518b c32518b) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        logcatUtils.getClass();
        if (c32518b.m132376g()) {
            if (((TData) c32518b.f125855c).getResult() == 1) {
                C6335d.m22919d().m23008u().mo22909i(f33423d, "uploadLog.success..");
                List<InterfaceC10001c> list = logcatUtils.f33435a;
                if (list != null) {
                    Iterator<InterfaceC10001c> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onSuccess(str);
                    }
                }
            } else {
                C6335d.m22919d().m23008u().mo22907e(f33423d, "uploadLog = " + ((TData) c32518b.f125855c).getErrorMsg());
                List<InterfaceC10001c> list2 = logcatUtils.f33435a;
                if (list2 != null) {
                    Iterator<InterfaceC10001c> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        it2.next().mo38143a(-2, ((TData) c32518b.f125855c).getErrorMsg());
                    }
                }
            }
            C26099e.m106604b(file);
            logcatUtils.m38134q(sdkType);
            logcatUtils.m38138v();
            return;
        }
        if (c32518b.m132373d()) {
            C6335d.m22919d().m23008u().mo22909i(f33423d, "uploadLog.isError..");
            C26099e.m106604b(file);
            List<InterfaceC10001c> list3 = logcatUtils.f33435a;
            if (list3 != null) {
                Iterator<InterfaceC10001c> it3 = list3.iterator();
                while (it3.hasNext()) {
                    it3.next().mo38143a(-3, c32518b.f125856d.getMessage());
                }
            }
            logcatUtils.m38138v();
        }
    }

    /* renamed from: A */
    public void m38120A(final SdkType sdkType, final String path) {
        if (TextUtils.isEmpty(path)) {
            List<InterfaceC10001c> list = this.f33435a;
            if (list != null) {
                Iterator<InterfaceC10001c> it = list.iterator();
                while (it.hasNext()) {
                    it.next().mo38143a(-1, "path is null");
                }
            }
            m38138v();
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f33423d, sdkType + " = uploadLog  = " + path);
        final File file = new File(path);
        ((InterfaceC32814d) C32535s.m132434f(InterfaceC32814d.f126481c).m160426g(InterfaceC32814d.class)).m133480t(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("files", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file)).addFormDataPart(C10256w.f34819A, String.valueOf(C26108n.f100227a)).addFormDataPart("type", "5").addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid()).build()).observeForever(new Observer() { // from class: com.chaoxing.mobile.chat.util.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                LogcatUtils.m38115f(this.f33565a, path, file, sdkType, (C32518b) obj);
            }
        });
    }

    /* renamed from: B */
    public final void m38121B(C10000b pushConfig, String path) {
        C6335d.m22919d().m23008u().mo22909i(f33423d, "uploadLog2Cloud  = ");
        File file = new File(path);
        CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
        cloudUploadConfig.putRequestParams("srcAsHd", "1");
        C10807b.m41066p().m41068B(Uri.fromFile(file), cloudUploadConfig, new C9999a(pushConfig, path, file));
    }

    /* renamed from: D */
    public final void m38123D(final C10000b config) {
        C6335d.m22919d().m23008u().mo22909i(f33423d, "uploadLogcatAndIM..." + config);
        m38125F(config).observeForever(new Observer() { // from class: com.chaoxing.mobile.chat.util.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LogcatUtils.m38112c(this.f33571a, config, (String) obj);
            }
        });
    }

    /* renamed from: E */
    public final void m38124E(String zipPath, String password) {
        File directory = C39258a.m159707i(C6759c.m24570a(), "classroom/agora", new String[0]).getDirectory();
        if (directory != null && directory.exists()) {
            C22803x0.m91566l(directory.getPath(), zipPath, password);
        }
    }

    /* renamed from: G */
    public final void m38126G(String zipPath, String password) {
        File directory = C39258a.m159707i(C6759c.m24570a(), "rkSdkLog", new String[0]).getDirectory();
        if (directory != null && directory.exists()) {
            C22803x0.m91566l(directory.getPath(), zipPath, password);
        }
    }

    /* renamed from: m */
    public final void m38130m(SdkType sdkType, C10000b config) {
        C6335d.m22919d().m23008u().mo22909i(f33423d, "addSP = " + sdkType);
        Context contextM24570a = C6759c.m24570a();
        if (sdkType == SdkType.ALL) {
            C22775j0.m91371j(contextM24570a, f33424e, C41243d.m166798a().m107913D(config));
            return;
        }
        if (sdkType == SdkType.AGORA) {
            C22775j0.m91371j(contextM24570a, f33425f, C41243d.m166798a().m107913D(config));
        } else if (sdkType == SdkType.RONGKE) {
            C22775j0.m91371j(contextM24570a, f33426g, C41243d.m166798a().m107913D(config));
        } else if (sdkType == SdkType.IM) {
            C22775j0.m91371j(contextM24570a, f33427h, C41243d.m166798a().m107913D(config));
        }
    }

    /* renamed from: n */
    public final void m38131n(String key) {
        String strM91367f = C22775j0.m91367f(C6759c.m24570a(), key, "");
        if (!TextUtils.isEmpty(strM91367f)) {
            try {
                C10000b c10000b = (C10000b) C41243d.m166798a().m107935r(strM91367f, C10000b.class);
                m38127j(SdkType.getFrom(c10000b.f33446d), c10000b);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22903b(f33423d, "addSPTask error ", e11);
            }
        }
    }

    /* renamed from: q */
    public final void m38134q(SdkType sdkType) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C6335d.m22919d().m23008u().mo22909i(f33423d, "deleteSP = " + sdkType);
        Context contextM24570a = C6759c.m24570a();
        if (sdkType == SdkType.ALL) {
            C22775j0.m91372k(contextM24570a, f33424e);
        } else if (sdkType == SdkType.AGORA) {
            C22775j0.m91372k(contextM24570a, f33425f);
        } else if (sdkType == SdkType.RONGKE) {
            C22775j0.m91372k(contextM24570a, f33426g);
        } else if (sdkType == SdkType.IM) {
            C22775j0.m91372k(contextM24570a, f33427h);
        }
        this.f33437c.remove(sdkType);
    }

    /* renamed from: y */
    public final void m38141y(@NonNull final C10000b config) {
        C6335d.m22919d().m23008u().mo22909i(f33423d, "pushLogcatAndIM..." + config);
        m38125F(config).observeForever(new Observer() { // from class: com.chaoxing.mobile.chat.util.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f33569a.m38121B(config, (String) obj);
            }
        });
    }
}
