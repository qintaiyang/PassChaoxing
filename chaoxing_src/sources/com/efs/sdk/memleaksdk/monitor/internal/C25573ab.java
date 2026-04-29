package com.efs.sdk.memleaksdk.monitor.internal;

import android.system.Os;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Locale;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ab */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25573ab extends AbstractC25576ae {

    /* renamed from: b */
    private int f97389b = 0;

    /* renamed from: c */
    private int f97390c = 0;

    /* renamed from: c */
    public void m104454c() {
        this.f97389b = 0;
        this.f97390c = 0;
    }

    /* renamed from: e */
    private int m104451e() {
        File[] fileArrListFiles = new File("/proc/self/fd").listFiles();
        if (fileArrListFiles != null) {
            return fileArrListFiles.length;
        }
        return 0;
    }

    /* renamed from: f */
    private void m104452f() {
        File[] fileArrListFiles;
        FileOutputStream fileOutputStream;
        if (this.f97390c <= m104668a().getMaxOverThresholdCount() && (fileArrListFiles = new File("/proc/self/fd").listFiles()) != null) {
            C25661g.m104973b("UMonitor.Fd", "over threshold dump fd if need.");
            StringBuilder sb2 = new StringBuilder();
            for (File file : fileArrListFiles) {
                try {
                    sb2.append(Os.readlink(file.getPath()));
                    sb2.append(",");
                } catch (Throwable unused) {
                }
            }
            sb2.setLength(sb2.length() - 1);
            try {
                fileOutputStream = new FileOutputStream(C25659e.m104953a(C25659e.m104965e()), false);
                try {
                    fileOutputStream.write(sb2.toString().getBytes());
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                fileOutputStream = null;
            }
            C25663i.m104982a(fileOutputStream);
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25576ae
    /* renamed from: d */
    public String mo104455d() {
        return "reason_fd";
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25576ae
    /* renamed from: b */
    public boolean mo104453b() {
        int iM104451e = m104451e();
        if (iM104451e > m104668a().getFdThreshold() && iM104451e >= this.f97389b - 50) {
            int i11 = this.f97390c + 1;
            this.f97390c = i11;
            C25661g.m104975c("UMonitor.Fd", String.format(Locale.US, "match: overThresholdCount: %d, fdCount: %d", Integer.valueOf(i11), Integer.valueOf(iM104451e)));
            m104452f();
        } else {
            m104454c();
        }
        this.f97389b = iM104451e;
        if (this.f97390c < m104668a().getMaxOverThresholdCount()) {
            return false;
        }
        return true;
    }
}
