package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.service.C32154ah;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.dn */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31963dn extends C31873ae.a {

    /* renamed from: a */
    private Context f122319a;

    /* renamed from: a */
    private SharedPreferences f122320a;

    /* renamed from: a */
    private C32154ah f122321a;

    @Override // com.xiaomi.push.C31873ae.a
    /* renamed from: a */
    public String mo128271a() {
        return "1";
    }

    /* renamed from: a */
    private boolean m129190a() {
        if (C31889au.m128684d(this.f122319a)) {
            return false;
        }
        if ((C31889au.m128686f(this.f122319a) || C31889au.m128685e(this.f122319a)) && !m129192c()) {
            return true;
        }
        return (C31889au.m128687g(this.f122319a) && !m129191b()) || C31889au.m128688h(this.f122319a);
    }

    /* renamed from: b */
    private boolean m129191b() {
        if (!this.f122321a.m130817a(EnumC32041gk.Upload3GSwitch.m129895a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f122320a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f122321a.m130809a(EnumC32041gk.Upload3GFrequency.m129895a(), 432000)));
    }

    /* renamed from: c */
    private boolean m129192c() {
        if (!this.f122321a.m130817a(EnumC32041gk.Upload4GSwitch.m129895a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f122320a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f122321a.m130809a(EnumC32041gk.Upload4GFrequency.m129895a(), 259200)));
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        File file = new File(this.f122319a.getFilesDir(), "push_cdata.data");
        if (!C31889au.m128683c(this.f122319a)) {
            if (file.length() > 1863680) {
                file.delete();
                return;
            }
            return;
        }
        if (!m129190a() && file.exists()) {
            List<C32044gn> listM129187a = m129187a(file);
            if (!C32220z.m131263a(listM129187a)) {
                int size = listM129187a.size();
                if (size > 4000) {
                    listM129187a = listM129187a.subList(size - 4000, size);
                }
                C32055gy c32055gy = new C32055gy();
                c32055gy.m130094a(listM129187a);
                byte[] bArrM131255a = C32217w.m131255a(C32073hp.m130448a(c32055gy));
                C32062he c32062he = new C32062he("-1", false);
                c32062he.m130199c(EnumC32046gp.DataCollection.f123192a);
                c32062he.m130186a(bArrM131255a);
                InterfaceC31955df interfaceC31955dfM129163a = C31956dg.m129162a().m129163a();
                if (interfaceC31955dfM129163a != null) {
                    interfaceC31955dfM129163a.mo128445a(c32062he, EnumC32036gf.Notification, null);
                }
                m129188a();
            }
            file.delete();
        }
    }

    public C31963dn(Context context) {
        this.f122319a = context;
        this.f122320a = context.getSharedPreferences("mipush_extra", 0);
        this.f122321a = C32154ah.m130805a(context);
    }

    /* renamed from: a */
    private void m129188a() {
        SharedPreferences.Editor editorEdit = this.f122320a.edit();
        editorEdit.putLong("last_upload_data_timestamp", System.currentTimeMillis() / 1000);
        editorEdit.commit();
    }

    /* renamed from: a */
    private List<C32044gn> m129187a(File file) {
        FileInputStream fileInputStream;
        RandomAccessFile randomAccessFile;
        FileLock fileLockLock;
        InterfaceC31955df interfaceC31955dfM129163a = C31956dg.m129162a().m129163a();
        String strMo128444a = interfaceC31955dfM129163a == null ? "" : interfaceC31955dfM129163a.mo128444a();
        FileLock fileLock = null;
        if (TextUtils.isEmpty(strMo128444a)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        synchronized (C31959dj.f122310a) {
            try {
                try {
                    File file2 = new File(this.f122319a.getFilesDir(), "push_cdata.lock");
                    C32217w.m131253a(file2);
                    randomAccessFile = new RandomAccessFile(file2, "rw");
                    try {
                        fileLockLock = randomAccessFile.getChannel().lock();
                        try {
                            fileInputStream = new FileInputStream(file);
                            while (fileInputStream.read(bArr) == 4) {
                                try {
                                    int iM131261a = C32219y.m131261a(bArr);
                                    byte[] bArr2 = new byte[iM131261a];
                                    if (fileInputStream.read(bArr2) != iM131261a) {
                                        break;
                                    }
                                    byte[] bArrM129168a = C31958di.m129168a(strMo128444a, bArr2);
                                    if (bArrM129168a != null && bArrM129168a.length != 0) {
                                        C32044gn c32044gn = new C32044gn();
                                        C32073hp.m130447a(c32044gn, bArrM129168a);
                                        arrayList.add(c32044gn);
                                        m129189a(c32044gn);
                                    }
                                } catch (Exception unused) {
                                    fileLock = fileLockLock;
                                    if (fileLock != null && fileLock.isValid()) {
                                        fileLock.release();
                                    }
                                    C32217w.m131249a((Closeable) fileInputStream);
                                    C32217w.m131249a(randomAccessFile);
                                    return arrayList;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileLock = fileLockLock;
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    C32217w.m131249a((Closeable) fileInputStream);
                                    C32217w.m131249a(randomAccessFile);
                                    throw th;
                                }
                            }
                        } catch (Exception unused3) {
                            fileInputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            fileInputStream = null;
                        }
                    } catch (Exception unused4) {
                        fileInputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        fileInputStream = null;
                    }
                } catch (Exception unused5) {
                    randomAccessFile = null;
                    fileInputStream = null;
                } catch (Throwable th5) {
                    th = th5;
                    randomAccessFile = null;
                    fileInputStream = null;
                }
                if (fileLockLock != null && fileLockLock.isValid()) {
                    fileLockLock.release();
                }
            } catch (IOException unused6) {
            }
            C32217w.m131249a((Closeable) fileInputStream);
            C32217w.m131249a(randomAccessFile);
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m129189a(C32044gn c32044gn) {
        if (c32044gn.f123119a != EnumC32038gh.AppInstallList || c32044gn.f123120a.startsWith("same_")) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f122320a.edit();
        editorEdit.putLong("dc_job_result_time_4", c32044gn.f123118a);
        editorEdit.putString("dc_job_result_4", C31897bb.m128760a(c32044gn.f123120a));
        editorEdit.commit();
    }
}
