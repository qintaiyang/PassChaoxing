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
public class C3392s {
    /* renamed from: c */
    public static boolean m6940c() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        FileInputStream fileInputStream;
        String line;
        BufferedReader bufferedReader2 = null;
        try {
            File file = new File(C3386m.m6881a("006nlJflfmLen") + Process.myPid() + C3386m.m6881a("005nXfhZflEhk"));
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
                            C3391r.m6924a(bufferedReader2, fileInputStream);
                            return false;
                        } catch (Throwable th3) {
                            th2 = th3;
                            C3391r.m6924a(bufferedReader, fileInputStream);
                            throw th2;
                        }
                    } while (!line.contains(C3386m.m6881a("005.ghflfkfeOf")));
                    C3391r.m6924a(bufferedReader, fileInputStream);
                    return true;
                } catch (Exception unused2) {
                } catch (Throwable th4) {
                    bufferedReader = null;
                    th2 = th4;
                }
            }
            C3391r.m6924a(bufferedReader2, fileInputStream);
            return false;
        } catch (Exception unused3) {
            fileInputStream = null;
        } catch (Throwable th5) {
            bufferedReader = null;
            th2 = th5;
            fileInputStream = null;
        }
    }

    /* renamed from: b */
    public static boolean m6939b() {
        File file;
        File[] fileArrListFiles;
        String[] strArr = {C3386m.m6881a("028nVfe[fkfni8fm>efinkNfhHlnOghflfkfe7f)jmhk*hGflff_h2fl"), C3386m.m6881a("031n0fe6fkfni,fm_efinkMfh ln.flMh2fnghflfkfeAf=fnhk_hCflff.hKfl"), C3386m.m6881a("030n!fe:fkfniPfm9efinkBfh-ln8ghflfkfeYf!jmIfNgl:hgk%fnhkfm"), C3386m.m6881a("034nTfeJfkfniCfm;efinkJfh%lniNfkhhghflfkfe>fLjmglOf9feglAhkNfnhkfm")};
        for (int i11 = 0; i11 < 4; i11++) {
            if (new File(strArr[i11]).exists()) {
                return true;
            }
        }
        try {
            file = new File(C3386m.m6881a("015n>fe+fkfniPfm7efinkGfhXl"));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return false;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().startsWith(C3386m.m6881a("0123ghflfkfe9f5jmglVf(feglOhk"))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m6941d() throws Throwable {
        Socket socket = null;
        try {
            Socket socket2 = new Socket(C3386m.m6881a("009iSfmZefij@fmhkEk"), new int[]{27042, 27043}[0]);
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
            } catch (Throwable th2) {
                th = th2;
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
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static boolean m6938a() {
        if (!m6939b() && !m6940c() && !m6941d()) {
            return false;
        }
        return true;
    }
}
