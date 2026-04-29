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
public class C2793s {
    /* renamed from: c */
    public static boolean m3378c() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        FileInputStream fileInputStream;
        String line;
        BufferedReader bufferedReader2 = null;
        try {
            File file = new File(C2787m.m3318a("006nlJflfmLen") + Process.myPid() + C2787m.m3318a("005nXfhZflEhk"));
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
                            C2792r.m3361a(bufferedReader2, fileInputStream);
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            C2792r.m3361a(bufferedReader, fileInputStream);
                            throw th;
                        }
                    } while (!line.contains(C2787m.m3318a("005.ghflfkfeOf")));
                    C2792r.m3361a(bufferedReader, fileInputStream);
                    return true;
                } catch (Exception unused2) {
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th = th3;
                }
            }
            C2792r.m3361a(bufferedReader2, fileInputStream);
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
    public static boolean m3377b() {
        File file;
        File[] fileArrListFiles;
        String[] strArr = {C2787m.m3318a("028nVfe[fkfni8fm>efinkNfhHlnOghflfkfe7f)jmhk*hGflff_h2fl"), C2787m.m3318a("031n0fe6fkfni,fm_efinkMfh ln.flMh2fnghflfkfeAf=fnhk_hCflff.hKfl"), C2787m.m3318a("030n!fe:fkfniPfm9efinkBfh-ln8ghflfkfeYf!jmIfNgl:hgk%fnhkfm"), C2787m.m3318a("034nTfeJfkfniCfm;efinkJfh%lniNfkhhghflfkfe>fLjmglOf9feglAhkNfnhkfm")};
        for (int i2 = 0; i2 < 4; i2++) {
            if (new File(strArr[i2]).exists()) {
                return true;
            }
        }
        try {
            file = new File(C2787m.m3318a("015n>fe+fkfniPfm7efinkGfhXl"));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return false;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().startsWith(C2787m.m3318a("0123ghflfkfe9f5jmglVf(feglOhk"))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m3379d() throws Throwable {
        Socket socket = null;
        try {
            Socket socket2 = new Socket(C2787m.m3318a("009iSfmZefij@fmhkEk"), new int[]{27042, 27043}[0]);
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
    public static boolean m3376a() {
        if (!m3377b() && !m3378c() && !m3379d()) {
            return false;
        }
        return true;
    }
}
