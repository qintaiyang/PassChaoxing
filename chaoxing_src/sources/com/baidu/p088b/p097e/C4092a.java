package com.baidu.p088b.p097e;

import android.content.Context;
import com.baidu.p088b.p091c.p093b.C4078c;
import com.baidu.p088b.p098f.C4096c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* renamed from: com.baidu.b.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4092a {

    /* renamed from: a */
    private Context f8414a;

    /* renamed from: b */
    private a f8415b;

    /* renamed from: com.baidu.b.e.a$a */
    public final class a {

        /* renamed from: b */
        private File f8417b;

        /* renamed from: c */
        private String f8418c;

        /* renamed from: d */
        private a f8419d;

        /* renamed from: e */
        private boolean f8420e = true;

        public a(File file) {
            this.f8417b = file;
            this.f8418c = file.getName();
        }

        /* renamed from: a */
        public a m9279a(File file) {
            if (this.f8420e) {
                throw new IllegalStateException("isolate session is not support");
            }
            ArrayList arrayList = new ArrayList();
            a aVarM9286d = this;
            do {
                arrayList.add(aVarM9286d.m9285c());
                aVarM9286d = aVarM9286d.m9286d();
            } while (aVarM9286d != null);
            int size = arrayList.size() - 1;
            while (size >= 0) {
                File file2 = new File(file, (String) arrayList.get(size));
                size--;
                file = file2;
            }
            return C4092a.this.new a(file);
        }

        public a(String str, a aVar) {
            this.f8418c = str;
            this.f8419d = aVar;
        }

        /* renamed from: a */
        public a m9280a(String str) {
            return C4092a.this.new a(str, this);
        }

        /* renamed from: b */
        public File m9284b() {
            File file = this.f8417b;
            if (file != null) {
                return file;
            }
            File file2 = this.f8419d == null ? new File(C4092a.this.m9277a(), this.f8418c) : new File(this.f8419d.m9284b(), this.f8418c);
            this.f8417b = file2;
            return file2;
        }

        /* renamed from: c */
        public String m9285c() {
            return this.f8418c;
        }

        /* renamed from: d */
        public a m9286d() {
            return this.f8419d;
        }

        /* renamed from: a */
        public String m9281a(String str, boolean z9) {
            return C4092a.m9273a(m9284b(), str, "UTF-8", z9);
        }

        /* renamed from: a */
        public void m9282a() {
            m9284b().mkdirs();
        }

        /* renamed from: a */
        public boolean m9283a(String str, String str2, boolean z9) {
            return C4092a.m9275a(m9284b(), str, str2, "UTF-8", z9);
        }
    }

    /* renamed from: a */
    public File m9277a() {
        return new File(this.f8414a.getApplicationInfo().dataDir);
    }

    /* renamed from: b */
    public synchronized a m9278b() {
        try {
            if (this.f8415b == null) {
                this.f8415b = new a(".cesium", null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f8415b;
    }

    /* renamed from: a */
    public static String m9273a(File file, String str, String str2, boolean z9) throws Throwable {
        FileInputStream fileInputStream;
        m9274a(file);
        File file2 = new File(file, str);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                fileInputStream = new FileInputStream(file2);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i9 = fileInputStream.read(bArr);
                        if (i9 <= 0) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr, 0, i9);
                    }
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    if (z9) {
                        byteArray = new C4078c().m9233b(byteArray);
                    }
                    String str3 = new String(byteArray, str2);
                    C4096c.m9300a(fileInputStream);
                    C4096c.m9300a(byteArrayOutputStream2);
                    return str3;
                } catch (Exception unused) {
                    byteArrayOutputStream = byteArrayOutputStream2;
                    C4096c.m9300a(fileInputStream);
                    C4096c.m9300a(byteArrayOutputStream);
                    return "";
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    C4096c.m9300a(fileInputStream);
                    C4096c.m9300a(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception unused2) {
                fileInputStream = null;
            } catch (Throwable th2) {
                fileInputStream = null;
                byteArrayOutputStream = byteArrayOutputStream2;
                th = th2;
            }
        } catch (Exception unused3) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    /* renamed from: c */
    private File m9276c() {
        return new File(m9277a(), ".cesium");
    }

    public C4092a(Context context) {
        this.f8414a = context;
        m9276c().mkdirs();
    }

    /* renamed from: a */
    public static void m9274a(File file) {
        file.mkdirs();
    }

    /* renamed from: a */
    public static boolean m9275a(File file, String str, String str2, String str3, boolean z9) throws Throwable {
        m9274a(file);
        File file2 = new File(file, str);
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
            try {
                if (z9) {
                    fileOutputStream2.write(new C4078c().m9232a(str2.getBytes()));
                } else {
                    fileOutputStream2.write(str2.getBytes(str3));
                }
                C4096c.m9300a(fileOutputStream2);
                return true;
            } catch (Exception unused) {
                fileOutputStream = fileOutputStream2;
                C4096c.m9300a(fileOutputStream);
                return false;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                C4096c.m9300a(fileOutputStream);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
