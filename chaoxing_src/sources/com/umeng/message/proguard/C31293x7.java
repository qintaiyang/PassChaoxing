package com.umeng.message.proguard;

import android.app.Application;
import android.os.Handler;
import android.os.Message;
import androidx.exifinterface.media.ExifInterface;
import com.liulishuo.okdownload.core.download.C28841g;
import com.umeng.message.common.UPLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.x7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31293x7 implements Handler.Callback {

    /* renamed from: a */
    public long f120358a = 0;

    /* renamed from: b */
    public PrintWriter f120359b;

    /* renamed from: c */
    public final SimpleDateFormat f120360c;

    /* renamed from: d */
    public final SimpleDateFormat f120361d;

    /* renamed from: e */
    public final File f120362e;

    /* renamed from: f */
    public final String f120363f;

    /* renamed from: g */
    public final /* synthetic */ C31294x8 f120364g;

    public C31293x7(C31294x8 c31294x8) {
        this.f120364g = c31294x8;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
        this.f120360c = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault());
        this.f120361d = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getDefault());
        Application applicationM126914a = AbstractC31313z5.m126914a();
        this.f120362e = new File(applicationM126914a.getFilesDir(), ".upush_log");
        String strM126867b = AbstractC31273v9.m126867b(applicationM126914a);
        this.f120363f = strM126867b;
        int iLastIndexOf = strM126867b.lastIndexOf(Constants.COLON_SEPARATOR);
        if (iLastIndexOf <= -1) {
            this.f120363f = "";
            return;
        }
        this.f120363f = strM126867b.substring(iLastIndexOf + 1) + "_";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i11;
        try {
            i11 = message.what;
        } catch (Throwable th2) {
            UPLog.m126625e("Log", th2);
        }
        if (i11 != 1) {
            if (i11 == 2) {
                PrintWriter printWriter = this.f120359b;
                if (printWriter != null) {
                    try {
                        printWriter.close();
                    } catch (Throwable th3) {
                        UPLog.m126625e("Log", th3);
                    }
                }
                this.f120359b = null;
                long jCurrentTimeMillis = (System.currentTimeMillis() / 86400000) * 86400000;
                if (Math.abs(jCurrentTimeMillis - this.f120358a) > 86400000) {
                    this.f120358a = jCurrentTimeMillis;
                    File[] fileArrListFiles = this.f120362e.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file : fileArrListFiles) {
                            long jLastModified = file.lastModified() / 86400000;
                            Long.signum(jLastModified);
                            if (Math.abs(jCurrentTimeMillis - (jLastModified * 86400000)) > 86400000) {
                                file.delete();
                            }
                        }
                    }
                }
                return true;
            }
            return true;
        }
        try {
            if (!this.f120362e.exists()) {
                this.f120362e.mkdirs();
            }
            C31288x2 c31288x2 = (C31288x2) message.obj;
            String str = this.f120363f + this.f120360c.format(Long.valueOf(c31288x2.f120351c));
            int i12 = c31288x2.f120352d;
            String str2 = this.f120361d.format(Long.valueOf(c31288x2.f120351c)) + " " + c31288x2.f120353e + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c31288x2.f120354f + " " + (i12 == 3 ? "D" : i12 == 4 ? "I" : i12 == 5 ? ExifInterface.LONGITUDE_WEST : i12 == 6 ? ExifInterface.LONGITUDE_EAST : "U") + " " + c31288x2.f120349a + " " + c31288x2.f120350b;
            File file2 = new File(this.f120362e, str.concat(".log"));
            if (file2.exists() && file2.length() + str2.length() > C28841g.f108546e) {
                File file3 = new File(this.f120362e, str.concat(".bak"));
                if (file3.exists()) {
                    file3.delete();
                }
                file2.renameTo(file3);
                file2.delete();
            }
            if (!file2.exists()) {
                PrintWriter printWriter2 = this.f120359b;
                if (printWriter2 != null) {
                    try {
                        printWriter2.close();
                    } catch (Throwable th4) {
                        UPLog.m126625e("Log", th4);
                    }
                }
                this.f120359b = null;
            }
            if (this.f120359b == null) {
                this.f120359b = new PrintWriter(new FileWriter(file2, true));
            }
            this.f120359b.println(str2);
            this.f120359b.flush();
            this.f120364g.m126889a().removeMessages(2);
            this.f120364g.m126889a().sendEmptyMessageDelayed(2, 5000L);
        } catch (Throwable th5) {
            UPLog.m126625e("Log", th5);
            PrintWriter printWriter3 = this.f120359b;
            if (printWriter3 != null) {
                try {
                    printWriter3.close();
                } catch (Throwable th6) {
                    UPLog.m126625e("Log", th6);
                }
            }
            this.f120359b = null;
        }
        return true;
        UPLog.m126625e("Log", th2);
        return true;
    }
}
