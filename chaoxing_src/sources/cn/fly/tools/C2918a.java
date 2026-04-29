package cn.fly.tools;

import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.C2875r;
import cn.fly.commons.p043a.C2797l;
import cn.fly.tools.utils.C2963DH;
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
public class C2918a {

    /* renamed from: a */
    private static final Object f3784a = new Object();

    /* renamed from: b */
    private static final Object f3785b = new Object();

    /* renamed from: c */
    private volatile HashSet<String> f3786c = new HashSet<>();

    /* renamed from: d */
    private File f3787d;

    /* renamed from: e */
    private int f3788e;

    /* renamed from: f */
    private String f3789f;

    /* renamed from: cn.fly.tools.a$a */
    public interface a {
        /* renamed from: a */
        void mo3675a(String str);

        /* renamed from: a */
        boolean mo3676a(C2963DH.DHResponse dHResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m3994b(String str) {
        synchronized (this.f3786c) {
            try {
                if (this.f3786c.contains(str)) {
                    return true;
                }
                this.f3786c.add(str);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3995c(String str) {
        synchronized (this.f3786c) {
            this.f3786c.remove(str);
        }
    }

    public C2918a(String str, String str2, int i9) {
        this.f3788e = i9;
        if (str2 == null) {
            str2 = "null";
        } else if (TextUtils.isDigitsOnly(str2)) {
            str2 = str + str2;
        }
        this.f3789f = str2;
        File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContextSafely(), str);
        this.f3787d = dataCacheFile;
        if (!dataCacheFile.isDirectory()) {
            this.f3787d.mkdirs();
        }
    }

    /* renamed from: a */
    public void m3997a(String str) throws Throwable {
        m3998a(str, false);
    }

    /* renamed from: a */
    public void m3998a(String str, boolean z9) throws Throwable {
        FileWriter fileWriter;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strEncodeToString = Base64.encodeToString(str.getBytes("utf-8"), 2);
        if (TextUtils.isEmpty(strEncodeToString)) {
            return;
        }
        synchronized (f3784a) {
            File fileM3989a = m3989a(z9);
            BufferedWriter bufferedWriter = null;
            try {
                fileWriter = new FileWriter(fileM3989a, true);
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(fileWriter);
                    try {
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(strEncodeToString);
                        C2875r.m3633a(bufferedWriter2, fileWriter);
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        try {
                            FlyLog.getInstance().m4629d(th);
                            C2875r.m3633a(bufferedWriter, fileWriter);
                            m3995c(fileM3989a.getName());
                        } catch (Throwable th2) {
                            C2875r.m3633a(bufferedWriter, fileWriter);
                            m3995c(fileM3989a.getName());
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
            m3995c(fileM3989a.getName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private File m3989a(boolean z9) {
        File file;
        int i9;
        File[] fileArrListFiles = this.f3787d.listFiles();
        char c10 = 2;
        int i10 = 3;
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            int length = fileArrListFiles.length;
            int i11 = 0;
            int i12 = 1;
            while (i11 < length) {
                File file2 = fileArrListFiles[i11];
                String name = file2.getName();
                if (name.startsWith(this.f3789f)) {
                    String[] strArrSplit = name.split("_");
                    if (!z9 && strArrSplit.length == i10) {
                        try {
                            i9 = Integer.parseInt(strArrSplit[c10]);
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            if (i9 < this.f3788e && !m3994b(name)) {
                                try {
                                    try {
                                        File file3 = new File(this.f3787d, m3991a(this.f3789f, "_", Integer.valueOf(i12), "_", Integer.valueOf(i9 + 1)));
                                        return file2.renameTo(file3) ? file3 : file2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        FlyLog.getInstance().m4629d(th);
                                        if (strArrSplit.length <= 1) {
                                        }
                                        i11++;
                                        c10 = 2;
                                        i10 = 3;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    FlyLog.getInstance().m4629d(th);
                                    if (strArrSplit.length <= 1) {
                                    }
                                    i11++;
                                    c10 = 2;
                                    i10 = 3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            FlyLog.getInstance().m4629d(th);
                            if (strArrSplit.length <= 1) {
                            }
                            i11++;
                            c10 = 2;
                            i10 = 3;
                        }
                    }
                    if (strArrSplit.length <= 1) {
                        try {
                            if (Integer.parseInt(strArrSplit[1]) == i12) {
                                i12++;
                            }
                        } catch (Throwable th5) {
                            FlyLog.getInstance().m4629d(th5);
                        }
                    }
                }
                i11++;
                c10 = 2;
                i10 = 3;
            }
            file = new File(this.f3787d, m3991a(this.f3789f, "_", Integer.valueOf(i12), "_", 0));
        } else {
            file = new File(this.f3787d, m3991a(this.f3789f, "_", 1, "_", 0));
        }
        try {
            file.createNewFile();
        } catch (Throwable unused) {
        }
        return file;
    }

    /* renamed from: a */
    public void m3996a(final a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (f3785b) {
            try {
                final File[] fileArrListFiles = this.f3787d.listFiles(new FilenameFilter() { // from class: cn.fly.tools.a.1
                    @Override // java.io.FilenameFilter
                    public boolean accept(File file, String str) {
                        if (!TextUtils.isEmpty(str) && str.startsWith(C2918a.this.f3789f)) {
                            return true;
                        }
                        return false;
                    }
                });
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    C2963DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().getAppName().getDeviceKey().getODH().request(new C2963DH.DHResponder() { // from class: cn.fly.tools.a.2
                        @Override // cn.fly.tools.utils.C2963DH.DHResponder
                        public void onResponse(C2963DH.DHResponse dHResponse) {
                            BufferedReader bufferedReader;
                            if (!C2797l.m3050a("004fDel5fg").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                                for (File file : fileArrListFiles) {
                                    String name = file.getName();
                                    if (!C2918a.this.m3994b(name)) {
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
                                                            aVar.mo3675a(str);
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        fileReader = fileReader2;
                                                        try {
                                                            FlyLog.getInstance().m4629d(th);
                                                            C2875r.m3633a(bufferedReader, fileReader);
                                                            C2918a.this.m3995c(name);
                                                        } catch (Throwable th2) {
                                                            C2875r.m3633a(bufferedReader, fileReader);
                                                            C2918a.this.m3995c(name);
                                                            throw th2;
                                                        }
                                                    }
                                                }
                                                if (aVar.mo3676a(dHResponse)) {
                                                    FlyLog.getInstance().m4628d("[LGSM] D l", new Object[0]);
                                                    file.delete();
                                                }
                                                C2875r.m3633a(bufferedReader, fileReader2);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                bufferedReader = null;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            bufferedReader = null;
                                        }
                                        C2918a.this.m3995c(name);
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
    private static String m3991a(Object... objArr) {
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
