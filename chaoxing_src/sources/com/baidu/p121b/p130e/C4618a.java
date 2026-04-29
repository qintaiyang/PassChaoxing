package com.baidu.p121b.p130e;

import android.content.Context;
import com.baidu.p121b.p124c.p126b.C4604c;
import com.baidu.p121b.p131f.C4622c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* renamed from: com.baidu.b.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4618a {

    /* renamed from: a */
    private Context f10141a;

    /* renamed from: b */
    private a f10142b;

    /* renamed from: com.baidu.b.e.a$a */
    public final class a {

        /* renamed from: b */
        private File f10144b;

        /* renamed from: c */
        private String f10145c;

        /* renamed from: d */
        private a f10146d;

        /* renamed from: e */
        private boolean f10147e = true;

        public a(File file) {
            this.f10144b = file;
            this.f10145c = file.getName();
        }

        /* renamed from: a */
        public a m12560a(File file) {
            if (this.f10147e) {
                throw new IllegalStateException("isolate session is not support");
            }
            ArrayList arrayList = new ArrayList();
            a aVarM12567d = this;
            do {
                arrayList.add(aVarM12567d.m12566c());
                aVarM12567d = aVarM12567d.m12567d();
            } while (aVarM12567d != null);
            int size = arrayList.size() - 1;
            while (size >= 0) {
                File file2 = new File(file, (String) arrayList.get(size));
                size--;
                file = file2;
            }
            return C4618a.this.new a(file);
        }

        public a(String str, a aVar) {
            this.f10145c = str;
            this.f10146d = aVar;
        }

        /* renamed from: a */
        public a m12561a(String str) {
            return C4618a.this.new a(str, this);
        }

        /* renamed from: b */
        public File m12565b() {
            File file = this.f10144b;
            if (file != null) {
                return file;
            }
            File file2 = this.f10146d == null ? new File(C4618a.this.m12558a(), this.f10145c) : new File(this.f10146d.m12565b(), this.f10145c);
            this.f10144b = file2;
            return file2;
        }

        /* renamed from: c */
        public String m12566c() {
            return this.f10145c;
        }

        /* renamed from: d */
        public a m12567d() {
            return this.f10146d;
        }

        /* renamed from: a */
        public String m12562a(String str, boolean z11) {
            return C4618a.m12554a(m12565b(), str, "UTF-8", z11);
        }

        /* renamed from: a */
        public void m12563a() {
            m12565b().mkdirs();
        }

        /* renamed from: a */
        public boolean m12564a(String str, String str2, boolean z11) {
            return C4618a.m12556a(m12565b(), str, str2, "UTF-8", z11);
        }
    }

    /* renamed from: a */
    public File m12558a() {
        return new File(this.f10141a.getApplicationInfo().dataDir);
    }

    /* renamed from: b */
    public synchronized a m12559b() {
        try {
            if (this.f10142b == null) {
                this.f10142b = new a(".cesium", null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f10142b;
    }

    /* renamed from: a */
    public static String m12554a(File file, String str, String str2, boolean z11) throws Throwable {
        FileInputStream fileInputStream;
        m12555a(file);
        File file2 = new File(file, str);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                fileInputStream = new FileInputStream(file2);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i11 = fileInputStream.read(bArr);
                        if (i11 <= 0) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr, 0, i11);
                    }
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    if (z11) {
                        byteArray = new C4604c().m12514b(byteArray);
                    }
                    String str3 = new String(byteArray, str2);
                    C4622c.m12581a(fileInputStream);
                    C4622c.m12581a(byteArrayOutputStream2);
                    return str3;
                } catch (Exception unused) {
                    byteArrayOutputStream = byteArrayOutputStream2;
                    C4622c.m12581a(fileInputStream);
                    C4622c.m12581a(byteArrayOutputStream);
                    return "";
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    C4622c.m12581a(fileInputStream);
                    C4622c.m12581a(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception unused2) {
                fileInputStream = null;
            } catch (Throwable th3) {
                fileInputStream = null;
                byteArrayOutputStream = byteArrayOutputStream2;
                th = th3;
            }
        } catch (Exception unused3) {
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    /* renamed from: c */
    private File m12557c() {
        return new File(m12558a(), ".cesium");
    }

    public C4618a(Context context) {
        this.f10141a = context;
        m12557c().mkdirs();
    }

    /* renamed from: a */
    public static void m12555a(File file) {
        file.mkdirs();
    }

    /* renamed from: a */
    public static boolean m12556a(File file, String str, String str2, String str3, boolean z11) throws Throwable {
        m12555a(file);
        File file2 = new File(file, str);
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
            try {
                if (z11) {
                    fileOutputStream2.write(new C4604c().m12513a(str2.getBytes()));
                } else {
                    fileOutputStream2.write(str2.getBytes(str3));
                }
                C4622c.m12581a(fileOutputStream2);
                return true;
            } catch (Exception unused) {
                fileOutputStream = fileOutputStream2;
                C4622c.m12581a(fileOutputStream);
                return false;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                C4622c.m12581a(fileOutputStream);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
