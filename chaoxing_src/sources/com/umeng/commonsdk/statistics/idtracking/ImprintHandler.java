package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.analytics.pro.C30795ck;
import com.umeng.analytics.pro.C30801cq;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.internal.InterfaceC30950d;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback;
import com.umeng.commonsdk.statistics.proto.C30960d;
import com.umeng.commonsdk.statistics.proto.C30961e;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ImprintHandler implements FileLockCallback {

    /* renamed from: a */
    private static final String f119200a = "ImprintHandler";

    /* renamed from: k */
    private static Context f119207k = null;

    /* renamed from: l */
    private static FileLockUtil f119208l = null;

    /* renamed from: m */
    private static final int f119209m = 0;

    /* renamed from: n */
    private static final int f119210n = 1;

    /* renamed from: e */
    private InterfaceC30950d f119213e;

    /* renamed from: h */
    private C30933a f119214h = new C30933a();

    /* renamed from: i */
    private C30960d f119215i = null;

    /* renamed from: b */
    private static Object f119201b = new Object();

    /* renamed from: c */
    private static final String f119202c = C30761bd.m125244b().m125247b(C30761bd.f117864c);

    /* renamed from: d */
    private static final byte[] f119203d = "pbl0".getBytes();

    /* renamed from: f */
    private static Map<String, ArrayList<UMImprintChangeCallback>> f119204f = new HashMap();

    /* renamed from: g */
    private static Object f119205g = new Object();

    /* renamed from: j */
    private static ImprintHandler f119206j = null;

    /* renamed from: o */
    private static Map<String, UMImprintPreProcessCallback> f119211o = new HashMap();

    /* renamed from: p */
    private static Object f119212p = new Object();

    /* renamed from: a */
    private static void m126223a(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        synchronized (f119205g) {
            try {
                int i11 = 0;
                if (f119204f.containsKey(str)) {
                    ArrayList<UMImprintChangeCallback> arrayList = f119204f.get(str);
                    int size = arrayList.size();
                    ULog.m126178i("--->>> addCallback: before add: callbacks size is: " + size);
                    while (i11 < size) {
                        if (uMImprintChangeCallback == arrayList.get(i11)) {
                            ULog.m126178i("--->>> addCallback: callback has exist, just exit");
                            return;
                        }
                        i11++;
                    }
                    arrayList.add(uMImprintChangeCallback);
                    ULog.m126178i("--->>> addCallback: after add: callbacks size is: " + arrayList.size());
                } else {
                    ArrayList<UMImprintChangeCallback> arrayList2 = new ArrayList<>();
                    int size2 = arrayList2.size();
                    ULog.m126178i("--->>> addCallback: before add: callbacks size is: " + size2);
                    while (i11 < size2) {
                        if (uMImprintChangeCallback == arrayList2.get(i11)) {
                            ULog.m126178i("--->>> addCallback: callback has exist, just exit");
                            return;
                        }
                        i11++;
                    }
                    arrayList2.add(uMImprintChangeCallback);
                    ULog.m126178i("--->>> addCallback: after add: callbacks size is: " + arrayList2.size());
                    f119204f.put(str, arrayList2);
                }
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(f119207k, th2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2 A[Catch: all -> 0x00a4, DONT_GENERATE, TryCatch #0 {, blocks: (B:25:0x00a2, B:24:0x009d, B:8:0x000d, B:10:0x0015, B:12:0x0023, B:14:0x003f, B:16:0x0045, B:19:0x0060, B:20:0x0063, B:22:0x0082), top: B:31:0x000d, inners: #1 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m126225b(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        synchronized (f119205g) {
            try {
            } finally {
            }
            if (f119204f.containsKey(str)) {
                ArrayList<UMImprintChangeCallback> arrayList = f119204f.get(str);
                if (arrayList.size() > 0) {
                    int size = arrayList.size();
                    ULog.m126178i("--->>> removeCallback: before remove: callbacks size is: " + size);
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size) {
                            break;
                        }
                        if (uMImprintChangeCallback == arrayList.get(i11)) {
                            ULog.m126178i("--->>> removeCallback: remove index " + i11);
                            arrayList.remove(i11);
                            break;
                        }
                        i11++;
                    }
                    ULog.m126178i("--->>> removeCallback: after remove: callbacks size is: " + arrayList.size());
                    if (arrayList.size() == 0) {
                        ULog.m126178i("--->>> removeCallback: remove key from map: key = " + str);
                        f119204f.remove(str);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private boolean m126226c(C30960d c30960d) {
        if (!c30960d.m126437i().equals(m126230a(c30960d))) {
            return false;
        }
        for (C30961e c30961e : c30960d.m126430c().values()) {
            String strM126470h = c30961e.m126470h();
            if (!TextUtils.isEmpty(strM126470h)) {
                byte[] bArrReverseHexString = DataHelper.reverseHexString(strM126470h);
                byte[] bArrM126234a = m126234a(c30961e);
                for (int i11 = 0; i11 < 4; i11++) {
                    if (bArrReverseHexString[i11] != bArrM126234a[i11]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: d */
    private C30960d m126227d(C30960d c30960d) {
        Map<String, C30961e> mapM126430c = c30960d.m126430c();
        if (mapM126430c.containsKey(C30777bt.f118032f)) {
            mapM126430c.remove(C30777bt.f118032f);
            this.f119214h.m126242a(C30777bt.f118032f);
            c30960d.m126422a(c30960d.m126434f());
            c30960d.m126423a(m126230a(c30960d));
        }
        return c30960d;
    }

    /* renamed from: e */
    private C30960d m126228e(C30960d c30960d) {
        ArrayList<UMImprintChangeCallback> arrayList;
        boolean z11;
        ArrayList<UMImprintChangeCallback> arrayList2;
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        Map<String, C30961e> mapM126430c = c30960d.m126430c();
        ArrayList<String> arrayList3 = new ArrayList(mapM126430c.size() / 2);
        Iterator<Map.Entry<String, C30961e>> it = mapM126430c.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, C30961e> next = it.next();
            if (next.getValue().m126466d()) {
                String key = next.getKey();
                String str = next.getValue().f119366a;
                synchronized (f119212p) {
                    try {
                        z11 = !TextUtils.isEmpty(key) && f119211o.containsKey(key) && (uMImprintPreProcessCallback = f119211o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str);
                    } finally {
                    }
                }
                if (z11) {
                    arrayList3.add(key);
                }
                synchronized (f119205g) {
                    try {
                        if (!TextUtils.isEmpty(key) && f119204f.containsKey(key) && (arrayList2 = f119204f.get(key)) != null) {
                            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                                arrayList2.get(i11).onImprintValueChanged(key, str);
                            }
                        }
                    } finally {
                    }
                }
            } else {
                arrayList3.add(next.getKey());
            }
        }
        for (String str2 : arrayList3) {
            synchronized (f119205g) {
                try {
                    if (!TextUtils.isEmpty(str2) && f119204f.containsKey(str2) && (arrayList = f119204f.get(str2)) != null) {
                        for (int i12 = 0; i12 < arrayList.size(); i12++) {
                            arrayList.get(i12).onImprintValueChanged(str2, null);
                        }
                    }
                } finally {
                }
            }
            mapM126430c.remove(str2);
        }
        return c30960d;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str) {
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.idtracking.ImprintHandler$a */
    public static class C30933a {

        /* renamed from: a */
        private Map<String, String> f119216a = new HashMap();

        public C30933a() {
        }

        /* renamed from: b */
        private synchronized void m126239b(C30960d c30960d) {
            C30961e c30961e;
            if (c30960d != null) {
                if (c30960d.m126433e()) {
                    Map<String, C30961e> mapM126430c = c30960d.m126430c();
                    for (String str : mapM126430c.keySet()) {
                        if (!TextUtils.isEmpty(str) && (c30961e = mapM126430c.get(str)) != null) {
                            String strM126462b = c30961e.m126462b();
                            if (!TextUtils.isEmpty(strM126462b)) {
                                this.f119216a.put(str, strM126462b);
                                if (AnalyticsConstants.UM_DEBUG) {
                                    Log.i(ImprintHandler.f119200a, "imKey is " + str + ", imValue is " + strM126462b);
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        public synchronized void m126242a(String str) {
            Map<String, String> map = this.f119216a;
            if (map != null && map.size() > 0 && !TextUtils.isEmpty(str) && this.f119216a.containsKey(str)) {
                this.f119216a.remove(str);
            }
        }

        public C30933a(C30960d c30960d) {
            m126241a(c30960d);
        }

        /* renamed from: a */
        public void m126241a(C30960d c30960d) {
            if (c30960d == null) {
                return;
            }
            m126239b(c30960d);
        }

        /* renamed from: a */
        public synchronized String m126240a(String str, String str2) {
            if (!TextUtils.isEmpty(str) && this.f119216a.size() > 0) {
                String str3 = this.f119216a.get(str);
                return !TextUtils.isEmpty(str3) ? str3 : str2;
            }
            return str2;
        }
    }

    public static synchronized ImprintHandler getImprintService(Context context) {
        try {
            if (f119206j == null) {
                f119206j = new ImprintHandler(context);
                f119208l = new FileLockUtil();
                f119208l.doFileOperateion(new File(f119207k.getFilesDir(), f119202c), f119206j, 0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f119206j;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str, Object obj) {
        return false;
    }

    private ImprintHandler(Context context) {
        f119207k = context.getApplicationContext();
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(File file, int i11) {
        if (i11 == 0) {
            f119206j.m126229e();
        } else if (i11 == 1) {
            f119206j.m126222a(file);
        }
        return true;
    }

    public void registImprintCallback(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (!TextUtils.isEmpty(str) && uMImprintChangeCallback != null) {
            m126223a(str, uMImprintChangeCallback);
        }
    }

    public void registPreProcessCallback(String str, UMImprintPreProcessCallback uMImprintPreProcessCallback) {
        if (!TextUtils.isEmpty(str) && uMImprintPreProcessCallback != null) {
            synchronized (f119212p) {
                try {
                    if (!f119211o.containsKey(str)) {
                        f119211o.put(str, uMImprintPreProcessCallback);
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> registPreProcessCallback: key : " + str + " regist success.");
                    } else {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> key : " + str + " PreProcesser has registed!");
                    }
                } finally {
                }
            }
        }
    }

    public void unregistImprintCallback(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (!TextUtils.isEmpty(str) && uMImprintChangeCallback != null) {
            m126225b(str, uMImprintChangeCallback);
        }
    }

    /* renamed from: d */
    public void m126238d() throws IOException {
        if (this.f119215i == null || f119208l == null) {
            return;
        }
        File file = new File(f119207k.getFilesDir(), f119202c);
        if (!file.exists()) {
            try {
                try {
                    file.createNewFile();
                } catch (IOException e11) {
                    UMCrashManager.reportCrash(f119207k, e11);
                }
            } catch (IOException unused) {
                file.createNewFile();
            }
        }
        f119208l.doFileOperateion(file, f119206j, 1);
    }

    /* renamed from: c */
    public C30933a m126237c() {
        return this.f119214h;
    }

    /* renamed from: b */
    public void m126236b(C30960d c30960d) {
        C30960d c30960dM126221a;
        boolean zM126224a;
        if (c30960d == null) {
            if (AnalyticsConstants.UM_DEBUG) {
                UMRTLog.m125951d(UMRTLog.RTLOG_TAG, "Imprint is null");
                return;
            }
            return;
        }
        if (!m126226c(c30960d)) {
            if (AnalyticsConstants.UM_DEBUG) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "Imprint is not valid");
                return;
            }
            return;
        }
        boolean z11 = AnalyticsConstants.UM_DEBUG;
        HashMap map = new HashMap();
        synchronized (this) {
            try {
                C30960d c30960d2 = this.f119215i;
                C30960d c30960dM126227d = m126227d(c30960d);
                String strM126437i = null;
                String strM126437i2 = c30960d2 == null ? null : c30960d2.m126437i();
                if (c30960d2 == null) {
                    c30960dM126221a = m126228e(c30960dM126227d);
                } else {
                    c30960dM126221a = m126221a(c30960d2, c30960dM126227d, map);
                }
                this.f119215i = c30960dM126221a;
                if (c30960dM126221a != null) {
                    strM126437i = c30960dM126221a.m126437i();
                }
                zM126224a = m126224a(strM126437i2, strM126437i);
            } finally {
            }
        }
        C30960d c30960d3 = this.f119215i;
        if (c30960d3 != null && !zM126224a) {
            this.f119214h.m126241a(c30960d3);
            InterfaceC30950d interfaceC30950d = this.f119213e;
            if (interfaceC30950d != null) {
                interfaceC30950d.onImprintChanged(this.f119214h);
            }
        }
        if (map.size() > 0) {
            synchronized (f119205g) {
                try {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (!TextUtils.isEmpty(key) && f119204f.containsKey(key)) {
                            ULog.m126178i("--->>> target imprint key is: " + key + "; value is: " + value);
                            ArrayList<UMImprintChangeCallback> arrayList = f119204f.get(key);
                            if (arrayList != null) {
                                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                                    arrayList.get(i11).onImprintValueChanged(key, value);
                                }
                            }
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: a */
    public void m126232a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (f119212p) {
            try {
                if (f119211o.containsKey(str)) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: unregist [" + str + "] success.");
                    f119204f.remove(str);
                } else {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: can't find [" + str + "], pls regist first.");
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m126229e() {
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th2;
        File filesDir = f119207k.getFilesDir();
        String str = f119202c;
        File file = new File(filesDir, str);
        synchronized (f119201b) {
            if (file.exists()) {
                byte[] streamToByteArray = null;
                try {
                    fileInputStreamOpenFileInput = f119207k.openFileInput(str);
                    try {
                        try {
                            streamToByteArray = HelperUtils.readStreamToByteArray(fileInputStreamOpenFileInput);
                        } catch (Exception e11) {
                            e = e11;
                            e.printStackTrace();
                            HelperUtils.safeClose(fileInputStreamOpenFileInput);
                            if (streamToByteArray != null) {
                            }
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        HelperUtils.safeClose(fileInputStreamOpenFileInput);
                        throw th2;
                    }
                } catch (Exception e12) {
                    e = e12;
                    fileInputStreamOpenFileInput = null;
                } catch (Throwable th4) {
                    fileInputStreamOpenFileInput = null;
                    th2 = th4;
                    HelperUtils.safeClose(fileInputStreamOpenFileInput);
                    throw th2;
                }
                HelperUtils.safeClose(fileInputStreamOpenFileInput);
                if (streamToByteArray != null) {
                    try {
                        C30960d c30960d = new C30960d();
                        new C30795ck().m125468a(c30960d, streamToByteArray);
                        this.f119215i = c30960d;
                        this.f119214h.m126241a(c30960d);
                        this.f119215i = m126227d(this.f119215i);
                    } catch (Exception e13) {
                        e13.printStackTrace();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m126231a(InterfaceC30950d interfaceC30950d) {
        this.f119213e = interfaceC30950d;
    }

    /* renamed from: a */
    public String m126230a(C30960d c30960d) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : new TreeMap(c30960d.m126430c()).entrySet()) {
            sb2.append((String) entry.getKey());
            if (((C30961e) entry.getValue()).m126466d()) {
                sb2.append(((C30961e) entry.getValue()).m126462b());
            }
        }
        sb2.append(c30960d.f119348b);
        return HelperUtils.MD5(sb2.toString()).toLowerCase(Locale.US);
    }

    /* renamed from: a */
    public byte[] m126234a(C30961e c30961e) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(null);
        byteBufferAllocate.putLong(c30961e.m126467e());
        byte[] bArrArray = byteBufferAllocate.array();
        byte[] bArr = f119203d;
        byte[] bArr2 = new byte[4];
        for (int i11 = 0; i11 < 4; i11++) {
            bArr2[i11] = (byte) (bArrArray[i11] ^ bArr[i11]);
        }
        return bArr2;
    }

    /* renamed from: a */
    public byte[] m126233a() {
        try {
            synchronized (this) {
                try {
                    C30960d c30960d = this.f119215i;
                    if (c30960d == null) {
                        return null;
                    }
                    if (c30960d.m126427b() <= 0) {
                        return null;
                    }
                    return new C30801cq().m125480a(this.f119215i);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            UMCrashManager.reportCrash(f119207k, th3);
            return null;
        }
    }

    /* renamed from: b */
    public synchronized C30960d m126235b() {
        return this.f119215i;
    }

    /* renamed from: a */
    private boolean m126224a(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    /* renamed from: a */
    private C30960d m126221a(C30960d c30960d, C30960d c30960d2, Map<String, String> map) {
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        ArrayList<UMImprintChangeCallback> arrayList;
        if (c30960d2 == null) {
            return c30960d;
        }
        Map<String, C30961e> mapM126430c = c30960d.m126430c();
        for (Map.Entry<String, C30961e> entry : c30960d2.m126430c().entrySet()) {
            int i11 = 0;
            if (entry.getValue().m126466d()) {
                String key = entry.getKey();
                String str = entry.getValue().f119366a;
                synchronized (f119212p) {
                    try {
                        if (!TextUtils.isEmpty(key) && f119211o.containsKey(key) && (uMImprintPreProcessCallback = f119211o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str)) {
                            i11 = 1;
                        }
                    } finally {
                    }
                }
                if (i11 == 0) {
                    mapM126430c.put(entry.getKey(), entry.getValue());
                    synchronized (f119205g) {
                        try {
                            if (!TextUtils.isEmpty(key) && f119204f.containsKey(key) && f119204f.get(key) != null) {
                                map.put(key, str);
                            }
                        } finally {
                        }
                    }
                } else {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> merge: [" + key + "] should be ignored.");
                }
            } else {
                String key2 = entry.getKey();
                synchronized (f119205g) {
                    try {
                        if (!TextUtils.isEmpty(key2) && f119204f.containsKey(key2) && (arrayList = f119204f.get(key2)) != null) {
                            while (i11 < arrayList.size()) {
                                arrayList.get(i11).onImprintValueChanged(key2, null);
                                i11++;
                            }
                        }
                    } finally {
                    }
                }
                mapM126430c.remove(key2);
                this.f119214h.m126242a(key2);
            }
        }
        c30960d.m126422a(c30960d2.m126434f());
        c30960d.m126423a(m126230a(c30960d));
        return c30960d;
    }

    /* renamed from: a */
    private void m126222a(File file) {
        if (this.f119215i == null) {
            return;
        }
        try {
            synchronized (f119201b) {
                try {
                    byte[] bArrM125480a = new C30801cq().m125480a(this.f119215i);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(bArrM125480a);
                        fileOutputStream.flush();
                    } finally {
                        HelperUtils.safeClose(fileOutputStream);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
