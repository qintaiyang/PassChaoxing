package cn.fly.tools;

import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.C3391r;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ResHelper;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.util.HashSet;

/* renamed from: cn.fly.tools.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3434a {

    /* renamed from: a */
    private static final Object f5491a = new Object();

    /* renamed from: b */
    private static final Object f5492b = new Object();

    /* renamed from: c */
    private volatile HashSet<String> f5493c = new HashSet<>();

    /* renamed from: d */
    private File f5494d;

    /* renamed from: e */
    private int f5495e;

    /* renamed from: f */
    private String f5496f;

    /* renamed from: cn.fly.tools.a$a */
    public interface a {
        /* renamed from: a */
        void mo6966a(String str);

        /* renamed from: a */
        boolean mo6967a(C3479DH.DHResponse dHResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m7285b(String str) {
        synchronized (this.f5493c) {
            try {
                if (this.f5493c.contains(str)) {
                    return true;
                }
                this.f5493c.add(str);
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7286c(String str) {
        synchronized (this.f5493c) {
            this.f5493c.remove(str);
        }
    }

    public C3434a(String str, String str2, int i11) {
        this.f5495e = i11;
        if (str2 == null) {
            str2 = "null";
        } else if (TextUtils.isDigitsOnly(str2)) {
            str2 = str + str2;
        }
        this.f5496f = str2;
        File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContextSafely(), str);
        this.f5494d = dataCacheFile;
        if (!dataCacheFile.isDirectory()) {
            this.f5494d.mkdirs();
        }
    }

    /* renamed from: a */
    public void m7288a(String str) throws Throwable {
        m7289a(str, false);
    }

    /* renamed from: a */
    public void m7289a(String str, boolean z11) throws Throwable {
        FileWriter fileWriter;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strEncodeToString = Base64.encodeToString(str.getBytes("utf-8"), 2);
        if (TextUtils.isEmpty(strEncodeToString)) {
            return;
        }
        synchronized (f5491a) {
            File fileM7280a = m7280a(z11);
            BufferedWriter bufferedWriter = null;
            try {
                fileWriter = new FileWriter(fileM7280a, true);
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(fileWriter);
                    try {
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(strEncodeToString);
                        C3391r.m6924a(bufferedWriter2, fileWriter);
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedWriter = bufferedWriter2;
                        try {
                            FlyLog.getInstance().m7920d(th);
                            C3391r.m6924a(bufferedWriter, fileWriter);
                            m7286c(fileM7280a.getName());
                        } catch (Throwable th3) {
                            C3391r.m6924a(bufferedWriter, fileWriter);
                            m7286c(fileM7280a.getName());
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                fileWriter = null;
            }
            m7286c(fileM7280a.getName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private File m7280a(boolean z11) {
        File file;
        int i11;
        File[] fileArrListFiles = this.f5494d.listFiles();
        char c11 = 2;
        int i12 = 3;
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            int length = fileArrListFiles.length;
            int i13 = 0;
            int i14 = 1;
            while (i13 < length) {
                File file2 = fileArrListFiles[i13];
                String name = file2.getName();
                if (name.startsWith(this.f5496f)) {
                    String[] strArrSplit = name.split("_");
                    if (!z11 && strArrSplit.length == i12) {
                        try {
                            i11 = Integer.parseInt(strArrSplit[c11]);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            if (i11 < this.f5495e && !m7285b(name)) {
                                try {
                                    try {
                                        File file3 = new File(this.f5494d, m7282a(this.f5496f, "_", Integer.valueOf(i14), "_", Integer.valueOf(i11 + 1)));
                                        return file2.renameTo(file3) ? file3 : file2;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        FlyLog.getInstance().m7920d(th);
                                        if (strArrSplit.length <= 1) {
                                        }
                                        i13++;
                                        c11 = 2;
                                        i12 = 3;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    FlyLog.getInstance().m7920d(th);
                                    if (strArrSplit.length <= 1) {
                                    }
                                    i13++;
                                    c11 = 2;
                                    i12 = 3;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            FlyLog.getInstance().m7920d(th);
                            if (strArrSplit.length <= 1) {
                            }
                            i13++;
                            c11 = 2;
                            i12 = 3;
                        }
                    }
                    if (strArrSplit.length <= 1) {
                        try {
                            if (Integer.parseInt(strArrSplit[1]) == i14) {
                                i14++;
                            }
                        } catch (Throwable th6) {
                            FlyLog.getInstance().m7920d(th6);
                        }
                    }
                }
                i13++;
                c11 = 2;
                i12 = 3;
            }
            file = new File(this.f5494d, m7282a(this.f5496f, "_", Integer.valueOf(i14), "_", 0));
        } else {
            file = new File(this.f5494d, m7282a(this.f5496f, "_", 1, "_", 0));
        }
        try {
            file.createNewFile();
        } catch (Throwable unused) {
        }
        return file;
    }

    /* renamed from: a */
    public void m7287a(final a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (f5492b) {
            try {
                final File[] fileArrListFiles = this.f5494d.listFiles(new FilenameFilter() { // from class: cn.fly.tools.a.1
                    @Override // java.io.FilenameFilter
                    public boolean accept(File file, String str) {
                        if (!TextUtils.isEmpty(str) && str.startsWith(C3434a.this.f5496f)) {
                            return true;
                        }
                        return false;
                    }
                });
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    C3479DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().getAppName().getDeviceKey().getODH().request(new C3479DH.DHResponder() { // from class: cn.fly.tools.a.2
                        @Override // cn.fly.tools.utils.C3479DH.DHResponder
                        public void onResponse(C3479DH.DHResponse dHResponse) {
                            BufferedReader bufferedReader;
                            if (!C3313l.m6341a("004fDel5fg").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                                for (File file : fileArrListFiles) {
                                    String name = file.getName();
                                    if (!C3434a.this.m7285b(name)) {
                                        FileReader fileReader = null;
                                        try {
                                            FileReader fileReader2 = new FileReader(file);
                                            try {
                                                bufferedReader = new BufferedReader(fileReader2);
                                                while (true) {
                                                    try {
                                                        String line = bufferedReader.readLine();
                                                        if (line == null) {
                                                            break;
                                                        }
                                                        String str = new String(Base64.decode(line, 2), "utf-8");
                                                        if (!TextUtils.isEmpty(str)) {
                                                            aVar.mo6966a(str);
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        fileReader = fileReader2;
                                                        try {
                                                            FlyLog.getInstance().m7920d(th);
                                                            C3391r.m6924a(bufferedReader, fileReader);
                                                            C3434a.this.m7286c(name);
                                                        } catch (Throwable th3) {
                                                            C3391r.m6924a(bufferedReader, fileReader);
                                                            C3434a.this.m7286c(name);
                                                            throw th3;
                                                        }
                                                    }
                                                }
                                                if (aVar.mo6967a(dHResponse)) {
                                                    FlyLog.getInstance().m7919d("[LGSM] D l", new Object[0]);
                                                    file.delete();
                                                }
                                                C3391r.m6924a(bufferedReader, fileReader2);
                                            } catch (Throwable th4) {
                                                th = th4;
                                                bufferedReader = null;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            bufferedReader = null;
                                        }
                                        C3434a.this.m7286c(name);
                                    }
                                }
                            }
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    private static String m7282a(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (Object obj : objArr) {
            sb2.append(obj);
        }
        return sb2.toString();
    }
}
