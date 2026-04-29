package cn.fly.tools.utils;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import cn.fly.commons.C2870m;
import cn.fly.commons.C2875r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p053b.C2932b;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;

/* renamed from: cn.fly.tools.utils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3002c {

    /* renamed from: a */
    private final Context f4395a;

    /* renamed from: b */
    private boolean m4943b() {
        String strValueOf;
        try {
            Object objInvokeStaticMethodNoThrow = ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(C2870m.m3590a("027fg[feflfmfkfefnfmhkfngngehkHkhZfhinflfm=lh.fl2kYfkXhUhk"), null), C2870m.m3590a("0034gl^hk"), "", "ro.build.tags");
            strValueOf = objInvokeStaticMethodNoThrow != null ? String.valueOf(objInvokeStaticMethodNoThrow) : null;
        } catch (Throwable unused) {
        }
        if (strValueOf == null || !strValueOf.contains(C2870m.m3590a("009kh^hk9kRjmgj>hOgehk"))) {
            if (!m4948g()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private boolean m4948g() {
        try {
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
        }
        if (new File(C2870m.m3590a("025nVhkgehkIkh@fh$nflln!gnfi1lhZflfihkTh3flfn7flFgj")).exists()) {
            return true;
        }
        String[] strArr = {C2870m.m3590a("012n_feXfkfni,fm_efin"), C2870m.m3590a("016nJfe*fkfniBfm5efin9hhfk:gn"), C2870m.m3590a("017n,feXfkfniNfm_efin0gkhhfkCgn"), C2870m.m3590a("006nNhkhhfkAgn"), C2870m.m3590a("008n=hkfiNnZhhfk6gn"), C2870m.m3590a("012n9hkgehkVkh%fh!n5hhfk*gn"), C2870m.m3590a("017n%hkgehk:kh4fh:nThhfkZgnKfn7hAgkPkn"), C2870m.m3590a("021nGhkgehkSkhPfhIn:hhfk'gn;gh.f$fk,i^hkGf<ghNhn"), C2870m.m3590a("016n*hkgehk+khQfh@nNhkfeFnUgkhhfk'gn"), C2870m.m3590a("025n,hkgehk4khDfh6nLfihkfl<nVhiOhUjmBghh(fejmflfmfmPkn"), C2870m.m3590a("013nFhkgehk(kh1fhCn.gkhhfkMgn"), C2870m.m3590a("013n.hkgehkQkhVfh)n?hkhhfkRgn"), C2870m.m3590a("012nLffChg^fefmflKn^hhfkKgn"), C2870m.m3590a("006nefejh"), C2870m.m3590a("005nNfe(fkf"), C2870m.m3590a("004n_fe+h2ff")};
        for (int i9 = 0; i9 < 16; i9++) {
            if (new File(strArr[i9], C2870m.m3590a("002Ehkfi")).exists()) {
                return true;
            }
        }
        for (int i10 = 0; i10 < 16; i10++) {
            if (new File(strArr[i10], C2870m.m3590a("007'hhfihkgehhfmgk")).exists()) {
                return true;
            }
        }
        for (int i11 = 0; i11 < 16; i11++) {
            if (new File(strArr[i11], C2870m.m3590a("006)fhBf$glfkhkgj")).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private boolean m4944c() {
        return "0".equals(C2932b.m4305a(this.f4395a).m4354a(C2870m.m3590a("020BflfmfnhhfmfmNkQfngh ifJhk3j3fn]i$fm3eEgj(hHfe")));
    }

    /* renamed from: d */
    private boolean m4945d() {
        String strM4354a = C2932b.m4305a(this.f4395a).m4354a(C2870m.m3590a("0255flfmfnhhfmfm6k6fnff^hWflfkghfk)h-fehhfmfmFkChkPkfkh"));
        if (strM4354a != null) {
            return TextUtils.equals(strM4354a.toLowerCase(), "orange") || TextUtils.equals(strM4354a.toLowerCase(), "red");
        }
        return false;
    }

    /* renamed from: e */
    private boolean m4946e() {
        String strM4354a = C2932b.m4305a(this.f4395a).m4354a(C2870m.m3590a("027Mflfmfnhhfmfm9k'fnffhhfh]hkfHfnfe1h)fffkVehLfjhkHkfkh"));
        return strM4354a != null && TextUtils.equals(C2870m.m3590a("008Afi[gi*fm0eFgj0hJfe"), strM4354a.toLowerCase());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m4947f() {
        Object objM3641c;
        InputStream inputStream;
        ?? bufferedReader;
        int iMyPid = Process.myPid();
        StringBuilder sb = new StringBuilder();
        try {
            objM3641c = C2875r.m3641c(C2870m.m3590a("010efkYkh1nl)flfmTen") + (iMyPid + C2870m.m3590a("007n9fhfmfi;gk1hk")));
            try {
                inputStream = (InputStream) ReflectHelper.invokeInstanceMethodNoThrow(objM3641c, C2870m.m3590a("014=gl6hk%ggIgl4fi%k6gn<k4flZhf$fh"), null, new Object[0]);
                if (inputStream != null) {
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                                sb.append("\n");
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    FlyLog.getInstance().m4629d(th);
                                    C2875r.m3633a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                                    if (objM3641c != null) {
                                    }
                                    return sb.toString().contains(C2870m.m3590a("006-fh.f2glfkhkgj"));
                                } catch (Throwable th2) {
                                    C2875r.m3633a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                                    if (objM3641c != null) {
                                        ReflectHelper.invokeInstanceMethodNoThrow(objM3641c, C2870m.m3590a("007'fe*hMhkYk*flfmge"), null, new Object[0]);
                                    }
                                    throw th2;
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = 0;
                    }
                } else {
                    bufferedReader = 0;
                }
                C2875r.m3633a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                if (objM3641c != null) {
                    ReflectHelper.invokeInstanceMethodNoThrow(objM3641c, C2870m.m3590a("007'fe*hMhkYk*flfmge"), null, new Object[0]);
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
                bufferedReader = inputStream;
                FlyLog.getInstance().m4629d(th);
                C2875r.m3633a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                if (objM3641c != null) {
                    ReflectHelper.invokeInstanceMethodNoThrow(objM3641c, C2870m.m3590a("007'fe*hMhkYk*flfmge"), null, new Object[0]);
                }
                return sb.toString().contains(C2870m.m3590a("006-fh.f2glfkhkgj"));
            }
        } catch (Throwable th5) {
            th = th5;
            objM3641c = null;
            inputStream = null;
        }
        return sb.toString().contains(C2870m.m3590a("006-fh.f2glfkhkgj"));
    }

    /* renamed from: a */
    public String m4949a() {
        StringBuilder sb = new StringBuilder("");
        try {
            if (m4945d()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
            if (m4946e()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
            if (m4944c()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
            if (m4943b()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
            if (m4947f()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    public C3002c(Context context) {
        this.f4395a = context;
    }
}
