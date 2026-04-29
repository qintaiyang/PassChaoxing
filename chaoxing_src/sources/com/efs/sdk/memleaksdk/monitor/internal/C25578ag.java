package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Locale;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ag */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25578ag extends AbstractC25576ae {

    /* renamed from: b */
    private int f97394b = 0;

    /* renamed from: c */
    private int f97395c = 0;

    /* renamed from: c */
    public void m104458c() {
        this.f97394b = 0;
        this.f97395c = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    private void m104457e() {
        File[] fileArrListFiles;
        if (this.f97395c > m104668a().getMaxOverThresholdCount() || (fileArrListFiles = new File("/proc/self/task").listFiles()) == null) {
            return;
        }
        C25661g.m104973b("UMonitor.Thread", "over threshold dump thread");
        StringBuilder sb2 = new StringBuilder();
        int length = fileArrListFiles.length;
        int i11 = 0;
        while (true) {
            FileOutputStream fileOutputStream = null;
            if (i11 < length) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(fileArrListFiles[i11], "comm")));
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb2.append(line);
                            sb2.append(",");
                        }
                        C25663i.m104982a(bufferedReader);
                    } catch (Throwable unused) {
                        fileOutputStream = bufferedReader;
                        C25663i.m104982a(fileOutputStream);
                        i11++;
                    }
                } catch (Throwable unused2) {
                }
                i11++;
            } else {
                sb2.setLength(sb2.length() - 1);
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(C25659e.m104953a(C25659e.m104964d()), false);
                    try {
                        fileOutputStream2.write(sb2.toString().getBytes());
                        C25663i.m104982a(fileOutputStream2);
                        return;
                    } catch (Throwable unused3) {
                        fileOutputStream = fileOutputStream2;
                        C25663i.m104982a(fileOutputStream);
                        return;
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25576ae
    /* renamed from: b */
    public boolean mo104453b() {
        int i11 = C25579ah.f97400e.f97415a;
        if (i11 <= m104668a().getThreadThreshold() || i11 < this.f97394b - 50) {
            m104458c();
        } else {
            int i12 = this.f97395c + 1;
            this.f97395c = i12;
            C25661g.m104975c("UMonitor.Thread", String.format(Locale.US, "match: overThresholdCount: %d, threadCount: %d", Integer.valueOf(i12), Integer.valueOf(i11)));
            m104457e();
        }
        this.f97394b = i11;
        return this.f97395c > m104668a().getMaxOverThresholdCount();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25576ae
    /* renamed from: d */
    public String mo104455d() {
        return "reason_thread";
    }
}
