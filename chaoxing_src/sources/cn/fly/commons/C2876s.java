package cn.fly.commons;

import android.os.Process;
import cn.fly.tools.FlyLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.Socket;

/* renamed from: cn.fly.commons.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2876s {
    /* renamed from: c */
    public static boolean m3649c() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        FileInputStream fileInputStream;
        String line;
        BufferedReader bufferedReader2 = null;
        try {
            File file = new File(C2870m.m3590a("006nlJflfmLen") + Process.myPid() + C2870m.m3590a("005nXfhZflEhk"));
            if (!file.exists() || file.length() <= 0) {
                fileInputStream = null;
            } else {
                fileInputStream = new FileInputStream(file);
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                    do {
                        try {
                            line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader2 = bufferedReader;
                            }
                        } catch (Exception unused) {
                            bufferedReader2 = bufferedReader;
                            C2875r.m3633a(bufferedReader2, fileInputStream);
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            C2875r.m3633a(bufferedReader, fileInputStream);
                            throw th;
                        }
                    } while (!line.contains(C2870m.m3590a("005.ghflfkfeOf")));
                    C2875r.m3633a(bufferedReader, fileInputStream);
                    return true;
                } catch (Exception unused2) {
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th = th3;
                }
            }
            C2875r.m3633a(bufferedReader2, fileInputStream);
            return false;
        } catch (Exception unused3) {
            fileInputStream = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            fileInputStream = null;
        }
    }

    /* renamed from: b */
    public static boolean m3648b() {
        File file;
        File[] fileArrListFiles;
        String[] strArr = {C2870m.m3590a("028nVfe[fkfni8fm>efinkNfhHlnOghflfkfe7f)jmhk*hGflff_h2fl"), C2870m.m3590a("031n0fe6fkfni,fm_efinkMfh ln.flMh2fnghflfkfeAf=fnhk_hCflff.hKfl"), C2870m.m3590a("030n!fe:fkfniPfm9efinkBfh-ln8ghflfkfeYf!jmIfNgl:hgk%fnhkfm"), C2870m.m3590a("034nTfeJfkfniCfm;efinkJfh%lniNfkhhghflfkfe>fLjmglOf9feglAhkNfnhkfm")};
        for (int i9 = 0; i9 < 4; i9++) {
            if (new File(strArr[i9]).exists()) {
                return true;
            }
        }
        try {
            file = new File(C2870m.m3590a("015n>fe+fkfniPfm7efinkGfhXl"));
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return false;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().startsWith(C2870m.m3590a("0123ghflfkfe9f5jmglVf(feglOhk"))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m3650d() throws Throwable {
        Socket socket = null;
        try {
            Socket socket2 = new Socket(C2870m.m3590a("009iSfmZefij@fmhkEk"), new int[]{27042, 27043}[0]);
            try {
                boolean zIsConnected = socket2.isConnected();
                try {
                    socket2.close();
                } catch (Exception unused) {
                }
                return zIsConnected;
            } catch (Exception unused2) {
                socket = socket2;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (Exception unused3) {
                    }
                }
                return false;
            } catch (Throwable th) {
                th = th;
                socket = socket2;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static boolean m3647a() {
        if (!m3648b() && !m3649c() && !m3650d()) {
            return false;
        }
        return true;
    }
}
