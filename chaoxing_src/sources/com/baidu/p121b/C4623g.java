package com.baidu.p121b;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import android.util.Log;
import com.baidu.p121b.p124c.p125a.C4595c;
import com.baidu.p121b.p124c.p125a.C4599g;
import com.baidu.p121b.p129d.C4614a;
import com.baidu.p121b.p131f.C4622c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/* renamed from: com.baidu.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4623g {

    /* renamed from: a */
    private Context f10156a;

    /* renamed from: b */
    private C4592c f10157b;

    /* renamed from: a */
    private C4619f m12583a() {
        File file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid2");
        if (file.exists()) {
            return C4619f.m12571b(C4622c.m12580a(file));
        }
        return null;
    }

    /* renamed from: b */
    private C4619f m12585b() {
        return C4619f.m12568a(m12587c("com.baidu.deviceid"), m12587c("bd_setting_i"));
    }

    /* renamed from: a */
    private C4619f m12584a(Context context) {
        List<C4584b> listM12467b = this.f10157b.m12467b(context);
        C4619f c4619fM12571b = null;
        if (listM12467b != null) {
            File filesDir = context.getFilesDir();
            String name = "files";
            if (!"files".equals(filesDir.getName())) {
                Log.e("CuidV266Manager", "fetal error:: app files dir name is unexpectedly :: " + filesDir.getAbsolutePath());
                name = filesDir.getName();
            }
            for (C4584b c4584b : listM12467b) {
                if (!c4584b.f10005d) {
                    File file = new File(new File(c4584b.f10002a.dataDir, name), "libcuid.so");
                    if (file.exists() && (c4619fM12571b = C4619f.m12571b(C4622c.m12580a(file))) != null) {
                        break;
                    }
                }
            }
        }
        return c4619fM12571b;
    }

    /* renamed from: b */
    private boolean m12586b(String str) {
        return this.f10156a.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    /* renamed from: c */
    private String m12587c(String str) {
        try {
            return Settings.System.getString(this.f10156a.getContentResolver(), str);
        } catch (Exception e11) {
            C4622c.m12582a(e11);
            return null;
        }
    }

    /* renamed from: d */
    private String m12588d(String str) {
        return "0";
    }

    /* renamed from: e */
    private C4619f m12589e(String str) throws IOException {
        String str2;
        String[] strArrSplit;
        String str3 = "";
        File file = new File(Environment.getExternalStorageDirectory(), "baidu/.cuid");
        if (!file.exists()) {
            file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid");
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
                sb2.append("\r\n");
            }
            bufferedReader.close();
            byte[] bArrM12494a = C4599g.m12494a();
            strArrSplit = new String(C4595c.m12478a(bArrM12494a, bArrM12494a, C4614a.m12547a(sb2.toString().getBytes()))).split("=");
        } catch (FileNotFoundException | IOException | Exception unused) {
        }
        if (strArrSplit == null || strArrSplit.length != 2) {
            str2 = "";
        } else {
            str2 = strArrSplit[0];
            try {
                str3 = strArrSplit[1];
            } catch (FileNotFoundException | IOException | Exception unused2) {
            }
        }
        return C4619f.m12568a(str3, str2);
    }

    public C4623g(Context context, C4592c c4592c) {
        this.f10156a = context;
        this.f10157b = c4592c;
    }

    /* renamed from: a */
    public C4619f m12590a(String str) {
        boolean z11;
        C4619f c4619fM12584a = m12584a(this.f10156a);
        if (c4619fM12584a == null) {
            c4619fM12584a = C4619f.m12571b(m12587c("com.baidu.deviceid.v2"));
        }
        boolean zM12586b = m12586b("android.permission.READ_EXTERNAL_STORAGE");
        if (c4619fM12584a == null && zM12586b) {
            c4619fM12584a = m12583a();
        }
        if (c4619fM12584a == null) {
            c4619fM12584a = m12585b();
        }
        if (c4619fM12584a == null && zM12586b) {
            c4619fM12584a = m12589e(m12588d(""));
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            m12588d("");
        }
        if (c4619fM12584a != null) {
            c4619fM12584a.m12577c();
        }
        return c4619fM12584a;
    }
}
