package cn.fly.commons;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.p053b.C2933c;
import cn.fly.tools.utils.C2963DH;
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
public class C2807af {

    /* renamed from: a */
    private static final String f3119a = C2872o.m3608a("002Afcgc");

    /* renamed from: b */
    private static final String f3120b = C2872o.m3608a("005ZdldkXjie");

    /* renamed from: c */
    private static final String f3121c = C2872o.m3608a("005:dldkNjNdc:e");

    /* renamed from: d */
    private static final String f3122d = C2872o.m3608a("0161hfhejfhlhihhikhdhjfhKdEffZc!dcefdi");

    /* renamed from: e */
    private static C2807af f3123e;

    /* renamed from: f */
    private String f3124f;

    /* renamed from: g */
    private Context f3125g = FlySDK.getContext();

    /* renamed from: h */
    private TreeMap<String, Object> f3126h;

    /* renamed from: a */
    public static C2807af m3194a() {
        if (f3123e == null) {
            synchronized (C2807af.class) {
                try {
                    if (f3123e == null) {
                        f3123e = new C2807af();
                    }
                } finally {
                }
            }
        }
        return f3123e;
    }

    /* renamed from: e */
    private String m3203e() throws IOException {
        DataInputStream dataInputStream;
        FileInputStream fileInputStream;
        String utf;
        DataInputStream dataInputStream2 = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(this.f3125g, f3120b);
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
                        FlyLog.getInstance().m4629d(th);
                        C2875r.m3633a(dataInputStream, fileInputStream);
                        return null;
                    } catch (Throwable th3) {
                        C2875r.m3633a(dataInputStream, fileInputStream);
                        throw th3;
                    }
                }
            }
            C2875r.m3633a(dataInputStream2, fileInputStream);
            return utf;
        } catch (Throwable th4) {
            th = th4;
            dataInputStream = null;
            fileInputStream = null;
        }
    }

    /* renamed from: b */
    public String m3205b() {
        if (TextUtils.isEmpty(this.f3124f)) {
            synchronized (C2807af.class) {
                try {
                    if (TextUtils.isEmpty(this.f3124f)) {
                        return m3202d();
                    }
                } finally {
                }
            }
        }
        return this.f3124f;
    }

    /* renamed from: d */
    private String m3202d() {
        this.f3126h = new TreeMap<>();
        String strM3196a = null;
        try {
            String strM3203e = m3203e();
            boolean zM3198a = m3198a(m3204f());
            if (TextUtils.isEmpty(strM3203e)) {
                strM3196a = m3196a(this.f3126h);
            } else {
                FlyLog.getInstance().m4628d("[%s] %s", f3119a, "tk status: " + zM3198a);
                strM3196a = !zM3198a ? strM3203e : m3196a(this.f3126h);
            }
            f3123e.f3124f = strM3196a;
            return strM3196a;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return strM3196a;
        }
    }

    /* renamed from: f */
    private HashMap<String, Object> m3204f() {
        return m3197a(f3122d, ResHelper.readFromFileNoCompress(ResHelper.getDataCacheFile(this.f3125g, f3121c)));
    }

    /* renamed from: c */
    public String m3206c() {
        String str = this.f3124f;
        return TextUtils.isEmpty(str) ? m3203e() : str;
    }

    private C2807af() {
    }

    /* renamed from: a */
    private boolean m3198a(HashMap<String, Object> map) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final String[] strArr = new String[1];
        C2963DH.requester(FlySDK.getContext()).getDeviceKey().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.af.1
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                strArr[0] = dHResponse.getDeviceKey();
                countDownLatch.countDown();
            }
        });
        try {
            this.f3126h.put(C2872o.m3608a("007$ef6dci-dkdjec"), C2963DH.SyncMtd.getManufacturerForFly());
            this.f3126h.put(C2872o.m3608a("005Kdfdkdc*fg"), C2963DH.SyncMtd.getModelForFly());
            this.f3126h.put(C2872o.m3608a("006Vfiecfidd2fXdj"), Integer.valueOf(C2963DH.SyncMtd.getOSVersionIntForFly()));
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
            String str = strArr[0];
            if (!TextUtils.isEmpty(str)) {
                this.f3126h.put(C2872o.m3608a("0084dcYfTdddiUcfYeedc"), str);
            }
            this.f3126h.put(C2872o.m3608a("004Bdcdgdidc"), C2863f.m3520a((FlyProduct) null));
            String strMD5 = Data.MD5(new JSONObject(this.f3126h).toString());
            TreeMap<String, Object> treeMap = new TreeMap<>();
            treeMap.put(C2872o.m3608a("010PejQfefVdj%dgXhcdchi"), strMD5);
            m3201b(treeMap);
            if (map == null || map.isEmpty() || !strMD5.equals((String) map.get(C2872o.m3608a("010+ej@fefCdj;dg8hcdchi")))) {
                return true;
            }
            FlyLog.getInstance().m4628d("[%s] %s", f3119a, "No changes");
            return false;
        } catch (Throwable th) {
            FlyLog.getInstance().m4634e(th);
            return false;
        }
    }

    /* renamed from: b */
    private void m3200b(String str) {
        FileOutputStream fileOutputStream;
        DataOutputStream dataOutputStream = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(this.f3125g, f3120b);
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
                            FlyLog.getInstance().m4629d(th);
                            C2875r.m3633a(dataOutputStream, fileOutputStream);
                            return;
                        } catch (Throwable th2) {
                            C2875r.m3633a(dataOutputStream, fileOutputStream);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                fileOutputStream = null;
            }
            C2875r.m3633a(dataOutputStream, fileOutputStream);
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* renamed from: b */
    private void m3201b(TreeMap<String, Object> treeMap) throws IOException {
        ResHelper.writeToFileNoCompress(ResHelper.getDataCacheFile(this.f3125g, f3121c), m3199a(f3122d, treeMap));
    }

    /* renamed from: a */
    private String m3196a(TreeMap<String, Object> treeMap) {
        HashMap map;
        String str = null;
        if (!C2811c.m3271d()) {
            return null;
        }
        if (treeMap != null && !treeMap.isEmpty()) {
            try {
                HashMap map2 = new HashMap();
                map2.put(C2872o.m3608a("0074ef?dciAdkdjec"), treeMap.get(C2872o.m3608a("0074ef?dciAdkdjec")));
                map2.put(C2872o.m3608a("005Sdfdkdc]fg"), treeMap.get(C2872o.m3608a("005Sdfdkdc]fg")));
                map2.put(C2872o.m3608a("0062fiecfidd]fDdj"), treeMap.get(C2872o.m3608a("0062fiecfidd]fDdj")));
                map2.put(C2872o.m3608a("008Rdc4f:dddi%cf0eedc"), treeMap.get(C2872o.m3608a("008Rdc4f:dddi%cf0eedc")));
                map2.put(C2872o.m3608a("0049dcdgdidc"), treeMap.get(C2872o.m3608a("0049dcdgdidc")));
                HashMap<String, Object> map3 = new HashMap<>();
                map3.put(C2872o.m3608a("006djjIehKf(ec"), C2874q.m3613a());
                map3.put("m", m3195a(HashonHelper.fromHashMap(map2)));
                HashMap<String, String> map4 = new HashMap<>();
                map4.put(C2872o.m3608a("013?ekfi$f)djhkeedcVfeiCdi1i6ec"), C2805ad.m3133e());
                map4.put(C2872o.m3608a("004_dfdkdidc"), C2933c.m4413a(FlySDK.getContext()).m4418d().mo4251ap());
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 30000;
                networkTimeOut.connectionTimeout = 30000;
                HashMap mapFromJson = HashonHelper.fromJson(new NetworkHelper().httpPostNew(C2867j.m3556a().m3564a("gclg") + C2872o.m3608a("007lJdkBjfeWdidc"), map3, map4, networkTimeOut));
                if ("200".equals(String.valueOf(mapFromJson.get(C2872o.m3608a("004c]dkdc$f")))) && (map = (HashMap) mapFromJson.get(C2872o.m3608a("004%dcZdid"))) != null) {
                    String str2 = (String) map.get(C2872o.m3608a("005i<dkeh0fe"));
                    try {
                        f3123e.f3124f = str2;
                        m3200b(str2);
                        return str2;
                    } catch (Throwable th) {
                        th = th;
                        str = str2;
                        FlyLog.getInstance().m4634e(th);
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
    private String m3195a(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        byte[] bArrM3642c = C2875r.m3642c();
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
                        C2875r.m3633a(bufferedOutputStream2, gZIPOutputStream, byteArrayOutputStream);
                        byte[] bArrAES128Encode = Data.AES128Encode(bArrM3642c, byteArrayOutputStream.toByteArray());
                        byte[] bArrEncode = new FlyRSA(1024).encode(bArrM3642c, new BigInteger("ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", 16), new BigInteger("191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", 16));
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
                                    C2875r.m3633a(dataOutputStream, byteArrayOutputStream2);
                                    return Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 2);
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedOutputStream = dataOutputStream;
                                    C2875r.m3633a(bufferedOutputStream, byteArrayOutputStream2);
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
                        C2875r.m3633a(bufferedOutputStream, gZIPOutputStream, byteArrayOutputStream);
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
    private byte[] m3199a(String str, TreeMap<String, Object> treeMap) {
        try {
            return Data.EncodeNoPadding(str, new JSONObject(treeMap).toString());
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    /* renamed from: a */
    private HashMap<String, Object> m3197a(String str, byte[] bArr) {
        try {
            return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return new HashMap<>();
        }
    }
}
