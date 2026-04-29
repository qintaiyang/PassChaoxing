package cn.fly.tools;

import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.C2792r;
import cn.fly.commons.p028a.C2714l;
import cn.fly.tools.utils.DH;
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
public class C2835a {

    /* renamed from: a */
    private static final Object f3542a = new Object();

    /* renamed from: b */
    private static final Object f3543b = new Object();

    /* renamed from: c */
    private volatile HashSet<String> f3544c = new HashSet<>();

    /* renamed from: d */
    private File f3545d;

    /* renamed from: e */
    private int f3546e;

    /* renamed from: f */
    private String f3547f;

    /* renamed from: cn.fly.tools.a$a */
    public interface a {
        /* renamed from: a */
        void mo3405a(String str);

        /* renamed from: a */
        boolean mo3406a(DH.DHResponse dHResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m3809b(String str) {
        synchronized (this.f3544c) {
            try {
                if (this.f3544c.contains(str)) {
                    return true;
                }
                this.f3544c.add(str);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3810c(String str) {
        synchronized (this.f3544c) {
            this.f3544c.remove(str);
        }
    }

    public C2835a(String str, String str2, int i2) {
        this.f3546e = i2;
        if (str2 == null) {
            str2 = "null";
        } else if (TextUtils.isDigitsOnly(str2)) {
            str2 = str + str2;
        }
        this.f3547f = str2;
        File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContextSafely(), str);
        this.f3545d = dataCacheFile;
        if (!dataCacheFile.isDirectory()) {
            this.f3545d.mkdirs();
        }
    }

    /* renamed from: a */
    public void m3812a(String str) throws Throwable {
        m3813a(str, false);
    }

    /* renamed from: a */
    public void m3813a(String str, boolean z) throws Throwable {
        FileWriter fileWriter;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strEncodeToString = Base64.encodeToString(str.getBytes("utf-8"), 2);
        if (TextUtils.isEmpty(strEncodeToString)) {
            return;
        }
        synchronized (f3542a) {
            File fileM3804a = m3804a(z);
            BufferedWriter bufferedWriter = null;
            try {
                fileWriter = new FileWriter(fileM3804a, true);
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(fileWriter);
                    try {
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(strEncodeToString);
                        C2792r.m3361a(bufferedWriter2, fileWriter);
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        try {
                            FlyLog.getInstance().d(th);
                            C2792r.m3361a(bufferedWriter, fileWriter);
                            m3810c(fileM3804a.getName());
                        } catch (Throwable th2) {
                            C2792r.m3361a(bufferedWriter, fileWriter);
                            m3810c(fileM3804a.getName());
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                fileWriter = null;
            }
            m3810c(fileM3804a.getName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private File m3804a(boolean z) {
        File file;
        int i2;
        File[] fileArrListFiles = this.f3545d.listFiles();
        char c2 = 2;
        int i3 = 3;
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            int length = fileArrListFiles.length;
            int i4 = 0;
            int i5 = 1;
            while (i4 < length) {
                File file2 = fileArrListFiles[i4];
                String name = file2.getName();
                if (name.startsWith(this.f3547f)) {
                    String[] strArrSplit = name.split("_");
                    if (!z && strArrSplit.length == i3) {
                        try {
                            i2 = Integer.parseInt(strArrSplit[c2]);
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            if (i2 < this.f3546e && !m3809b(name)) {
                                try {
                                    try {
                                        File file3 = new File(this.f3545d, m3806a(this.f3547f, "_", Integer.valueOf(i5), "_", Integer.valueOf(i2 + 1)));
                                        return file2.renameTo(file3) ? file3 : file2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        FlyLog.getInstance().d(th);
                                        if (strArrSplit.length <= 1) {
                                        }
                                        i4++;
                                        c2 = 2;
                                        i3 = 3;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    FlyLog.getInstance().d(th);
                                    if (strArrSplit.length <= 1) {
                                    }
                                    i4++;
                                    c2 = 2;
                                    i3 = 3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            FlyLog.getInstance().d(th);
                            if (strArrSplit.length <= 1) {
                            }
                            i4++;
                            c2 = 2;
                            i3 = 3;
                        }
                    }
                    if (strArrSplit.length <= 1) {
                        try {
                            if (Integer.parseInt(strArrSplit[1]) == i5) {
                                i5++;
                            }
                        } catch (Throwable th5) {
                            FlyLog.getInstance().d(th5);
                        }
                    }
                }
                i4++;
                c2 = 2;
                i3 = 3;
            }
            file = new File(this.f3545d, m3806a(this.f3547f, "_", Integer.valueOf(i5), "_", 0));
        } else {
            file = new File(this.f3545d, m3806a(this.f3547f, "_", 1, "_", 0));
        }
        try {
            file.createNewFile();
        } catch (Throwable unused) {
        }
        return file;
    }

    /* renamed from: a */
    public void m3811a(final a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (f3543b) {
            try {
                final File[] fileArrListFiles = this.f3545d.listFiles(new FilenameFilter() { // from class: cn.fly.tools.a.1
                    @Override // java.io.FilenameFilter
                    public boolean accept(File file, String str) {
                        if (!TextUtils.isEmpty(str) && str.startsWith(C2835a.this.f3547f)) {
                            return true;
                        }
                        return false;
                    }
                });
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().getAppName().getDeviceKey().getODH().request(new DH.DHResponder() { // from class: cn.fly.tools.a.2
                        public void onResponse(DH.DHResponse dHResponse) {
                            BufferedReader bufferedReader;
                            if (!C2714l.m2750a("004fDel5fg").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                                for (File file : fileArrListFiles) {
                                    String name = file.getName();
                                    if (!C2835a.this.m3809b(name)) {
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
                                                            aVar.mo3405a(str);
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        fileReader = fileReader2;
                                                        try {
                                                            FlyLog.getInstance().d(th);
                                                            C2792r.m3361a(bufferedReader, fileReader);
                                                            C2835a.this.m3810c(name);
                                                        } catch (Throwable th2) {
                                                            C2792r.m3361a(bufferedReader, fileReader);
                                                            C2835a.this.m3810c(name);
                                                            throw th2;
                                                        }
                                                    }
                                                }
                                                if (aVar.mo3406a(dHResponse)) {
                                                    FlyLog.getInstance().d("[LGSM] D l", new Object[0]);
                                                    file.delete();
                                                }
                                                C2792r.m3361a(bufferedReader, fileReader2);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                bufferedReader = null;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            bufferedReader = null;
                                        }
                                        C2835a.this.m3810c(name);
                                    }
                                }
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private static String m3806a(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            sb.append(obj);
        }
        return sb.toString();
    }
}
