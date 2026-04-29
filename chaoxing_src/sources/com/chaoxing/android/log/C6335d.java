package com.chaoxing.android.log;

import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6338g;
import com.chaoxing.android.log.LogCipher;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.log.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6335d {

    /* renamed from: a */
    public static final String f19482a = "2.1";

    /* renamed from: b */
    public static String f19483b = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC/DnmeqZX/yc7zqQDsahg3PNqeSCpP4koVxqWsziuq6hdDJfaNiP6Jxlr6FiuV8nQtiUNkWLzY3xE/1Y5WeeQoy5fAs2R9lNo3p6DaI4Aqe4LzWst0N9YTf0ZzYh+QWPq1zt5OPkiquiq89XBWVkoONsTqRYoYTwacuJp6xz22dwIDAQAB";

    /* renamed from: c */
    public static b f19484c = null;

    /* renamed from: d */
    public static final String f19485d = "CX-LOG";

    /* renamed from: e */
    public static final String f19486e = "log";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.log.d$b */
    public static class b {

        /* renamed from: a */
        public Context f19487a;

        /* renamed from: b */
        public boolean f19488b;

        /* renamed from: c */
        public String f19489c;

        /* renamed from: d */
        public boolean f19490d;

        /* renamed from: e */
        public InterfaceC6347p f19491e;

        /* renamed from: f */
        public File f19492f;

        /* renamed from: g */
        public String f19493g;

        /* renamed from: h */
        public String f19494h;

        /* renamed from: i */
        public boolean f19495i;

        /* renamed from: j */
        public final String f19496j;

        /* renamed from: k */
        public final String f19497k;

        /* renamed from: l */
        public HeaderLog f19498l;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.log.d$b$a */
        public static class a {

            /* renamed from: a */
            public Context f19499a;

            /* renamed from: e */
            public InterfaceC6347p f19503e;

            /* renamed from: f */
            public File f19504f;

            /* renamed from: h */
            public String f19506h;

            /* renamed from: b */
            public boolean f19500b = true;

            /* renamed from: c */
            public String f19501c = C6335d.f19485d;

            /* renamed from: d */
            public boolean f19502d = true;

            /* renamed from: g */
            public String f19505g = C6335d.f19483b;

            /* renamed from: i */
            public boolean f19507i = true;

            /* renamed from: a */
            public b m22925a() {
                return new b(this);
            }

            /* renamed from: b */
            public a m22926b(boolean z11) {
                this.f19507i = z11;
                return this;
            }

            /* renamed from: c */
            public a m22927c(String str) {
                this.f19506h = str;
                return this;
            }

            /* renamed from: d */
            public a m22928d(@NonNull File file) {
                this.f19504f = file;
                return this;
            }

            /* renamed from: e */
            public a m22929e(@NonNull String str) {
                this.f19505g = str;
                return this;
            }

            /* renamed from: f */
            public a m22930f(boolean z11) {
                this.f19500b = z11;
                return this;
            }

            /* renamed from: g */
            public a m22931g(@Nullable InterfaceC6347p interfaceC6347p) {
                this.f19503e = interfaceC6347p;
                return this;
            }

            /* renamed from: h */
            public a m22932h(@NonNull String str) {
                this.f19501c = str;
                return this;
            }

            /* renamed from: i */
            public a m22933i(boolean z11) {
                this.f19502d = z11;
                return this;
            }

            public a(@NonNull Context context) {
                this.f19499a = context.getApplicationContext();
                File externalFilesDir = context.getExternalFilesDir(null);
                this.f19504f = new File(externalFilesDir == null ? context.getFilesDir() : externalFilesDir, "log");
            }

            /* renamed from: j */
            public void m22934j() {
                C6335d.f19484c = m22925a();
            }
        }

        /* renamed from: a */
        public PublicKey m22922a(String str) {
            try {
                return KeyFactory.getInstance(C32950d.f126955a).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e11) {
                e11.printStackTrace();
                return null;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public b(a aVar) {
            int columnIndex;
            String bytes_Base64;
            this.f19487a = aVar.f19499a;
            this.f19488b = aVar.f19500b;
            this.f19489c = aVar.f19501c;
            this.f19490d = aVar.f19502d;
            this.f19491e = aVar.f19503e;
            this.f19492f = aVar.f19504f;
            String str = aVar.f19505g;
            this.f19493g = str;
            this.f19494h = aVar.f19506h;
            this.f19495i = aVar.f19507i;
            if (str != null) {
                Cursor cursorQuery = this.f19487a.getContentResolver().query(Uri.parse(CommonUtility.PREFIX_URI + this.f19487a.getPackageName() + ".log.provider/key/1"), new String[]{"aes_key"}, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        String string = (!cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("aes_key")) < 0) ? null : cursorQuery.getString(columnIndex);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        this.f19496j = string;
                        try {
                            bytes_Base64 = C6343l.m22976c(m22922a(this.f19493g), new LogCipher.Plaintext(string)).getBytes_Base64(2);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            bytes_Base64 = null;
                        }
                        this.f19497k = bytes_Base64;
                    } finally {
                    }
                }
            } else {
                this.f19496j = null;
                this.f19497k = null;
            }
            if (Objects.equals(m22924c(this.f19487a), this.f19487a.getPackageName())) {
                this.f19498l = new HeaderLog(this.f19487a, this.f19494h, this.f19497k);
            }
            C6342k.f19539d = null;
        }

        /* renamed from: b */
        public HeaderLog m22923b() {
            HeaderLog headerLog = null;
            if (this.f19498l == null) {
                return null;
            }
            synchronized (C6335d.class) {
                try {
                    HeaderLog headerLog2 = this.f19498l;
                    if (headerLog2 != null) {
                        this.f19498l = null;
                        headerLog = headerLog2;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return headerLog;
        }

        /* renamed from: c */
        public final String m22924c(Context context) {
            return Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : context.getPackageName();
        }
    }

    /* renamed from: a */
    public static String m22916a() {
        return new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date()) + ".cxlog";
    }

    /* renamed from: b */
    public static C6338g.b m22917b() {
        b bVar = f19484c;
        if (bVar == null) {
            return new C6338g.b();
        }
        C6338g.b bVarM22967j = new C6338g.b(bVar.f19487a).m22961d(f19484c.f19495i).m22962e(f19484c.f19492f).m22966i(m22916a()).m22963f(1073741824L).m22964g(!f19484c.f19495i).m22967j(new C6339h());
        b bVar2 = f19484c;
        return bVarM22967j.m22965h(new C6342k(bVar2.f19496j, bVar2.m22923b()));
    }

    /* renamed from: c */
    public static List<File> m22918c(long j11, long j12) throws ParseException {
        File[] fileArrListFiles;
        if (j11 > j12) {
            j12 = j11;
            j11 = j12;
        }
        ArrayList arrayList = new ArrayList();
        b bVar = f19484c;
        if (bVar != null && (fileArrListFiles = bVar.f19492f.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    long jM22920e = m22920e(file.getName());
                    if (jM22920e > 0 && jM22920e >= j11 && jM22920e <= j12) {
                        arrayList.add(file);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static AbstractC6346o m22919d() {
        b bVar = f19484c;
        return bVar == null ? new C6341j(f19485d) : new C6336e(bVar.f19489c).m22987M(f19484c.f19488b).m22988N(f19484c.f19490d).m22989O(f19484c.f19491e);
    }

    /* renamed from: e */
    public static long m22920e(String str) throws ParseException {
        if (str == null) {
            return 0L;
        }
        int iIndexOf = str.toLowerCase().indexOf(".cxlog");
        if ((iIndexOf > 0 ? str.substring(0, iIndexOf) : null) == null) {
            return 0L;
        }
        try {
            Date date = new SimpleDateFormat("yyyyMMdd", Locale.US).parse(str);
            if (date != null) {
                return date.getTime();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* renamed from: f */
    public static b.a m22921f(@NonNull Context context) {
        return new b.a(context);
    }
}
