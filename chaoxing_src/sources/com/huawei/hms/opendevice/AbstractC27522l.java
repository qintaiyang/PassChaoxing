package com.huawei.hms.opendevice;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.android.hms.openid.C27224R;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.IOUtils;
import com.huawei.secure.android.common.encrypt.utils.BaseKeyUtil;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.RootKeyUtil;
import com.huawei.secure.android.common.encrypt.utils.WorkKeyCryptUtil;
import com.huawei.secure.android.common.util.IOUtil;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.opendevice.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27522l {

    /* renamed from: a */
    private static final String f103468a = "l";

    /* renamed from: b */
    private static Map<String, String> f103469b = new HashMap();

    /* renamed from: c */
    private static final Object f103470c = new Object();

    /* renamed from: a */
    private static byte[] m110671a(String str, String str2, String str3, String str4) {
        return Build.VERSION.SDK_INT >= 26 ? BaseKeyUtil.exportRootKey(str, str2, str3, str4, 32, true) : BaseKeyUtil.exportRootKey(str, str2, str3, str4, 32, false);
    }

    /* renamed from: b */
    private static byte[] m110675b() {
        return m110671a(m110678d(), m110680e(), m110676c(), m110683g());
    }

    /* renamed from: c */
    public static void m110677c(Context context) {
        synchronized (f103470c) {
            try {
                m110679d(context.getApplicationContext());
                if (m110685i()) {
                    HMSLog.m112536i(f103468a, "The local secret is already in separate file mode.");
                    return;
                }
                File file = new File(AbstractC27515e.m110641c(context.getApplicationContext()) + "/shared_prefs/LocalAvengers.xml");
                if (file.exists()) {
                    IOUtil.deleteSecure(file);
                    HMSLog.m112536i(f103468a, "destroy C, delete file LocalAvengers.xml.");
                }
                byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(32);
                byte[] bArrGenerateSecureRandom2 = EncryptUtil.generateSecureRandom(32);
                byte[] bArrGenerateSecureRandom3 = EncryptUtil.generateSecureRandom(32);
                byte[] bArrGenerateSecureRandom4 = EncryptUtil.generateSecureRandom(32);
                String strM110635a = AbstractC27514d.m110635a(bArrGenerateSecureRandom);
                String strM110635a2 = AbstractC27514d.m110635a(bArrGenerateSecureRandom2);
                String strM110635a3 = AbstractC27514d.m110635a(bArrGenerateSecureRandom3);
                String strM110635a4 = AbstractC27514d.m110635a(bArrGenerateSecureRandom4);
                m110669a(strM110635a, strM110635a2, strM110635a3, strM110635a4, WorkKeyCryptUtil.encryptWorkKey(AbstractC27514d.m110635a(EncryptUtil.generateSecureRandom(32)), m110671a(strM110635a, strM110635a2, strM110635a3, strM110635a4)), context);
                HMSLog.m112536i(f103468a, "generate D.");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    private static void m110679d(Context context) throws Throwable {
        if (m110685i()) {
            HMSLog.m112536i(f103468a, "secretKeyCache not empty.");
            return;
        }
        f103469b.clear();
        String strM110641c = AbstractC27515e.m110641c(context);
        if (TextUtils.isEmpty(strM110641c)) {
            return;
        }
        String strM110686a = AbstractC27523m.m110686a(strM110641c + "/files/math/m");
        String strM110686a2 = AbstractC27523m.m110686a(strM110641c + "/files/panda/p");
        String strM110686a3 = AbstractC27523m.m110686a(strM110641c + "/files/panda/d");
        String strM110686a4 = AbstractC27523m.m110686a(strM110641c + "/files/math/t");
        String strM110686a5 = AbstractC27523m.m110686a(strM110641c + "/files/s");
        if (C27524n.m110688a(strM110686a, strM110686a2, strM110686a3, strM110686a4, strM110686a5)) {
            f103469b.put(NBSSpanMetricUnit.Minute, strM110686a);
            f103469b.put("p", strM110686a2);
            f103469b.put("d", strM110686a3);
            f103469b.put("t", strM110686a4);
            f103469b.put("s", strM110686a5);
        }
    }

    /* renamed from: e */
    private static synchronized String m110681e(Context context) {
        String strDecryptWorkKey = WorkKeyCryptUtil.decryptWorkKey(m110682f(), m110675b());
        if (C27524n.m110688a(strDecryptWorkKey)) {
            HMSLog.m112536i(f103468a, "keyS has been upgraded, no require operate again.");
            return strDecryptWorkKey;
        }
        String strDecryptWorkKey2 = WorkKeyCryptUtil.decryptWorkKey(m110682f(), m110684h());
        if (C27524n.m110688a(strDecryptWorkKey2)) {
            HMSLog.m112536i(f103468a, "keyS is encrypt by RootKeyUtil, upgrade encrypt mode.");
            m110667a(WorkKeyCryptUtil.encryptWorkKey(strDecryptWorkKey2, m110675b()), context);
            return strDecryptWorkKey2;
        }
        String strDecryptWorkKey3 = WorkKeyCryptUtil.decryptWorkKey(m110682f(), BaseKeyUtil.exportRootKey(m110678d(), m110680e(), m110676c(), m110683g(), 32, false));
        if (!C27524n.m110688a(strDecryptWorkKey3)) {
            HMSLog.m112534e(f103468a, "all mode unable to decrypt root key.");
            return "";
        }
        HMSLog.m112536i(f103468a, "keyS is encrypt by ExportRootKey with sha1, upgrade encrypt mode to sha256.");
        m110667a(WorkKeyCryptUtil.encryptWorkKey(strDecryptWorkKey3, m110675b()), context);
        return strDecryptWorkKey3;
    }

    /* renamed from: b */
    public static String m110674b(Context context) {
        if (!m110685i()) {
            HMSLog.m112536i(f103468a, "work key is empty, execute init.");
            m110677c(context);
        }
        String strDecryptWorkKey = WorkKeyCryptUtil.decryptWorkKey(m110682f(), m110675b());
        return C27524n.m110688a(strDecryptWorkKey) ? strDecryptWorkKey : m110681e(context);
    }

    /* renamed from: f */
    private static String m110682f() {
        return m110666a("s");
    }

    /* renamed from: g */
    private static String m110683g() {
        return m110666a("t");
    }

    /* renamed from: h */
    private static RootKeyUtil m110684h() {
        return RootKeyUtil.newInstance(m110678d(), m110680e(), m110676c(), m110683g());
    }

    /* renamed from: i */
    private static boolean m110685i() {
        return !TextUtils.isEmpty(m110682f());
    }

    /* renamed from: a */
    public static byte[] m110670a(Context context) {
        byte[] bArrM110636a = AbstractC27514d.m110636a(context.getString(C27224R.string.push_cat_head));
        byte[] bArrM110636a2 = AbstractC27514d.m110636a(context.getString(C27224R.string.push_cat_body));
        return m110672a(m110673a(m110673a(bArrM110636a, bArrM110636a2), AbstractC27514d.m110636a(m110665a())));
    }

    /* renamed from: a */
    private static String m110665a() {
        return "2A57086C86EF54970C1E6EB37BFC72B1";
    }

    /* renamed from: a */
    private static byte[] m110673a(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null && bArr.length != 0 && bArr2.length != 0) {
            int length = bArr.length;
            if (length != bArr2.length) {
                return new byte[0];
            }
            byte[] bArr3 = new byte[length];
            for (int i11 = 0; i11 < length; i11++) {
                bArr3[i11] = (byte) (bArr[i11] ^ bArr2[i11]);
            }
            return bArr3;
        }
        return new byte[0];
    }

    /* renamed from: a */
    private static byte[] m110672a(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            for (int i11 = 0; i11 < bArr.length; i11++) {
                bArr[i11] = (byte) (bArr[i11] >> 2);
            }
            return bArr;
        }
        return new byte[0];
    }

    /* renamed from: d */
    private static String m110678d() {
        return m110666a(NBSSpanMetricUnit.Minute);
    }

    /* renamed from: e */
    private static String m110680e() {
        return m110666a("p");
    }

    /* renamed from: a */
    private static void m110669a(String str, String str2, String str3, String str4, String str5, Context context) throws Throwable {
        String strM110641c = AbstractC27515e.m110641c(context.getApplicationContext());
        if (TextUtils.isEmpty(strM110641c)) {
            return;
        }
        try {
            m110668a(NBSSpanMetricUnit.Minute, str, strM110641c + "/files/math/m");
            m110668a("p", str2, strM110641c + "/files/panda/p");
            m110668a("d", str3, strM110641c + "/files/panda/d");
            m110668a("t", str4, strM110641c + "/files/math/t");
            m110668a("s", str5, strM110641c + "/files/s");
        } catch (IOException unused) {
            HMSLog.m112534e(f103468a, "save key IOException.");
        }
    }

    /* renamed from: c */
    private static String m110676c() {
        return m110666a("d");
    }

    /* renamed from: a */
    private static void m110667a(String str, Context context) throws Throwable {
        String strM110641c = AbstractC27515e.m110641c(context.getApplicationContext());
        if (TextUtils.isEmpty(strM110641c)) {
            return;
        }
        try {
            m110668a("s", str, strM110641c + "/files/s");
        } catch (IOException unused) {
            HMSLog.m112534e(f103468a, "save keyS IOException.");
        }
    }

    /* renamed from: a */
    private static void m110668a(String str, String str2, String str3) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        HMSLog.m112536i(f103468a, "save local secret key.");
        BufferedWriter bufferedWriter = null;
        try {
            File file = new File(str3);
            AbstractC27523m.m110687a(file);
            outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), "UTF-8");
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(outputStreamWriter);
                try {
                    bufferedWriter2.write(str2);
                    bufferedWriter2.flush();
                    f103469b.put(str, str2);
                    IOUtils.closeQuietly((Writer) outputStreamWriter);
                    IOUtils.closeQuietly((Writer) bufferedWriter2);
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter2;
                    IOUtils.closeQuietly((Writer) outputStreamWriter);
                    IOUtils.closeQuietly((Writer) bufferedWriter);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            outputStreamWriter = null;
        }
    }

    /* renamed from: a */
    private static String m110666a(String str) {
        String str2 = f103469b.get(str);
        return TextUtils.isEmpty(str2) ? "" : str2;
    }
}
