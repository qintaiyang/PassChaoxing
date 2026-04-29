package cn.fly.commons;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FlyRSA;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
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
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* renamed from: cn.fly.commons.af */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2724af {

    /* renamed from: a */
    private static final String f2877a = C2789o.m3336a("002Afcgc");

    /* renamed from: b */
    private static final String f2878b = C2789o.m3336a("005ZdldkXjie");

    /* renamed from: c */
    private static final String f2879c = C2789o.m3336a("005:dldkNjNdc:e");

    /* renamed from: d */
    private static final String f2880d = C2789o.m3336a("0161hfhejfhlhihhikhdhjfhKdEffZc!dcefdi");

    /* renamed from: e */
    private static C2724af f2881e;

    /* renamed from: f */
    private String f2882f;

    /* renamed from: g */
    private Context f2883g = FlySDK.getContext();

    /* renamed from: h */
    private TreeMap<String, Object> f2884h;

    /* renamed from: a */
    public static C2724af m2904a() {
        if (f2881e == null) {
            synchronized (C2724af.class) {
                try {
                    if (f2881e == null) {
                        f2881e = new C2724af();
                    }
                } finally {
                }
            }
        }
        return f2881e;
    }

    /* renamed from: e */
    private String m2913e() throws IOException {
        DataInputStream dataInputStream;
        FileInputStream fileInputStream;
        String utf;
        DataInputStream dataInputStream2 = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(this.f2883g, f2878b);
            if (!dataCacheFile.exists() || dataCacheFile.length() <= 0) {
                utf = null;
                fileInputStream = null;
            } else {
                fileInputStream = new FileInputStream(dataCacheFile);
                try {
                    dataInputStream = new DataInputStream(fileInputStream);
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = null;
                }
                try {
                    utf = dataInputStream.readUTF();
                    dataInputStream2 = dataInputStream;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        FlyLog.getInstance().d(th);
                        C2792r.m3361a(dataInputStream, fileInputStream);
                        return null;
                    } catch (Throwable th3) {
                        C2792r.m3361a(dataInputStream, fileInputStream);
                        throw th3;
                    }
                }
            }
            C2792r.m3361a(dataInputStream2, fileInputStream);
            return utf;
        } catch (Throwable th4) {
            th = th4;
            dataInputStream = null;
            fileInputStream = null;
        }
    }

    /* renamed from: b */
    public String m2915b() {
        if (TextUtils.isEmpty(this.f2882f)) {
            synchronized (C2724af.class) {
                try {
                    if (TextUtils.isEmpty(this.f2882f)) {
                        return m2912d();
                    }
                } finally {
                }
            }
        }
        return this.f2882f;
    }

    /* renamed from: d */
    private String m2912d() {
        this.f2884h = new TreeMap<>();
        String strM2906a = null;
        try {
            String strM2913e = m2913e();
            boolean zM2908a = m2908a(m2914f());
            if (TextUtils.isEmpty(strM2913e)) {
                strM2906a = m2906a(this.f2884h);
            } else {
                FlyLog.getInstance().d("[%s] %s", new Object[]{f2877a, "tk status: " + zM2908a});
                strM2906a = !zM2908a ? strM2913e : m2906a(this.f2884h);
            }
            f2881e.f2882f = strM2906a;
            return strM2906a;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return strM2906a;
        }
    }

    /* renamed from: f */
    private HashMap<String, Object> m2914f() {
        return m2907a(f2880d, ResHelper.readFromFileNoCompress(ResHelper.getDataCacheFile(this.f2883g, f2879c)));
    }

    /* renamed from: c */
    public String m2916c() {
        String str = this.f2882f;
        return TextUtils.isEmpty(str) ? m2913e() : str;
    }

    private C2724af() {
    }

    /* renamed from: a */
    private boolean m2908a(HashMap<String, Object> map) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final String[] strArr = new String[1];
        DH.requester(FlySDK.getContext()).getDeviceKey().request(new DH.DHResponder() { // from class: cn.fly.commons.af.1
            public void onResponse(DH.DHResponse dHResponse) {
                strArr[0] = dHResponse.getDeviceKey();
                countDownLatch.countDown();
            }
        });
        try {
            this.f2884h.put(C2789o.m3336a("007$ef6dci-dkdjec"), DH.SyncMtd.getManufacturerForFly());
            this.f2884h.put(C2789o.m3336a("005Kdfdkdc*fg"), DH.SyncMtd.getModelForFly());
            this.f2884h.put(C2789o.m3336a("006Vfiecfidd2fXdj"), Integer.valueOf(DH.SyncMtd.getOSVersionIntForFly()));
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
            String str = strArr[0];
            if (!TextUtils.isEmpty(str)) {
                this.f2884h.put(C2789o.m3336a("0084dcYfTdddiUcfYeedc"), str);
            }
            this.f2884h.put(C2789o.m3336a("004Bdcdgdidc"), C2780f.m3241a((FlyProduct) null));
            String strMD5 = Data.MD5(new JSONObject(this.f2884h).toString());
            TreeMap<String, Object> treeMap = new TreeMap<>();
            treeMap.put(C2789o.m3336a("010PejQfefVdj%dgXhcdchi"), strMD5);
            m2911b(treeMap);
            if (map == null || map.isEmpty() || !strMD5.equals((String) map.get(C2789o.m3336a("010+ej@fefCdj;dg8hcdchi")))) {
                return true;
            }
            FlyLog.getInstance().d("[%s] %s", new Object[]{f2877a, "No changes"});
            return false;
        } catch (Throwable th) {
            FlyLog.getInstance().e(th);
            return false;
        }
    }

    /* renamed from: b */
    private void m2910b(String str) {
        FileOutputStream fileOutputStream;
        DataOutputStream dataOutputStream = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(this.f2883g, f2878b);
            if (dataCacheFile != null) {
                fileOutputStream = new FileOutputStream(dataCacheFile);
                try {
                    DataOutputStream dataOutputStream2 = new DataOutputStream(fileOutputStream);
                    try {
                        dataOutputStream2.writeUTF(str);
                        dataOutputStream2.flush();
                        dataOutputStream = dataOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        dataOutputStream = dataOutputStream2;
                        try {
                            FlyLog.getInstance().d(th);
                            C2792r.m3361a(dataOutputStream, fileOutputStream);
                            return;
                        } catch (Throwable th2) {
                            C2792r.m3361a(dataOutputStream, fileOutputStream);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                fileOutputStream = null;
            }
            C2792r.m3361a(dataOutputStream, fileOutputStream);
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* renamed from: b */
    private void m2911b(TreeMap<String, Object> treeMap) {
        ResHelper.writeToFileNoCompress(ResHelper.getDataCacheFile(this.f2883g, f2879c), m2909a(f2880d, treeMap));
    }

    /* renamed from: a */
    private String m2906a(TreeMap<String, Object> treeMap) {
        HashMap map;
        String str = null;
        if (!C2728c.m2983d()) {
            return null;
        }
        if (treeMap != null && !treeMap.isEmpty()) {
            try {
                HashMap map2 = new HashMap();
                map2.put(C2789o.m3336a("0074ef?dciAdkdjec"), treeMap.get(C2789o.m3336a("0074ef?dciAdkdjec")));
                map2.put(C2789o.m3336a("005Sdfdkdc]fg"), treeMap.get(C2789o.m3336a("005Sdfdkdc]fg")));
                map2.put(C2789o.m3336a("0062fiecfidd]fDdj"), treeMap.get(C2789o.m3336a("0062fiecfidd]fDdj")));
                map2.put(C2789o.m3336a("008Rdc4f:dddi%cf0eedc"), treeMap.get(C2789o.m3336a("008Rdc4f:dddi%cf0eedc")));
                map2.put(C2789o.m3336a("0049dcdgdidc"), treeMap.get(C2789o.m3336a("0049dcdgdidc")));
                HashMap map3 = new HashMap();
                map3.put(C2789o.m3336a("006djjIehKf(ec"), C2791q.m3341a());
                map3.put("m", m2905a(HashonHelper.fromHashMap(map2)));
                HashMap map4 = new HashMap();
                map4.put(C2789o.m3336a("013?ekfi$f)djhkeedcVfeiCdi1i6ec"), C2722ad.m2838e());
                map4.put(C2789o.m3336a("004_dfdkdidc"), cn.fly.tools.b.c.a(FlySDK.getContext()).d().ap());
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 30000;
                networkTimeOut.connectionTimeout = 30000;
                HashMap mapFromJson = HashonHelper.fromJson(new NetworkHelper().httpPostNew(C2784j.m3284a().m3292a("gclg") + C2789o.m3336a("007lJdkBjfeWdidc"), map3, map4, networkTimeOut));
                if ("200".equals(String.valueOf(mapFromJson.get(C2789o.m3336a("004c]dkdc$f")))) && (map = (HashMap) mapFromJson.get(C2789o.m3336a("004%dcZdid"))) != null) {
                    String str2 = (String) map.get(C2789o.m3336a("005i<dkeh0fe"));
                    try {
                        f2881e.f2882f = str2;
                        m2910b(str2);
                        return str2;
                    } catch (Throwable th) {
                        th = th;
                        str = str2;
                        FlyLog.getInstance().e(th);
                        return str;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private String m2905a(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        byte[] bArrM3370c = C2792r.m3370c();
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
                        C2792r.m3361a(bufferedOutputStream2, gZIPOutputStream, byteArrayOutputStream);
                        byte[] bArrAES128Encode = Data.AES128Encode(bArrM3370c, byteArrayOutputStream.toByteArray());
                        byte[] bArrEncode = new FlyRSA(1024).encode(bArrM3370c, new BigInteger("ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", 16), new BigInteger("191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", 16));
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
                                    C2792r.m3361a(dataOutputStream, byteArrayOutputStream2);
                                    return Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 2);
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedOutputStream = dataOutputStream;
                                    C2792r.m3361a(bufferedOutputStream, byteArrayOutputStream2);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            byteArrayOutputStream2 = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedOutputStream = bufferedOutputStream2;
                        C2792r.m3361a(bufferedOutputStream, gZIPOutputStream, byteArrayOutputStream);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                gZIPOutputStream = null;
            }
        } catch (Throwable th7) {
            th = th7;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        }
    }

    /* renamed from: a */
    private byte[] m2909a(String str, TreeMap<String, Object> treeMap) {
        try {
            return Data.EncodeNoPadding(str, new JSONObject(treeMap).toString());
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    /* renamed from: a */
    private HashMap<String, Object> m2907a(String str, byte[] bArr) {
        try {
            return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return new HashMap<>();
        }
    }
}
