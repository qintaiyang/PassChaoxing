package com.efs.sdk.base.core.cache;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.office.utils.C20074a;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.config.remote.C25520b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p280a.C25488a;
import com.efs.sdk.base.core.p285d.C25526b;
import com.efs.sdk.base.core.p285d.C25530f;
import com.efs.sdk.base.core.util.C25535a;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.ProcessUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p693js.C35196j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CacheManager {

    /* renamed from: a */
    private boolean f97145a;

    /* renamed from: b */
    private boolean f97146b;

    /* renamed from: c */
    private C25512a f97147c;

    /* renamed from: d */
    private C25510a f97148d;

    /* renamed from: e */
    private List<File> f97149e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.cache.CacheManager$a */
    public static class C25510a implements Comparator<File> {
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(File file, File file2) {
            long jLastModified = file.lastModified() - file2.lastModified();
            if (jLastModified > 0) {
                return 1;
            }
            return jLastModified == 0 ? 0 : -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.cache.CacheManager$b */
    public static class C25511b {

        /* renamed from: a */
        private static final CacheManager f97150a = new CacheManager(0);
    }

    public /* synthetic */ CacheManager(byte b11) {
        this();
    }

    /* renamed from: a */
    private void m104281a() {
        String[] list;
        File fileM104375d = C25535a.m104375d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (!fileM104375d.exists() || !fileM104375d.isDirectory() || (list = fileM104375d.list()) == null || list.length <= 0) {
            return;
        }
        for (String str : list) {
            if (!ProcessUtil.isProcessExist(ControllerCenter.getGlobalEnvStruct().mAppContext, str)) {
                File file = new File(fileM104375d, str);
                List<File> listListFiles = FileUtil.listFiles(file);
                if (!listListFiles.isEmpty()) {
                    for (File file2 : listListFiles) {
                        if (m104283a(file2.getName())) {
                            m104282a(file2);
                        } else {
                            String name = file2.getName();
                            LogDto logDtoCreateLogDtoByName = (TextUtils.isEmpty(name) || !name.startsWith(Constants.LOG_TYPE_CODELOGPERF)) ? FileUtil.createLogDtoByName(name) : FileUtil.createCodeLogDtoByName(name);
                            if (logDtoCreateLogDtoByName == null) {
                                onChangeDtoError(file2);
                            } else {
                                InterfaceC25515d interfaceC25515dM104286a = this.f97147c.m104286a(logDtoCreateLogDtoByName.getLogProtocol());
                                if (interfaceC25515dM104286a == null) {
                                    onChangeDtoError(file2);
                                } else {
                                    interfaceC25515dM104286a.mo104290a(file2);
                                }
                            }
                        }
                    }
                }
                FileUtil.delete(file);
            }
        }
    }

    @Nullable
    public LogDto changeLogDto(File file) {
        try {
            if (!file.exists()) {
                return null;
            }
            if (m104283a(file.getName())) {
                m104282a(file);
                return null;
            }
            String name = file.getName();
            LogDto logDtoCreateLogDtoByName = (TextUtils.isEmpty(name) || !name.startsWith(Constants.LOG_TYPE_CODELOGPERF)) ? FileUtil.createLogDtoByName(name) : FileUtil.createCodeLogDtoByName(name);
            if (logDtoCreateLogDtoByName == null) {
                onChangeDtoError(file);
                return null;
            }
            InterfaceC25515d interfaceC25515dM104286a = this.f97147c.m104286a(logDtoCreateLogDtoByName.getLogProtocol());
            if (interfaceC25515dM104286a == null) {
                onChangeDtoError(file);
                return null;
            }
            if (interfaceC25515dM104286a.mo104292a(file, logDtoCreateLogDtoByName)) {
                return logDtoCreateLogDtoByName;
            }
            onChangeDtoError(file);
            return null;
        } catch (Throwable th2) {
            Log.m104369w("efs.cache", th2);
            onChangeDtoError(file);
            return null;
        }
    }

    private CacheManager() {
        this.f97145a = false;
        this.f97146b = true;
        this.f97147c = new C25512a();
        this.f97148d = new C25510a();
    }

    public void flushImmediately(byte b11, String str) {
        InterfaceC25515d interfaceC25515dM104286a = this.f97147c.m104286a(b11);
        if (interfaceC25515dM104286a == null) {
            return;
        }
        interfaceC25515dM104286a.mo104291a(str);
    }

    public List<File> getCodeLogList() {
        return this.f97149e;
    }

    public void put(LogDto logDto) {
        InterfaceC25515d interfaceC25515dM104286a;
        if (!"wa".equals(logDto.getLogType()) && !Constants.LOG_TYPE_CODELOGPERF.equals(logDto.getLogType()) && !HandlerC25513b.m104287a().f97152a) {
            if (!this.f97145a) {
                C25530f c25530f = C25530f.a.f97237a;
                int i11 = C25520b.m104308a().f97192d.mConfigVersion;
                if (c25530f.f97234b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                    c25530f.f97234b.send(c25530f.m104343a("disk_limit", i11));
                }
            }
            this.f97145a = true;
            return;
        }
        if (!Constants.LOG_TYPE_CODELOGPERF.equals(logDto.getLogType()) || HandlerC25513b.m104287a().f97153b) {
            if ((logDto.getLogBodyType() == 0 && (logDto.getData() == null || logDto.getData().length == 0)) || (interfaceC25515dM104286a = this.f97147c.m104286a(logDto.getLogProtocol())) == null) {
                return;
            }
            interfaceC25515dM104286a.mo104289a(logDto);
        }
    }

    /* renamed from: b */
    private void m104284b() {
        String[] list;
        LogDto logDtoCreateLogDtoByName;
        File fileM104376e = C25535a.m104376e(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (fileM104376e.exists() && fileM104376e.isDirectory() && (list = fileM104376e.list()) != null && list.length > 0) {
            for (String str : list) {
                if (!ProcessUtil.isProcessExist(ControllerCenter.getGlobalEnvStruct().mAppContext, str)) {
                    File file = new File(fileM104376e, str);
                    List<File> listListFiles = FileUtil.listFiles(file);
                    if (!listListFiles.isEmpty()) {
                        for (File file2 : listListFiles) {
                            if (m104283a(file2.getName())) {
                                m104282a(file2);
                            } else {
                                String name = file2.getName();
                                if (!TextUtils.isEmpty(name) && name.startsWith(Constants.LOG_TYPE_CODELOGPERF)) {
                                    logDtoCreateLogDtoByName = FileUtil.createCodeLogDtoByName(name);
                                } else {
                                    logDtoCreateLogDtoByName = FileUtil.createLogDtoByName(name);
                                }
                                if (logDtoCreateLogDtoByName == null) {
                                    onChangeDtoError(file2);
                                } else {
                                    InterfaceC25515d interfaceC25515dM104286a = this.f97147c.m104286a(logDtoCreateLogDtoByName.getLogProtocol());
                                    if (interfaceC25515dM104286a == null) {
                                        onChangeDtoError(file2);
                                    } else {
                                        interfaceC25515dM104286a.mo104290a(file2);
                                    }
                                }
                            }
                        }
                    }
                    FileUtil.delete(file);
                }
            }
        }
    }

    public static CacheManager getInstance() {
        return C25511b.f97150a;
    }

    public List<File> getFileList(int i11, @Nullable IFileFilter iFileFilter) {
        m104281a();
        File fileM104379h = C25535a.m104379h(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (!fileM104379h.exists()) {
            return Collections.EMPTY_LIST;
        }
        List<File> listListFiles = FileUtil.listFiles(fileM104379h);
        if (this.f97146b) {
            C25530f c25530f = C25530f.a.f97237a;
            int size = listListFiles.size();
            if (c25530f.f97234b != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                C25526b c25526b = new C25526b("efs_core", "log_lag", c25530f.f97233a.f97227c);
                c25526b.put(C35196j.f132967g, Integer.valueOf(size));
                c25530f.f97234b.send(c25526b);
            }
            this.f97146b = false;
        }
        Collections.sort(listListFiles, this.f97148d);
        ArrayList arrayList = new ArrayList(i11);
        for (int size2 = listListFiles.size() - 1; size2 >= 0 && arrayList.size() < i11; size2--) {
            File file = listListFiles.get(size2);
            if (file.exists() && (iFileFilter == null || !iFileFilter.filter(file))) {
                arrayList.add(file);
            }
        }
        return arrayList;
    }

    public List<File> getFileListCodeLog(int i11, @Nullable IFileFilter iFileFilter) {
        m104284b();
        List<File> list = this.f97149e;
        if (list == null || list.isEmpty()) {
            File fileM104380i = C25535a.m104380i(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
            if (!fileM104380i.exists()) {
                return Collections.EMPTY_LIST;
            }
            List<File> listListFiles = FileUtil.listFiles(fileM104380i);
            this.f97149e = listListFiles;
            Collections.sort(listListFiles, this.f97148d);
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int size = this.f97149e.size() - 1; size >= 0 && arrayList.size() < i11; size--) {
            File file = this.f97149e.get(size);
            if (file.exists()) {
                if (iFileFilter != null && iFileFilter.filter(file)) {
                    Log.m104359i("efs.cache", "[--xx] filter file is " + file.getName());
                } else {
                    Log.m104359i("efs.cache", "[-->>] add file is " + file.getName());
                    arrayList.add(file);
                }
            }
        }
        return arrayList;
    }

    public List<LogDto> getLogDto(int i11, IFileFilter iFileFilter) {
        m104281a();
        List<File> fileList = getFileList(i11, iFileFilter);
        ArrayList arrayList = new ArrayList(i11);
        for (File file : fileList) {
            LogDto logDtoChangeLogDto = changeLogDto(file);
            if (logDtoChangeLogDto == null) {
                Log.m104367w("efs.cache", "file upload error, name is " + file.getName());
            } else {
                arrayList.add(logDtoChangeLogDto);
            }
        }
        return arrayList;
    }

    public List<LogDto> getLogDtoCodeLog(int i11, IFileFilter iFileFilter) {
        m104284b();
        List<File> fileListCodeLog = getFileListCodeLog(i11, iFileFilter);
        ArrayList arrayList = new ArrayList(i11);
        for (File file : fileListCodeLog) {
            LogDto logDtoChangeLogDto = changeLogDto(file);
            if (logDtoChangeLogDto == null) {
                Log.m104367w("efs.cache", "file upload error, name is " + file.getName());
            } else {
                arrayList.add(logDtoChangeLogDto);
            }
        }
        return arrayList;
    }

    public void onChangeDtoError(@NonNull File file) {
        if (!file.getName().startsWith("wa_")) {
            C25530f.a.f97237a.f97235c.f97229c.incrementAndGet();
        }
        FileUtil.delete(file);
    }

    /* renamed from: a */
    public static boolean m104283a(String str) {
        long j11;
        try {
            if (str.startsWith(Constants.LOG_TYPE_CODELOGPERF)) {
                j11 = Long.parseLong(str.substring(str.lastIndexOf("_") + 1));
            } else {
                j11 = Long.parseLong(str.substring(str.lastIndexOf("_") + 1));
            }
            C25488a.m104239a();
            return Math.abs(C25488a.m104242b() - j11) >= C20074a.f73703d;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: a */
    public static void m104282a(File file) {
        StringBuilder sb2 = new StringBuilder("file is expire: ");
        sb2.append(file.getName());
        sb2.append(", now is ");
        C25488a.m104239a();
        sb2.append(C25488a.m104242b());
        Log.m104359i("efs.cache", sb2.toString());
        if (!file.getName().startsWith("wa_")) {
            C25530f.a.f97237a.f97235c.m104341d();
        }
        FileUtil.delete(file);
    }
}
