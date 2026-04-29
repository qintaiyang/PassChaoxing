package cn.fly.tools.utils;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import cn.fly.commons.C3386m;
import cn.fly.commons.C3391r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p086b.C3448b;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;

/* renamed from: cn.fly.tools.utils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3518c {

    /* renamed from: a */
    private final Context f6102a;

    /* renamed from: b */
    private boolean m8234b() {
        String strValueOf;
        try {
            Object objInvokeStaticMethodNoThrow = ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(C3386m.m6881a("027fg[feflfmfkfefnfmhkfngngehkHkhZfhinflfm=lh.fl2kYfkXhUhk"), null), C3386m.m6881a("0034gl^hk"), "", "ro.build.tags");
            strValueOf = objInvokeStaticMethodNoThrow != null ? String.valueOf(objInvokeStaticMethodNoThrow) : null;
        } catch (Throwable unused) {
        }
        if (strValueOf == null || !strValueOf.contains(C3386m.m6881a("009kh^hk9kRjmgj>hOgehk"))) {
            if (!m8239g()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private boolean m8239g() {
        try {
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
        }
        if (new File(C3386m.m6881a("025nVhkgehkIkh@fh$nflln!gnfi1lhZflfihkTh3flfn7flFgj")).exists()) {
            return true;
        }
        String[] strArr = {C3386m.m6881a("012n_feXfkfni,fm_efin"), C3386m.m6881a("016nJfe*fkfniBfm5efin9hhfk:gn"), C3386m.m6881a("017n,feXfkfniNfm_efin0gkhhfkCgn"), C3386m.m6881a("006nNhkhhfkAgn"), C3386m.m6881a("008n=hkfiNnZhhfk6gn"), C3386m.m6881a("012n9hkgehkVkh%fh!n5hhfk*gn"), C3386m.m6881a("017n%hkgehk:kh4fh:nThhfkZgnKfn7hAgkPkn"), C3386m.m6881a("021nGhkgehkSkhPfhIn:hhfk'gn;gh.f$fk,i^hkGf<ghNhn"), C3386m.m6881a("016n*hkgehk+khQfh@nNhkfeFnUgkhhfk'gn"), C3386m.m6881a("025n,hkgehk4khDfh6nLfihkfl<nVhiOhUjmBghh(fejmflfmfmPkn"), C3386m.m6881a("013nFhkgehk(kh1fhCn.gkhhfkMgn"), C3386m.m6881a("013n.hkgehkQkhVfh)n?hkhhfkRgn"), C3386m.m6881a("012nLffChg^fefmflKn^hhfkKgn"), C3386m.m6881a("006nefejh"), C3386m.m6881a("005nNfe(fkf"), C3386m.m6881a("004n_fe+h2ff")};
        for (int i11 = 0; i11 < 16; i11++) {
            if (new File(strArr[i11], C3386m.m6881a("002Ehkfi")).exists()) {
                return true;
            }
        }
        for (int i12 = 0; i12 < 16; i12++) {
            if (new File(strArr[i12], C3386m.m6881a("007'hhfihkgehhfmgk")).exists()) {
                return true;
            }
        }
        for (int i13 = 0; i13 < 16; i13++) {
            if (new File(strArr[i13], C3386m.m6881a("006)fhBf$glfkhkgj")).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private boolean m8235c() {
        return "0".equals(C3448b.m7596a(this.f6102a).m7645a(C3386m.m6881a("020BflfmfnhhfmfmNkQfngh ifJhk3j3fn]i$fm3eEgj(hHfe")));
    }

    /* renamed from: d */
    private boolean m8236d() {
        String strM7645a = C3448b.m7596a(this.f6102a).m7645a(C3386m.m6881a("0255flfmfnhhfmfm6k6fnff^hWflfkghfk)h-fehhfmfmFkChkPkfkh"));
        if (strM7645a != null) {
            return TextUtils.equals(strM7645a.toLowerCase(), "orange") || TextUtils.equals(strM7645a.toLowerCase(), "red");
        }
        return false;
    }

    /* renamed from: e */
    private boolean m8237e() {
        String strM7645a = C3448b.m7596a(this.f6102a).m7645a(C3386m.m6881a("027Mflfmfnhhfmfm9k'fnffhhfh]hkfHfnfe1h)fffkVehLfjhkHkfkh"));
        return strM7645a != null && TextUtils.equals(C3386m.m6881a("008Afi[gi*fm0eFgj0hJfe"), strM7645a.toLowerCase());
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
    private boolean m8238f() {
        Object objM6932c;
        InputStream inputStream;
        ?? bufferedReader;
        int iMyPid = Process.myPid();
        StringBuilder sb2 = new StringBuilder();
        try {
            objM6932c = C3391r.m6932c(C3386m.m6881a("010efkYkh1nl)flfmTen") + (iMyPid + C3386m.m6881a("007n9fhfmfi;gk1hk")));
            try {
                inputStream = (InputStream) ReflectHelper.invokeInstanceMethodNoThrow(objM6932c, C3386m.m6881a("014=gl6hk%ggIgl4fi%k6gn<k4flZhf$fh"), null, new Object[0]);
                if (inputStream != null) {
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb2.append(line);
                                sb2.append("\n");
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    FlyLog.getInstance().m7920d(th);
                                    C3391r.m6924a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                                    if (objM6932c != null) {
                                    }
                                    return sb2.toString().contains(C3386m.m6881a("006-fh.f2glfkhkgj"));
                                } catch (Throwable th3) {
                                    C3391r.m6924a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                                    if (objM6932c != null) {
                                        ReflectHelper.invokeInstanceMethodNoThrow(objM6932c, C3386m.m6881a("007'fe*hMhkYk*flfmge"), null, new Object[0]);
                                    }
                                    throw th3;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader = 0;
                    }
                } else {
                    bufferedReader = 0;
                }
                C3391r.m6924a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                if (objM6932c != null) {
                    ReflectHelper.invokeInstanceMethodNoThrow(objM6932c, C3386m.m6881a("007'fe*hMhkYk*flfmge"), null, new Object[0]);
                }
            } catch (Throwable th5) {
                th = th5;
                inputStream = null;
                bufferedReader = inputStream;
                FlyLog.getInstance().m7920d(th);
                C3391r.m6924a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                if (objM6932c != null) {
                    ReflectHelper.invokeInstanceMethodNoThrow(objM6932c, C3386m.m6881a("007'fe*hMhkYk*flfmge"), null, new Object[0]);
                }
                return sb2.toString().contains(C3386m.m6881a("006-fh.f2glfkhkgj"));
            }
        } catch (Throwable th6) {
            th = th6;
            objM6932c = null;
            inputStream = null;
        }
        return sb2.toString().contains(C3386m.m6881a("006-fh.f2glfkhkgj"));
    }

    /* renamed from: a */
    public String m8240a() {
        StringBuilder sb2 = new StringBuilder("");
        try {
            if (m8236d()) {
                sb2.append("1");
            } else {
                sb2.append("0");
            }
            if (m8237e()) {
                sb2.append("1");
            } else {
                sb2.append("0");
            }
            if (m8235c()) {
                sb2.append("1");
            } else {
                sb2.append("0");
            }
            if (m8234b()) {
                sb2.append("1");
            } else {
                sb2.append("0");
            }
            if (m8238f()) {
                sb2.append("1");
            } else {
                sb2.append("0");
            }
        } catch (Throwable unused) {
        }
        return sb2.toString();
    }

    public C3518c(Context context) {
        this.f6102a = context;
    }
}
