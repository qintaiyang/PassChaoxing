package com.coralline.sea01;

import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25339o implements InterfaceC25336n {

    /* renamed from: a */
    public final File f96435a;

    /* renamed from: b */
    public final String f96436b;

    /* renamed from: c */
    public final List<String> f96437c;

    /* renamed from: d */
    public String f96438d;

    @Override // com.coralline.sea01.InterfaceC25336n
    /* renamed from: a */
    public String mo103563a() {
        return this.f96438d;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    @Override // com.coralline.sea01.InterfaceC25336n
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] mo103564a(String str) throws Throwable {
        FileInputStream fileInputStream;
        String string;
        int length;
        byte[] bArr;
        File file = new File(this.f96435a.getAbsolutePath() + "/" + str);
        FileInputStream fileInputStream2 = null;
        if (!file.exists()) {
            this.f96438d = file.getAbsolutePath() + " not exists";
            return null;
        }
        try {
            length = (int) file.length();
            bArr = new byte[length];
            fileInputStream = new FileInputStream(file);
            try {
            } catch (Exception e11) {
                e = e11;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Exception e12) {
                        e = e12;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(file.getAbsolutePath());
                sb2.append(" read failed ");
                if (e != null) {
                }
                sb2.append(string);
                this.f96438d = sb2.toString();
                return null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e13) {
            e = e13;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
        if (length == fileInputStream.read(bArr)) {
            try {
                fileInputStream.close();
            } catch (Exception unused2) {
            }
            return bArr;
        }
        e = null;
        fileInputStream.close();
        StringBuilder sb22 = new StringBuilder();
        sb22.append(file.getAbsolutePath());
        sb22.append(" read failed ");
        if (e != null) {
            string = "";
        } else {
            StringBuilder sbM103473a = C25291a.m103473a(" : ");
            sbM103473a.append(e.getMessage());
            string = sbM103473a.toString();
        }
        sb22.append(string);
        this.f96438d = sb22.toString();
        return null;
    }

    @Override // com.coralline.sea01.InterfaceC25336n
    /* renamed from: b */
    public boolean mo103565b() {
        String absolutePath;
        StringBuilder sb2;
        String str = " not exists";
        if (this.f96435a.exists()) {
            if (C25337n0.m103570a(this.f96436b, false) == null) {
                sb2 = new StringBuilder();
                sb2.append(this.f96436b);
                str = " not found at share preference";
                sb2.append(str);
                this.f96438d = sb2.toString();
                return false;
            }
            Iterator<String> it = this.f96437c.iterator();
            while (it.hasNext()) {
                absolutePath = this.f96435a.getAbsolutePath() + "/" + it.next();
                if (!new File(absolutePath).exists()) {
                    sb2 = new StringBuilder();
                }
            }
            return true;
        }
        sb2 = new StringBuilder();
        absolutePath = this.f96435a.getAbsolutePath();
        sb2.append(absolutePath);
        sb2.append(str);
        this.f96438d = sb2.toString();
        return false;
    }

    @Override // com.coralline.sea01.InterfaceC25336n
    /* renamed from: c */
    public String mo103567c() {
        return C25337n0.m103570a(this.f96436b, false);
    }

    public C25339o(String str, String str2, List<String> list) {
        this.f96435a = new File(str);
        this.f96436b = str2;
        this.f96437c = list;
    }
}
