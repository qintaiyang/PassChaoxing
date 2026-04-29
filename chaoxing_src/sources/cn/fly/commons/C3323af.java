package cn.fly.commons;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FlyRSA;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* renamed from: cn.fly.commons.af */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3323af {

    /* renamed from: a */
    private static final String f4826a = C3388o.m6899a("002Afcgc");

    /* renamed from: b */
    private static final String f4827b = C3388o.m6899a("005ZdldkXjie");

    /* renamed from: c */
    private static final String f4828c = C3388o.m6899a("005:dldkNjNdc:e");

    /* renamed from: d */
    private static final String f4829d = C3388o.m6899a("0161hfhejfhlhihhikhdhjfhKdEffZc!dcefdi");

    /* renamed from: e */
    private static C3323af f4830e;

    /* renamed from: f */
    private String f4831f;

    /* renamed from: g */
    private Context f4832g = FlySDK.getContext();

    /* renamed from: h */
    private TreeMap<String, Object> f4833h;

    /* renamed from: a */
    public static C3323af m6485a() {
        if (f4830e == null) {
            synchronized (C3323af.class) {
                try {
                    if (f4830e == null) {
                        f4830e = new C3323af();
                    }
                } finally {
                }
            }
        }
        return f4830e;
    }

    /* renamed from: e */
    private String m6494e() throws IOException {
        DataInputStream dataInputStream;
        FileInputStream fileInputStream;
        String utf;
        DataInputStream dataInputStream2 = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(this.f4832g, f4827b);
            if (!dataCacheFile.exists() || dataCacheFile.length() <= 0) {
                utf = null;
                fileInputStream = null;
            } else {
                fileInputStream = new FileInputStream(dataCacheFile);
                try {
                    dataInputStream = new DataInputStream(fileInputStream);
                } catch (Throwable th2) {
                    th = th2;
                    dataInputStream = null;
                }
                try {
                    utf = dataInputStream.readUTF();
                    dataInputStream2 = dataInputStream;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        FlyLog.getInstance().m7920d(th);
                        C3391r.m6924a(dataInputStream, fileInputStream);
                        return null;
                    } catch (Throwable th4) {
                        C3391r.m6924a(dataInputStream, fileInputStream);
                        throw th4;
                    }
                }
            }
            C3391r.m6924a(dataInputStream2, fileInputStream);
            return utf;
        } catch (Throwable th5) {
            th = th5;
            dataInputStream = null;
            fileInputStream = null;
        }
    }

    /* renamed from: b */
    public String m6496b() {
        if (TextUtils.isEmpty(this.f4831f)) {
            synchronized (C3323af.class) {
                try {
                    if (TextUtils.isEmpty(this.f4831f)) {
                        return m6493d();
                    }
                } finally {
                }
            }
        }
        return this.f4831f;
    }

    /* renamed from: d */
    private String m6493d() {
        this.f4833h = new TreeMap<>();
        String strM6487a = null;
        try {
            String strM6494e = m6494e();
            boolean zM6489a = m6489a(m6495f());
            if (TextUtils.isEmpty(strM6494e)) {
                strM6487a = m6487a(this.f4833h);
            } else {
                FlyLog.getInstance().m7919d("[%s] %s", f4826a, "tk status: " + zM6489a);
                strM6487a = !zM6489a ? strM6494e : m6487a(this.f4833h);
            }
            f4830e.f4831f = strM6487a;
            return strM6487a;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return strM6487a;
        }
    }

    /* renamed from: f */
    private HashMap<String, Object> m6495f() {
        return m6488a(f4829d, ResHelper.readFromFileNoCompress(ResHelper.getDataCacheFile(this.f4832g, f4828c)));
    }

    /* renamed from: c */
    public String m6497c() {
        String str = this.f4831f;
        return TextUtils.isEmpty(str) ? m6494e() : str;
    }

    private C3323af() {
    }

    /* renamed from: a */
    private boolean m6489a(HashMap<String, Object> map) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final String[] strArr = new String[1];
        C3479DH.requester(FlySDK.getContext()).getDeviceKey().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.af.1
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                strArr[0] = dHResponse.getDeviceKey();
                countDownLatch.countDown();
            }
        });
        try {
            this.f4833h.put(C3388o.m6899a("007$ef6dci-dkdjec"), C3479DH.SyncMtd.getManufacturerForFly());
            this.f4833h.put(C3388o.m6899a("005Kdfdkdc*fg"), C3479DH.SyncMtd.getModelForFly());
            this.f4833h.put(C3388o.m6899a("006Vfiecfidd2fXdj"), Integer.valueOf(C3479DH.SyncMtd.getOSVersionIntForFly()));
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
            String str = strArr[0];
            if (!TextUtils.isEmpty(str)) {
                this.f4833h.put(C3388o.m6899a("0084dcYfTdddiUcfYeedc"), str);
            }
            this.f4833h.put(C3388o.m6899a("004Bdcdgdidc"), C3379f.m6811a((FlyProduct) null));
            String strMD5 = Data.MD5(new JSONObject((Map) this.f4833h).toString());
            TreeMap<String, Object> treeMap = new TreeMap<>();
            treeMap.put(C3388o.m6899a("010PejQfefVdj%dgXhcdchi"), strMD5);
            m6492b(treeMap);
            if (map == null || map.isEmpty() || !strMD5.equals((String) map.get(C3388o.m6899a("010+ej@fefCdj;dg8hcdchi")))) {
                return true;
            }
            FlyLog.getInstance().m7919d("[%s] %s", f4826a, "No changes");
            return false;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7925e(th2);
            return false;
        }
    }

    /* renamed from: b */
    private void m6491b(String str) {
        FileOutputStream fileOutputStream;
        DataOutputStream dataOutputStream = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(this.f4832g, f4827b);
            if (dataCacheFile != null) {
                fileOutputStream = new FileOutputStream(dataCacheFile);
                try {
                    DataOutputStream dataOutputStream2 = new DataOutputStream(fileOutputStream);
                    try {
                        dataOutputStream2.writeUTF(str);
                        dataOutputStream2.flush();
                        dataOutputStream = dataOutputStream2;
                    } catch (Throwable th2) {
                        th = th2;
                        dataOutputStream = dataOutputStream2;
                        try {
                            FlyLog.getInstance().m7920d(th);
                            C3391r.m6924a(dataOutputStream, fileOutputStream);
                            return;
                        } catch (Throwable th3) {
                            C3391r.m6924a(dataOutputStream, fileOutputStream);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } else {
                fileOutputStream = null;
            }
            C3391r.m6924a(dataOutputStream, fileOutputStream);
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    /* renamed from: b */
    private void m6492b(TreeMap<String, Object> treeMap) throws IOException {
        ResHelper.writeToFileNoCompress(ResHelper.getDataCacheFile(this.f4832g, f4828c), m6490a(f4829d, treeMap));
    }

    /* renamed from: a */
    private String m6487a(TreeMap<String, Object> treeMap) {
        HashMap map;
        String str = null;
        if (!C3327c.m6562d()) {
            return null;
        }
        if (treeMap != null && !treeMap.isEmpty()) {
            try {
                HashMap map2 = new HashMap();
                map2.put(C3388o.m6899a("0074ef?dciAdkdjec"), treeMap.get(C3388o.m6899a("0074ef?dciAdkdjec")));
                map2.put(C3388o.m6899a("005Sdfdkdc]fg"), treeMap.get(C3388o.m6899a("005Sdfdkdc]fg")));
                map2.put(C3388o.m6899a("0062fiecfidd]fDdj"), treeMap.get(C3388o.m6899a("0062fiecfidd]fDdj")));
                map2.put(C3388o.m6899a("008Rdc4f:dddi%cf0eedc"), treeMap.get(C3388o.m6899a("008Rdc4f:dddi%cf0eedc")));
                map2.put(C3388o.m6899a("0049dcdgdidc"), treeMap.get(C3388o.m6899a("0049dcdgdidc")));
                HashMap<String, Object> map3 = new HashMap<>();
                map3.put(C3388o.m6899a("006djjIehKf(ec"), C3390q.m6904a());
                map3.put(NBSSpanMetricUnit.Minute, m6486a(HashonHelper.fromHashMap(map2)));
                HashMap<String, String> map4 = new HashMap<>();
                map4.put(C3388o.m6899a("013?ekfi$f)djhkeedcVfeiCdi1i6ec"), C3321ad.m6424e());
                map4.put(C3388o.m6899a("004_dfdkdidc"), C3449c.m7704a(FlySDK.getContext()).m7709d().mo7542ap());
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 30000;
                networkTimeOut.connectionTimeout = 30000;
                HashMap mapFromJson = HashonHelper.fromJson(new NetworkHelper().httpPostNew(C3383j.m6847a().m6855a("gclg") + C3388o.m6899a("007lJdkBjfeWdidc"), map3, map4, networkTimeOut));
                if (BasicPushStatus.SUCCESS_CODE.equals(String.valueOf(mapFromJson.get(C3388o.m6899a("004c]dkdc$f")))) && (map = (HashMap) mapFromJson.get(C3388o.m6899a("004%dcZdid"))) != null) {
                    String str2 = (String) map.get(C3388o.m6899a("005i<dkeh0fe"));
                    try {
                        f4830e.f4831f = str2;
                        m6491b(str2);
                        return str2;
                    } catch (Throwable th2) {
                        th = th2;
                        str = str2;
                        FlyLog.getInstance().m7925e(th);
                        return str;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private String m6486a(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        byte[] bArrM6933c = C3391r.m6933c();
        BufferedOutputStream bufferedOutputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(gZIPOutputStream);
                    try {
                        bufferedOutputStream2.write(str.getBytes("utf-8"));
                        bufferedOutputStream2.flush();
                        C3391r.m6924a(bufferedOutputStream2, gZIPOutputStream, byteArrayOutputStream);
                        byte[] bArrAES128Encode = Data.AES128Encode(bArrM6933c, byteArrayOutputStream.toByteArray());
                        byte[] bArrEncode = new FlyRSA(1024).encode(bArrM6933c, new BigInteger("ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", 16), new BigInteger("191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", 16));
                        try {
                            byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream2);
                                try {
                                    dataOutputStream.writeInt(bArrEncode.length);
                                    dataOutputStream.write(bArrEncode);
                                    dataOutputStream.writeInt(bArrAES128Encode.length);
                                    dataOutputStream.write(bArrAES128Encode);
                                    dataOutputStream.flush();
                                    C3391r.m6924a(dataOutputStream, byteArrayOutputStream2);
                                    return Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 2);
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedOutputStream = dataOutputStream;
                                    C3391r.m6924a(bufferedOutputStream, byteArrayOutputStream2);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            byteArrayOutputStream2 = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        bufferedOutputStream = bufferedOutputStream2;
                        C3391r.m6924a(bufferedOutputStream, gZIPOutputStream, byteArrayOutputStream);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                gZIPOutputStream = null;
            }
        } catch (Throwable th8) {
            th = th8;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        }
    }

    /* renamed from: a */
    private byte[] m6490a(String str, TreeMap<String, Object> treeMap) {
        try {
            return Data.EncodeNoPadding(str, new JSONObject((Map) treeMap).toString());
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    /* renamed from: a */
    private HashMap<String, Object> m6488a(String str, byte[] bArr) {
        try {
            return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return new HashMap<>();
        }
    }
}
