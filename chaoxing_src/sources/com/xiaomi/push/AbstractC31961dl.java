package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.service.C32154ah;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import org.joda.time.DateTimeConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.dl */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31961dl extends C31873ae.a {

    /* renamed from: a */
    protected int f122317a;

    /* renamed from: a */
    protected Context f122318a;

    /* renamed from: a */
    public abstract EnumC32038gh mo129182a();

    /* renamed from: a */
    public boolean m129183a() {
        return C31958di.m129167a(this.f122318a, String.valueOf(mo128271a()), this.f122317a);
    }

    /* renamed from: b */
    public abstract String mo129184b();

    /* renamed from: b */
    public boolean m129185b() {
        return true;
    }

    /* renamed from: c */
    public boolean m129186c() {
        return false;
    }

    /* renamed from: c */
    private String m129180c() {
        return "dc_job_result_time_" + mo128271a();
    }

    /* renamed from: d */
    private String m129181d() {
        return "dc_job_result_" + mo128271a();
    }

    public AbstractC31961dl(Context context, int i11) {
        this.f122317a = i11;
        this.f122318a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strMo128444a;
        String strMo129184b = mo129184b();
        if (!TextUtils.isEmpty(strMo129184b)) {
            if (m129183a()) {
                AbstractC31818b.m128227a("DC run job mutual: " + mo128271a());
                return;
            }
            InterfaceC31955df interfaceC31955dfM129163a = C31956dg.m129162a().m129163a();
            if (interfaceC31955dfM129163a == null) {
                strMo128444a = "";
            } else {
                strMo128444a = interfaceC31955dfM129163a.mo128444a();
            }
            if (!TextUtils.isEmpty(strMo128444a) && m129185b()) {
                if (m129186c()) {
                    SharedPreferences sharedPreferences = this.f122318a.getSharedPreferences("mipush_extra", 0);
                    if (C31897bb.m128760a(strMo129184b).equals(sharedPreferences.getString(m129181d(), null))) {
                        long j11 = sharedPreferences.getLong(m129180c(), 0L);
                        int iM130809a = C32154ah.m130805a(this.f122318a).m130809a(EnumC32041gk.DCJobUploadRepeatedInterval.m129895a(), DateTimeConstants.SECONDS_PER_WEEK);
                        if ((System.currentTimeMillis() - j11) / 1000 < this.f122317a) {
                            return;
                        }
                        if ((System.currentTimeMillis() - j11) / 1000 < iM130809a) {
                            strMo129184b = "same_" + j11;
                        }
                    }
                }
                C32044gn c32044gn = new C32044gn();
                c32044gn.m129902a(strMo129184b);
                c32044gn.m129900a(System.currentTimeMillis());
                c32044gn.m129901a(mo129182a());
                m129179a(this.f122318a, c32044gn, strMo128444a);
            }
        }
    }

    /* renamed from: a */
    public static void m129178a(Context context, C32044gn c32044gn) {
        InterfaceC31955df interfaceC31955dfM129163a = C31956dg.m129162a().m129163a();
        String strMo128444a = interfaceC31955dfM129163a == null ? "" : interfaceC31955dfM129163a.mo128444a();
        if (TextUtils.isEmpty(strMo128444a) || TextUtils.isEmpty(c32044gn.m129903a())) {
            return;
        }
        m129179a(context, c32044gn, strMo128444a);
    }

    /* renamed from: a */
    private static void m129179a(Context context, C32044gn c32044gn, String str) {
        BufferedOutputStream bufferedOutputStream;
        RandomAccessFile randomAccessFile;
        byte[] bArrM129169b = C31958di.m129169b(str, C32073hp.m130448a(c32044gn));
        if (bArrM129169b == null || bArrM129169b.length == 0) {
            return;
        }
        synchronized (C31959dj.f122310a) {
            FileLock fileLock = null;
            BufferedOutputStream bufferedOutputStream2 = null;
            fileLock = null;
            fileLock = null;
            fileLock = null;
            try {
                File file = new File(context.getFilesDir(), "push_cdata.lock");
                C32217w.m131253a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    FileLock fileLockLock = randomAccessFile.getChannel().lock();
                    try {
                        File file2 = new File(context.getFilesDir(), "push_cdata.data");
                        if (C32216v.m131247a(file2)) {
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2, true));
                            try {
                                bufferedOutputStream.write(C32219y.m131262a(bArrM129169b.length));
                                bufferedOutputStream.write(bArrM129169b);
                                bufferedOutputStream.flush();
                                file2.setLastModified(0L);
                                bufferedOutputStream2 = bufferedOutputStream;
                            } catch (IOException e11) {
                                e = e11;
                                fileLock = fileLockLock;
                                try {
                                    e.printStackTrace();
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException unused) {
                                        }
                                    }
                                    C32217w.m131249a(bufferedOutputStream);
                                    C32217w.m131249a(randomAccessFile);
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    C32217w.m131249a(bufferedOutputStream);
                                    C32217w.m131249a(randomAccessFile);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                fileLock = fileLockLock;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                C32217w.m131249a(bufferedOutputStream);
                                C32217w.m131249a(randomAccessFile);
                                throw th;
                            }
                        }
                        if (fileLockLock != null && fileLockLock.isValid()) {
                            try {
                                fileLockLock.release();
                            } catch (IOException unused3) {
                            }
                        }
                        C32217w.m131249a(bufferedOutputStream2);
                    } catch (IOException e12) {
                        e = e12;
                        bufferedOutputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedOutputStream = null;
                    }
                } catch (IOException e13) {
                    e = e13;
                    bufferedOutputStream = null;
                } catch (Throwable th5) {
                    th = th5;
                    bufferedOutputStream = null;
                }
            } catch (IOException e14) {
                e = e14;
                bufferedOutputStream = null;
                randomAccessFile = null;
            } catch (Throwable th6) {
                th = th6;
                bufferedOutputStream = null;
                randomAccessFile = null;
            }
            C32217w.m131249a(randomAccessFile);
        }
    }
}
