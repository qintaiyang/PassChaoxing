package com.baidu.p088b;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import android.util.Log;
import com.baidu.p088b.p091c.p092a.C4069c;
import com.baidu.p088b.p091c.p092a.C4073g;
import com.baidu.p088b.p096d.C4088a;
import com.baidu.p088b.p098f.C4096c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/* renamed from: com.baidu.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4097g {

    /* renamed from: a */
    private Context f8429a;

    /* renamed from: b */
    private C4066c f8430b;

    /* renamed from: a */
    private C4093f m9302a() {
        File file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid2");
        if (file.exists()) {
            return C4093f.m9290b(C4096c.m9299a(file));
        }
        return null;
    }

    /* renamed from: b */
    private C4093f m9304b() {
        return C4093f.m9287a(m9306c("com.baidu.deviceid"), m9306c("bd_setting_i"));
    }

    /* renamed from: a */
    private C4093f m9303a(Context context) {
        List<C4058b> listM9186b = this.f8430b.m9186b(context);
        C4093f c4093fM9290b = null;
        if (listM9186b != null) {
            File filesDir = context.getFilesDir();
            String name = "files";
            if (!"files".equals(filesDir.getName())) {
                Log.e("CuidV266Manager", "fetal error:: app files dir name is unexpectedly :: " + filesDir.getAbsolutePath());
                name = filesDir.getName();
            }
            for (C4058b c4058b : listM9186b) {
                if (!c4058b.f8278d) {
                    File file = new File(new File(c4058b.f8275a.dataDir, name), "libcuid.so");
                    if (file.exists() && (c4093fM9290b = C4093f.m9290b(C4096c.m9299a(file))) != null) {
                        break;
                    }
                }
            }
        }
        return c4093fM9290b;
    }

    /* renamed from: b */
    private boolean m9305b(String str) {
        return this.f8429a.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    /* renamed from: c */
    private String m9306c(String str) {
        try {
            return Settings.System.getString(this.f8429a.getContentResolver(), str);
        } catch (Exception e10) {
            C4096c.m9301a(e10);
            return null;
        }
    }

    /* renamed from: d */
    private String m9307d(String str) {
        return "0";
    }

    /* renamed from: e */
    private C4093f m9308e(String str) throws IOException {
        String str2;
        String[] strArrSplit;
        String str3 = "";
        File file = new File(Environment.getExternalStorageDirectory(), "baidu/.cuid");
        if (!file.exists()) {
            file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid");
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append("\r\n");
            }
            bufferedReader.close();
            byte[] bArrM9213a = C4073g.m9213a();
            strArrSplit = new String(C4069c.m9197a(bArrM9213a, bArrM9213a, C4088a.m9266a(sb.toString().getBytes()))).split("=");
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
        return C4093f.m9287a(str3, str2);
    }

    public C4097g(Context context, C4066c c4066c) {
        this.f8429a = context;
        this.f8430b = c4066c;
    }

    /* renamed from: a */
    public C4093f m9309a(String str) {
        boolean z9;
        C4093f c4093fM9303a = m9303a(this.f8429a);
        if (c4093fM9303a == null) {
            c4093fM9303a = C4093f.m9290b(m9306c("com.baidu.deviceid.v2"));
        }
        boolean zM9305b = m9305b("android.permission.READ_EXTERNAL_STORAGE");
        if (c4093fM9303a == null && zM9305b) {
            c4093fM9303a = m9302a();
        }
        if (c4093fM9303a == null) {
            c4093fM9303a = m9304b();
        }
        if (c4093fM9303a == null && zM9305b) {
            c4093fM9303a = m9308e(m9307d(""));
            z9 = true;
        } else {
            z9 = false;
        }
        if (!z9) {
            m9307d("");
        }
        if (c4093fM9303a != null) {
            c4093fM9303a.m9296c();
        }
        return c4093fM9303a;
    }
}
