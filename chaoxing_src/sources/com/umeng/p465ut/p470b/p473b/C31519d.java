package com.umeng.p465ut.p470b.p473b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import com.taobao.accs.common.Constants;
import com.umeng.p465ut.p466a.C31496a;
import com.umeng.p465ut.p466a.p469c.C31506a;
import com.umeng.p465ut.p466a.p469c.C31509d;
import com.umeng.p465ut.p466a.p469c.C31510e;
import com.umeng.p465ut.p470b.p471a.p472a.C31511a;
import com.umeng.p465ut.p470b.p471a.p472a.C31512b;
import com.umeng.p465ut.p470b.p471a.p472a.C31513c;
import com.umeng.p465ut.p470b.p471a.p472a.C31514d;
import e80.C32752f0;
import java.io.ByteArrayOutputStream;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.android.agoo.common.Config;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.b.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31519d {

    /* renamed from: a */
    private static C31519d f120960a;

    /* renamed from: a */
    private Context f120963a;

    /* renamed from: c */
    private String f120964c = null;

    /* renamed from: d */
    private long f120965d = -1;

    /* renamed from: b */
    private static Pattern f120962b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    /* renamed from: a */
    private static final Object f120961a = new Object();

    /* renamed from: a */
    public static C31519d m127289a(Context context) {
        if (context != null && f120960a == null) {
            synchronized (f120961a) {
                try {
                    if (f120960a == null) {
                        f120960a = new C31519d(context);
                    }
                } finally {
                }
            }
        }
        return f120960a;
    }

    /* renamed from: b */
    private boolean m127294b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.endsWith("\n")) {
            str = str.substring(0, str.length() - 1);
        }
        if (24 == str.length()) {
            return !f120962b.matcher(str).find();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[PHI: r2
  0x001a: PHI (r2v3 long) = (r2v0 long), (r2v1 long) binds: [B:6:0x0018, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long m127295c() {
        long j11;
        try {
            j11 = m127288a("um_push_ut").getLong("v_i", 604800L);
        } catch (Throwable unused) {
            j11 = 0;
        }
        long j12 = 600;
        if (j11 < 600) {
            j11 = j12;
        } else {
            j12 = 7776000;
            if (j11 > 7776000) {
            }
        }
        return j11 * 1000;
    }

    /* renamed from: j */
    private synchronized String m127298j() {
        try {
            boolean z11 = m127296c() || !C31506a.m127251a(this.f120963a);
            if (z11) {
                String strM127300l = m127300l();
                this.f120964c = strM127300l;
                if (!C31514d.isEmpty(strM127300l) && m127294b(this.f120964c)) {
                    return this.f120964c;
                }
                String strM127299k = m127299k();
                this.f120964c = strM127299k;
                if (!C31514d.isEmpty(strM127299k) && m127294b(this.f120964c)) {
                    m127291a(this.f120964c, false);
                    return this.f120964c;
                }
            }
            try {
                byte[] bArrM127292a = m127292a();
                if (bArrM127292a != null) {
                    String strM127271a = C31511a.m127271a(bArrM127292a, 2);
                    this.f120964c = strM127271a;
                    m127291a(strM127271a, true);
                    if (!z11) {
                        m127297e();
                    }
                    return this.f120964c;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: l */
    private String m127300l() {
        try {
            return m127288a("um_push_ut").getString("d_id", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    public boolean m127303d() {
        try {
            return m127288a("um_push_ut").getBoolean("t_f", false);
        } catch (Throwable unused) {
            return false;
        }
    }

    public synchronized String getValue() {
        String str = this.f120964c;
        if (str != null) {
            return str;
        }
        return m127298j();
    }

    /* renamed from: m */
    public String m127305m() {
        String string;
        try {
            string = m127288a("um_push_ut").getString("t_id", null);
        } catch (Throwable unused) {
            string = null;
        }
        if (string != null && !"-1".equals(string) && string.length() >= 2 && string.length() <= 128) {
            return string;
        }
        return null;
    }

    /* renamed from: c */
    private boolean m127296c() {
        try {
            return m127288a("um_push_ut").getBoolean("v_r", true);
        } catch (Throwable unused) {
            return true;
        }
    }

    private C31519d(Context context) {
        this.f120963a = context.getApplicationContext();
        C31496a.m127236a().m127241a(this.f120963a);
    }

    @SuppressLint({"ApplySharedPref"})
    /* renamed from: e */
    private void m127297e() {
        try {
            m127288a("um_push_ut").edit().remove("v_r").commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: k */
    private String m127299k() {
        try {
            SharedPreferences sharedPreferencesM127288a = m127288a(Config.PREFERENCES);
            String string = sharedPreferencesM127288a.getString("deviceId", null);
            if (string == null || string.length() <= 0) {
                return null;
            }
            String string2 = sharedPreferencesM127288a.getString("utdid", null);
            if (string2 != null) {
                try {
                    if (string2.length() != 0) {
                        return string2;
                    }
                } catch (Throwable unused) {
                    return string2;
                }
            }
            return m127288a(Constants.SP_FILE_NAME).getString("utdid", null);
        } catch (Throwable unused2) {
            return null;
        }
    }

    @SuppressLint({"ApplySharedPref"})
    /* renamed from: f */
    public void m127304f() {
        try {
            m127288a("um_push_ut").edit().remove("t_id").remove("t_f").commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m127291a(String str, boolean z11) {
        if (m127294b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() == 24) {
                m127293b(str, z11);
            }
        }
    }

    @SuppressLint({"ApplySharedPref"})
    /* renamed from: b */
    public boolean m127302b() {
        try {
            SharedPreferences sharedPreferencesM127288a = m127288a("um_push_ut");
            if (this.f120965d == -1) {
                this.f120965d = sharedPreferencesM127288a.getLong("v_ts", 0L);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - this.f120965d) >= m127295c()) {
                this.f120965d = jCurrentTimeMillis;
                sharedPreferencesM127288a.edit().putLong("v_ts", jCurrentTimeMillis).commit();
                C31510e.m127265a("UTUtdid", "req valid");
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: a */
    private byte[] m127292a() throws Exception {
        String strM127276f;
        C31510e.m127265a("UTUtdid", "generate UTDid");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNextInt = new Random().nextInt();
        byte[] bytes = C31512b.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = C31512b.getBytes(iNextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            strM127276f = C31513c.m127276f();
        } catch (Exception unused) {
            strM127276f = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(C31512b.getBytes(C31514d.m127279a(strM127276f)), 0, 4);
        byteArrayOutputStream.write(C31512b.getBytes(C31514d.m127279a(m127290a(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    @SuppressLint({"ApplySharedPref"})
    /* renamed from: b */
    private void m127293b(String str, boolean z11) {
        try {
            m127288a("um_push_ut").edit().putString("d_id", str).putBoolean("t_f", z11).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static String m127290a(byte[] bArr) throws Exception {
        byte[] bArr2 = {69, 114, 116, -33, InterfaceC3877j.a.f7792B0, -54, -31, 86, -11, 11, -78, ISO7816.INS_SEARCH_BINARY_A0, InterfaceC3877j.a.f7814V, -99, InterfaceC3877j.a.f7832g0, CommPackage.ETB, ISO7816.INS_SEARCH_BINARY_A1, -126, InterfaceC3877j.a.f7855s, -64, 113, 116, InterfaceC3877j.a.f7822b0, -103, 49, ISO7816.INS_APPEND_RECORD, 9, -39, ISO7816.INS_VERIFY_21, -80, InterfaceC3877j.a.f7799G, -78, -117, 53, 30, ISO7816.INS_GENERAL_AUTHENTICATE_86, InterfaceC3877j.a.f7832g0, -104, InterfaceC3877j.a.f7850p0, -49, 106, 85, -38, InterfaceC3877j.a.f7833h};
        Mac mac = Mac.getInstance(C32752f0.f126343g);
        mac.init(new SecretKeySpec(C31509d.m127260b(bArr2), mac.getAlgorithm()));
        return C31511a.m127271a(mac.doFinal(bArr), 2);
    }

    @SuppressLint({"ApplySharedPref"})
    /* renamed from: a */
    public void m127301a(String str, long j11) {
        boolean z11;
        try {
            SharedPreferences.Editor editorEdit = m127288a("um_push_ut").edit();
            boolean z12 = true;
            if (j11 > 0) {
                editorEdit.putLong("v_i", j11);
                editorEdit.putLong("v_ts", System.currentTimeMillis());
                z11 = true;
            } else {
                z11 = false;
            }
            if (str == null || "-1".equals(str) || str.length() < 2 || str.length() > 128) {
                z12 = z11;
            } else {
                editorEdit.putString("t_id", str);
                editorEdit.putBoolean("v_r", false);
            }
            if (z12) {
                editorEdit.commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private SharedPreferences m127288a(String str) {
        return this.f120963a.getSharedPreferences(str, 0);
    }
}
