package com.ksy.statlibrary.util;

import android.util.Log;
import io.noties.markwon.image.C34306j;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Cpu {
    static final String SYSTEM_CPU_REGEX = "((?i)(sys(tem)?\\s+[0-9]{1,2}(\\.[0-9]{1,2})?\\%))|([0-9]{1,2}\\.[0-9]{1,2}\\%\\s+(?i)(sys(tem)?))";
    static final String USER_CPU_REGEX = "((?i)(use?r\\s+[0-9]{1,2}(\\.[0-9]{1,2})?\\%))|([0-9]{1,2}\\.[0-9]{1,2}\\%\\s+(?i)(use?r))";
    private String m_Package;
    public String m_sProcessCpuUsage;
    private String m_sTopResults = null;
    private float m_fIdleCpuUsage = 0.0f;
    private float m_fSystemCpuUsage = 0.0f;
    private float m_fUserCpuUsage = 0.0f;

    public Cpu() {
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void getCPUInfo() throws Throwable {
        Throwable th2;
        BufferedReader bufferedReader;
        IOException e11;
        StringBuilder sb2;
        this.m_sTopResults = "";
        BufferedReader bufferedReader2 = null;
        try {
            try {
                Process processExec = Runtime.getRuntime().exec("top -n 1 -d 1");
                new String();
                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                try {
                    if (this.m_Package != null) {
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                if (line.indexOf(this.m_Package) >= 0) {
                                    this.m_sTopResults = line;
                                    break;
                                }
                            }
                        }
                    } else {
                        Log.e(Constants.LOG_TAG, "m_Package is  null ");
                    }
                    try {
                        bufferedReader.close();
                    } catch (IOException e12) {
                        e = e12;
                        sb2 = new StringBuilder();
                        sb2.append("exp 22 = ");
                        sb2.append(e);
                        Log.e(Constants.LOG_TAG, sb2.toString());
                    }
                } catch (IOException e13) {
                    e11 = e13;
                    Log.e(Constants.LOG_TAG, "exp 11 = " + e11);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e14) {
                            e = e14;
                            sb2 = new StringBuilder();
                            sb2.append("exp 22 = ");
                            sb2.append(e);
                            Log.e(Constants.LOG_TAG, sb2.toString());
                        }
                    }
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (0 != 0) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e15) {
                        Log.e(Constants.LOG_TAG, "exp 22 = " + e15);
                    }
                }
                throw th2;
            }
        } catch (IOException e16) {
            bufferedReader = null;
            e11 = e16;
        } catch (Throwable th4) {
            th2 = th4;
            if (0 != 0) {
            }
            throw th2;
        }
    }

    public float getIdle() {
        return this.m_fIdleCpuUsage;
    }

    public String getProcessCpuUsage() {
        return this.m_sProcessCpuUsage;
    }

    public float getSystemUsage() {
        return this.m_fSystemCpuUsage;
    }

    public float getUserUsage() {
        return this.m_fUserCpuUsage;
    }

    public String summaryString() {
        return ((("CPU Information: \n") + "User CPU utilized: " + this.m_fUserCpuUsage + "%\n") + "System CPU utilized: " + this.m_fSystemCpuUsage + "%\n") + "Idle CPU: " + this.m_fIdleCpuUsage + "%\n";
    }

    public void parseTopResults() throws Throwable {
        String[] strArrSplit;
        getCPUInfo();
        String str = this.m_sTopResults;
        if (str != null && (strArrSplit = str.split(" ")) != null && strArrSplit.length > 0) {
            for (String str2 : strArrSplit) {
                if (str2.indexOf(C34306j.f129810a) > 0) {
                    this.m_sProcessCpuUsage = str2;
                    this.m_sProcessCpuUsage = str2.replaceAll(C34306j.f129810a, "");
                    return;
                }
            }
        }
    }

    public Cpu(String str) {
        this.m_Package = str;
    }
}
