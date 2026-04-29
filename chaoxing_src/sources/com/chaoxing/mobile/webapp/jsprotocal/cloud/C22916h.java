package com.chaoxing.mobile.webapp.jsprotocal.cloud;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.provider.MediaStore;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.webapp.InterfaceC23282o;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.UploadInfo;
import com.chaoxing.mobile.webapp.UploadService;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p620ha.C33617e;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_PROXY_UPLOADFILE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22916h extends AbstractC22898a {

    /* renamed from: q */
    public static final String f84604q = "h";

    /* renamed from: r */
    public static final String f84605r = "CLIENT_PROXY_UPLOADFILE_PROGRESS";

    /* renamed from: s */
    public static final String f84606s = "CLIENT_PROXY_UPLOADFILE_RESULT";

    /* renamed from: t */
    public static final String f84607t = "CLIENT_PROXY_UPLOADFILE_UUID";

    /* renamed from: u */
    public static final String f84608u = "CLIENT_PROXY_UPLOADFILE_STATUS";

    /* renamed from: v */
    public static final int f84609v = 112;

    /* renamed from: w */
    public static final String f84610w = "file";

    /* renamed from: x */
    public static final String f84611x = "image";

    /* renamed from: y */
    public static final String f84612y = "image_file";

    /* renamed from: k */
    public UploadInfo f84613k;

    /* renamed from: l */
    public String f84614l;

    /* renamed from: m */
    public UploadService.BinderC22874a f84615m;

    /* renamed from: n */
    public c f84616n;

    /* renamed from: o */
    public b f84617o;

    /* renamed from: p */
    public int f84618p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.h$b */
    public class b implements InterfaceC23282o {
        public b() {
        }

        @Override // com.chaoxing.mobile.webapp.InterfaceC23282o
        /* renamed from: a */
        public void mo92009a(String id2, long existLength, long totalLength) {
            if (totalLength > 0) {
                C22916h.this.m92005U(C22916h.f84605r, "uuid", id2, "percent", String.valueOf((int) ((existLength * 100) / totalLength)));
            }
        }

        @Override // com.chaoxing.mobile.webapp.InterfaceC23282o
        /* renamed from: b */
        public void mo92010b(String id2, int statu) {
            C22916h.this.m92005U(C22916h.f84608u, "uuid", id2, "status", String.valueOf(statu));
        }

        @Override // com.chaoxing.mobile.webapp.InterfaceC23282o
        /* renamed from: c */
        public void mo92011c(String id2, int statu, String result) throws UnsupportedEncodingException {
            try {
                URLEncoder.encode(result, "utf-8");
                C22916h.this.m92005U(C22916h.f84606s, "uuid", id2, "result", result);
            } catch (Exception e11) {
                C6335d.m22919d().mo22906d(C22916h.f84604q, (String) null, e11);
            }
        }

        @Override // com.chaoxing.mobile.webapp.InterfaceC23282o
        /* renamed from: d */
        public void mo92012d(String id2, int statu) {
            C22916h.this.m92005U(C22916h.f84608u, "uuid", id2, "status", String.valueOf(statu));
        }

        @Override // com.chaoxing.mobile.webapp.InterfaceC23282o
        /* renamed from: e */
        public void mo92013e(String id2, Throwable error, int statu) {
            C22916h.this.m92005U(C22916h.f84608u, "uuid", id2, "status", String.valueOf(statu));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.h$c */
    public class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            C22916h.this.f84615m = (UploadService.BinderC22874a) service;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095 A[Catch: Exception -> 0x0092, PHI: r3 r4
  0x0095: PHI (r3v5 java.io.FileOutputStream) = (r3v4 java.io.FileOutputStream), (r3v18 java.io.FileOutputStream), (r3v18 java.io.FileOutputStream) binds: [B:71:0x00d7, B:33:0x008c, B:34:0x008e] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r4v4 ??) = (r4v2 ??), (r4v10 ??), (r4v10 ??) binds: [B:71:0x00d7, B:33:0x008c, B:34:0x008e] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #8 {Exception -> 0x0092, blocks: (B:32:0x0089, B:34:0x008e, B:37:0x0095, B:68:0x00cf, B:70:0x00d4), top: B:102:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cf A[Catch: Exception -> 0x0092, TRY_ENTER, TryCatch #8 {Exception -> 0x0092, blocks: (B:32:0x0089, B:34:0x008e, B:37:0x0095, B:68:0x00cf, B:70:0x00d4), top: B:102:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4 A[Catch: Exception -> 0x0092, TRY_LEAVE, TryCatch #8 {Exception -> 0x0092, blocks: (B:32:0x0089, B:34:0x008e, B:37:0x0095, B:68:0x00cf, B:70:0x00d4), top: B:102:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dc A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2 A[Catch: Exception -> 0x00ee, TryCatch #2 {Exception -> 0x00ee, blocks: (B:80:0x00ea, B:84:0x00f2, B:86:0x00f7), top: B:92:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7 A[Catch: Exception -> 0x00ee, TRY_LEAVE, TryCatch #2 {Exception -> 0x00ee, blocks: (B:80:0x00ea, B:84:0x00f2, B:86:0x00f7), top: B:92:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m91993R(Uri uri) throws Exception {
        Throwable th2;
        InputStream inputStreamOpenInputStream;
        FileOutputStream fileOutputStream;
        ?? file;
        Throwable th3;
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = this.f84530a.getContentResolver().query(uri, null, null, null, null);
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    cursorQuery.getColumnIndex("_size");
                    cursorQuery.moveToFirst();
                    String string = cursorQuery.getString(columnIndex);
                    inputStreamOpenInputStream = this.f84530a.getContentResolver().openInputStream(uri);
                    try {
                        try {
                            File directory = C39258a.m159705g(this.f84530a, C39258a.f142641e, new String[0]).getDirectory();
                            if (!directory.exists()) {
                                directory.mkdirs();
                            }
                            file = new File(directory, string);
                            try {
                                if (file.exists()) {
                                    file.delete();
                                }
                                fileOutputStream = new FileOutputStream((File) file);
                            } catch (Exception e11) {
                                e = e11;
                                fileOutputStream = null;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            fileOutputStream = null;
                            file = fileOutputStream;
                            cursor = cursorQuery;
                            file = file;
                            try {
                                e.printStackTrace();
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (file == 0) {
                                }
                            } catch (Throwable th4) {
                                th3 = th4;
                                th2 = th3;
                                if (cursor != null) {
                                    try {
                                        cursor.close();
                                    } catch (Exception e13) {
                                        e13.printStackTrace();
                                        throw th2;
                                    }
                                }
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                                if (fileOutputStream == null) {
                                    throw th2;
                                }
                                fileOutputStream.close();
                                throw th2;
                            }
                        }
                    } catch (Throwable th5) {
                        th3 = th5;
                        fileOutputStream = null;
                    }
                    try {
                        InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(C38239s0.m157781p(fileOutputStream));
                        try {
                            InterfaceC38198g1 interfaceC38198g1M157786u = C38239s0.m157786u(inputStreamOpenInputStream);
                            try {
                                interfaceC38226mM157769d.mo157239X(interfaceC38198g1M157786u);
                                interfaceC38226mM157769d.flush();
                                if (interfaceC38198g1M157786u != null) {
                                    interfaceC38198g1M157786u.close();
                                }
                                interfaceC38226mM157769d.close();
                                cursorQuery.close();
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Exception e14) {
                        e = e14;
                        cursor = cursorQuery;
                        file = file;
                        e.printStackTrace();
                        if (cursor != null) {
                        }
                        if (inputStreamOpenInputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        if (file == 0) {
                        }
                    } catch (Throwable th6) {
                        th3 = th6;
                        cursor = cursorQuery;
                        th2 = th3;
                        if (cursor != null) {
                        }
                        if (inputStreamOpenInputStream != null) {
                        }
                        if (fileOutputStream == null) {
                        }
                    }
                } catch (Exception e15) {
                    e = e15;
                    inputStreamOpenInputStream = null;
                    fileOutputStream = null;
                } catch (Throwable th7) {
                    th3 = th7;
                    inputStreamOpenInputStream = null;
                    fileOutputStream = null;
                }
            } catch (Exception e16) {
                e16.printStackTrace();
            }
        } catch (Exception e17) {
            e = e17;
            inputStreamOpenInputStream = null;
            fileOutputStream = null;
            file = 0;
        } catch (Throwable th8) {
            th2 = th8;
            inputStreamOpenInputStream = null;
            fileOutputStream = null;
            if (cursor != null) {
            }
            if (inputStreamOpenInputStream != null) {
            }
            if (fileOutputStream == null) {
            }
        }
        fileOutputStream.close();
        return file == 0 ? "" : file.getAbsolutePath();
    }

    /* renamed from: S */
    public final Map<String, String> m92003S(String json) {
        if (json != null && !C26115u.m106829l(json)) {
            try {
                JSONObject jSONObject = (JSONObject) new JSONTokener(json).nextValue();
                HashMap map = new HashMap();
                Iterator itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String str = (String) itKeys.next();
                    map.put(str, jSONObject.getString(str));
                }
                return map;
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* renamed from: U */
    public void m92005U(String name, String parmName1, String parmValue1, String parmName2, String parmValue2) {
        m91917r(name, String.format("{'%s':'%s','%s':'%s'}", parmName1, parmValue1, parmName2, parmValue2));
    }

    /* renamed from: I */
    public final Intent m91994I() {
        Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        Intent intentM91997L = m91997L(m91996K());
        intentM91997L.putExtra("android.intent.extra.INTENT", intent);
        return intentM91997L;
    }

    /* renamed from: J */
    public final Intent m91995J() {
        return new Intent("android.media.action.VIDEO_CAPTURE");
    }

    /* renamed from: K */
    public final Intent m91996K() {
        if (ContextCompat.checkSelfPermission(this.f84530a, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this.f84530a, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this.f84530a, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
            return null;
        }
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        m92006V(new File(C39258a.m159705g(m91909j(), C39258a.f142641e, new String[0]).getDirectory(), System.currentTimeMillis() + C19747o.f72588d).getAbsolutePath());
        intent.putExtra("output", Uri.fromFile(new File(m92002Q())));
        return intent;
    }

    /* renamed from: L */
    public final Intent m91997L(Intent... intents) {
        Intent intent = new Intent("android.intent.action.CHOOSER");
        intent.putExtra("android.intent.extra.INITIAL_INTENTS", intents);
        intent.putExtra("android.intent.extra.TITLE", "File Chooser");
        return intent;
    }

    /* renamed from: M */
    public final Intent m91998M() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        Intent intentM91997L = m91997L(m91996K(), m91995J(), m92001P());
        intentM91997L.putExtra("android.intent.extra.INTENT", intent);
        return intentM91997L;
    }

    /* renamed from: N */
    public final Intent m91999N() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        Intent intentM91997L = m91997L(new Intent[0]);
        intentM91997L.putExtra("android.intent.extra.INTENT", intent);
        return intentM91997L;
    }

    /* renamed from: O */
    public final Intent m92000O() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        Intent intentM91997L = m91997L(m91996K());
        intentM91997L.putExtra("android.intent.extra.INTENT", intent);
        return intentM91997L;
    }

    /* renamed from: P */
    public final Intent m92001P() {
        return new Intent("android.provider.MediaStore.RECORD_SOUND");
    }

    /* renamed from: Q */
    public String m92002Q() {
        return this.f84614l;
    }

    /* renamed from: T */
    public void m92004T(String acceptType) {
        Intent intentM91994I = acceptType.equals("image") ? m91994I() : acceptType.equals("image_file") ? m92000O() : acceptType.equals("file") ? m91999N() : m91998M();
        if (intentM91994I == null) {
            return;
        }
        m91910k().startActivityForResult(intentM91994I, 112);
    }

    /* renamed from: V */
    public void m92006V(String mCameraFilePath) {
        this.f84614l = mCameraFilePath;
    }

    /* renamed from: X */
    public final String m92008X(Uri uri) {
        try {
            return C26117w.m106860l(this.f84530a, uri);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        UploadService.BinderC22874a binderC22874a = this.f84615m;
        if (binderC22874a != null) {
            binderC22874a.m91852g();
            this.f84530a.unbindService(this.f84616n);
        }
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("type");
            String strOptString2 = jSONObject.optString("name");
            String strOptString3 = jSONObject.optString("url");
            this.f84618p = jSONObject.optInt("flag");
            if (strOptString3 == null || strOptString2 == null) {
                return;
            }
            try {
                m91917r(f84607t, String.format("{'%s':'%s'}", "uuid", m92007W(strOptString3, strOptString, null, strOptString2, null)));
            } catch (JSONException e11) {
                e = e11;
                e.printStackTrace();
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    public C22916h(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84616n = new c();
        this.f84530a.bindService(new Intent(this.f84530a, (Class<?>) UploadService.class), this.f84616n, 1);
    }

    /* renamed from: W */
    public String m92007W(String url, String acceptType, String textJsonFiled, String fileName, String headJson) {
        String string = UUID.randomUUID().toString();
        UploadInfo uploadInfo = new UploadInfo();
        this.f84613k = uploadInfo;
        uploadInfo.setUrl(url);
        this.f84613k.setAcceptType(acceptType);
        this.f84613k.setTextJsonFiled(textJsonFiled);
        this.f84613k.setFileName(fileName);
        this.f84613k.setHeadJson(headJson);
        this.f84613k.setUuid(string);
        m92004T(acceptType);
        return string;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) throws Throwable {
        Uri uriFromFile;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 112) {
            String strM91993R = null;
            if (data != null && resultCode == -1) {
                uriFromFile = data.getData();
            } else {
                uriFromFile = null;
            }
            if (uriFromFile == null && data == null && resultCode == -1) {
                String str = this.f84614l;
                if (str == null) {
                    str = "";
                }
                File file = new File(str);
                if (file.exists()) {
                    uriFromFile = Uri.fromFile(file);
                    C33617e.m135922q(m91909j(), file, null);
                }
            }
            if (uriFromFile != null) {
                if (uriFromFile.toString().startsWith(CommonUtility.PREFIX_URI)) {
                    try {
                        strM91993R = m91993R(uriFromFile);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } else {
                    strM91993R = uriFromFile.getPath();
                }
                if (this.f84615m != null && this.f84613k != null && strM91993R != null) {
                    File file2 = new File(strM91993R);
                    if (file2.isFile()) {
                        HashMap map = new HashMap();
                        map.put(this.f84613k.getFileName(), file2);
                        this.f84617o = new b();
                        this.f84615m.m91847b(this.f84613k.getUuid(), this.f84613k.getUrl(), m92003S(this.f84613k.getTextJsonFiled()), map, m92003S(this.f84613k.getHeadJson()), this.f84618p, this.f84617o);
                    }
                }
            }
        }
    }
}
