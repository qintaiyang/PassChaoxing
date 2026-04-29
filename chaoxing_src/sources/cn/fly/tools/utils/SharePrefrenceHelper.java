package cn.fly.tools.utils;

import android.content.Context;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.commons.C3386m;
import cn.fly.commons.C3391r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.p086b.C3451e;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.FlyPersistence;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SharePrefrenceHelper implements PublicMemberKeeper {
    public static final String SP_CACHE_FOLDER = C3386m.m6881a("005Rieffffgn3l");

    /* renamed from: a */
    private Context f6075a;

    /* renamed from: b */
    private volatile FlyPersistence f6076b;

    /* renamed from: cn.fly.tools.utils.SharePrefrenceHelper$a */
    public static final class C3513a {

        /* renamed from: c */
        private static File f6092c;

        /* renamed from: a */
        private File f6093a;

        /* renamed from: b */
        private HashMap<String, Object> f6094b = new HashMap<>();

        /* renamed from: a */
        private static synchronized File m8194a(Context context) {
            try {
                if (f6092c == null) {
                    f6092c = new File(context.getFilesDir(), SharePrefrenceHelper.SP_CACHE_FOLDER);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return f6092c;
        }

        /* renamed from: b */
        private void m8196b() {
            InputStreamReader inputStreamReader;
            BufferedReader bufferedReader;
            Throwable th2;
            FileInputStream fileInputStream;
            synchronized (this.f6094b) {
                File file = this.f6093a;
                if (file != null && file.exists()) {
                    try {
                        fileInputStream = new FileInputStream(this.f6093a);
                        try {
                            inputStreamReader = new InputStreamReader(fileInputStream, "utf-8");
                            try {
                                bufferedReader = new BufferedReader(inputStreamReader);
                            } catch (Throwable th3) {
                                bufferedReader = null;
                                th2 = th3;
                            }
                        } catch (Throwable th4) {
                            bufferedReader = null;
                            th2 = th4;
                            inputStreamReader = null;
                        }
                    } catch (Throwable th5) {
                        inputStreamReader = null;
                        bufferedReader = null;
                        th2 = th5;
                        fileInputStream = null;
                    }
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                            if (sb2.length() > 0) {
                                sb2.append("\n");
                            }
                            sb2.append(line);
                        }
                        this.f6094b = HashonHelper.fromJson(sb2.toString());
                        C3391r.m6924a(bufferedReader, inputStreamReader, fileInputStream);
                    } catch (Throwable th6) {
                        th2 = th6;
                        try {
                            FlyLog.getInstance().m7936w(th2);
                            C3391r.m6924a(bufferedReader, inputStreamReader, fileInputStream);
                        } catch (Throwable th7) {
                            C3391r.m6924a(bufferedReader, inputStreamReader, fileInputStream);
                            throw th7;
                        }
                    }
                }
            }
        }

        public C3513a(Context context, String str) {
            if (context != null) {
                try {
                    File file = new File(m8194a(context), str);
                    this.f6093a = file;
                    if (!file.getParentFile().exists()) {
                        this.f6093a.getParentFile().mkdirs();
                    }
                    if (!this.f6093a.exists()) {
                        this.f6093a.createNewFile();
                    }
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                    return;
                }
            }
            m8196b();
        }

        /* renamed from: a */
        public static synchronized boolean m8195a(Context context, String str) {
            return new File(m8194a(context), str).exists();
        }

        /* renamed from: a */
        public HashMap<String, Object> m8197a() {
            HashMap<String, Object> map;
            synchronized (this.f6094b) {
                map = new HashMap<>();
                map.putAll(this.f6094b);
            }
            return map;
        }
    }

    /* renamed from: b */
    private int m8186b(C3523h c3523h) {
        int iM8180a = 0;
        try {
            int iM8326b = c3523h.m8326b("key_o_verin", 0);
            if (iM8326b != 0) {
                return iM8326b;
            }
            iM8180a = m8180a();
            c3523h.m8322a("key_o_verin", iM8180a);
            return iM8180a;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return iM8180a;
        }
    }

    public Object get(String str) {
        return get(str, null);
    }

    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public boolean getBooleanThrowable(String str) throws FlyPersistence.NoValidDataException {
        return getBooleanThrowable(str, false);
    }

    public double getDouble(String str) {
        return getDouble(str, 0.0d);
    }

    public double getDoubleThrowable(String str) throws FlyPersistence.NoValidDataException {
        return getDoubleThrowable(str, 0.0d);
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public int getIntThrowable(String str) throws FlyPersistence.NoValidDataException {
        return getIntThrowable(str, 0);
    }

    public long getLong(String str) {
        return getLong(str, 0L);
    }

    public long getLongThrowable(String str) throws FlyPersistence.NoValidDataException {
        return getLongThrowable(str, 0L);
    }

    public <T extends Parcelable> T getParcel(String str, Class<T> cls) {
        return (T) getParcel(str, cls, null);
    }

    public <T extends Parcelable> T[] getParcelArray(String str, Class<T> cls) {
        return (T[]) getParcelArray(str, cls, null);
    }

    public <T extends Parcelable> T[] getParcelArrayThrowable(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return (T[]) getParcelArrayThrowable(str, cls, null);
    }

    public <T extends Parcelable> List<T> getParcelList(String str, Class<T> cls) {
        return getParcelList(str, cls, null);
    }

    public <T extends Parcelable> List<T> getParcelListThrowable(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return getParcelListThrowable(str, cls, null);
    }

    public <T extends Parcelable> Map<String, T> getParcelMap(String str, Class<T> cls) {
        return getParcelMap(str, cls, null);
    }

    public <T extends Parcelable> Map<String, T> getParcelMapThrowable(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return getParcelMapThrowable(str, cls, null);
    }

    public <T extends Parcelable> T getParcelThrowable(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return (T) getParcelThrowable(str, cls, null);
    }

    public String getString(String str) {
        return getString(str, "");
    }

    public String getStringThrowable(String str) throws FlyPersistence.NoValidDataException {
        return getStringThrowable(str, "");
    }

    public Object getThrowable(String str) throws FlyPersistence.NoValidDataException {
        return getThrowable(str, null);
    }

    public void open(String str) {
        open(str, 0);
    }

    public void put(String str, Object obj) {
        put(str, obj, 0L);
    }

    public void putBoolean(String str, Boolean bool) {
        putBoolean(str, bool, 0L);
    }

    public void putDouble(String str, Double d11) {
        putDouble(str, d11, 0L);
    }

    public void putInt(String str, Integer num) {
        putInt(str, num, 0L);
    }

    public void putLong(String str, Long l11) {
        putLong(str, l11, 0L);
    }

    public void putParcel(String str, Parcelable parcelable) {
        putParcel(str, parcelable, 0L);
    }

    public <T extends Parcelable> void putParcelArray(String str, T[] tArr) {
        putParcelArray(str, tArr, 0L);
    }

    public <T extends Parcelable> void putParcelList(String str, List<T> list) {
        putParcelList(str, list, 0L);
    }

    public <T extends Parcelable> void putParcelMap(String str, Map<String, T> map) {
        putParcelMap(str, map, 0L);
    }

    public void putString(String str, String str2) {
        putString(str, str2, 0L);
    }

    /* renamed from: c */
    private String m8189c(C3523h c3523h) {
        String strM8187b = "";
        try {
            String strM8328b = c3523h.m8328b("key_o_cdnm", "");
            if (!strM8328b.equals("")) {
                return strM8328b;
            }
            strM8187b = m8187b();
            c3523h.m8324a("key_o_cdnm", strM8187b);
            return strM8187b;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return strM8187b;
        }
    }

    public static boolean isMbSpFileExist(Context context, String str, int i11) {
        return C3513a.m8195a(context, str + "_" + i11);
    }

    public static boolean isMpfFileExist(Context context, String str, int i11) {
        return FlyPersistence.m7986a(context, str + "_" + i11);
    }

    public void clear() {
        if (this.f6076b != null) {
            try {
                this.f6076b.m7998a();
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
    }

    public Object get(String str, Object obj) {
        try {
            return getThrowable(str, obj);
        } catch (FlyPersistence.NoValidDataException unused) {
            return obj;
        }
    }

    @Deprecated
    public HashMap<String, Object> getAll() {
        if (this.f6076b != null) {
            try {
                return this.f6076b.m8000b();
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return new HashMap<>();
    }

    public boolean getBoolean(String str, boolean z11) {
        try {
            return getBooleanThrowable(str, z11);
        } catch (FlyPersistence.NoValidDataException unused) {
            return z11;
        }
    }

    public boolean getBooleanThrowable(String str, boolean z11) throws FlyPersistence.NoValidDataException {
        if (this.f6076b != null) {
            try {
                Object objM7996a = this.f6076b.m7996a((FlyPersistence.C3488e<Object>) new FlyPersistence.C3488e(str));
                if (objM7996a != null) {
                    return objM7996a instanceof Boolean ? ((Boolean) objM7996a).booleanValue() : ((Number) objM7996a).byteValue() == 1;
                }
            } catch (FlyPersistence.NoValidDataException e11) {
                throw e11;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return z11;
            }
        }
        return z11;
    }

    public double getDouble(String str, double d11) {
        try {
            return getDoubleThrowable(str, d11);
        } catch (FlyPersistence.NoValidDataException unused) {
            return d11;
        }
    }

    public double getDoubleThrowable(String str, double d11) throws FlyPersistence.NoValidDataException {
        if (this.f6076b != null) {
            try {
                Double d12 = (Double) this.f6076b.m7996a(new FlyPersistence.C3488e(str));
                if (d12 != null) {
                    return d12.doubleValue();
                }
            } catch (FlyPersistence.NoValidDataException e11) {
                throw e11;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return d11;
            }
        }
        return d11;
    }

    public int getInt(String str, int i11) {
        try {
            return getIntThrowable(str, i11);
        } catch (FlyPersistence.NoValidDataException unused) {
            return i11;
        }
    }

    public int getIntThrowable(String str, int i11) throws FlyPersistence.NoValidDataException {
        if (this.f6076b != null) {
            try {
                Integer num = (Integer) this.f6076b.m7996a(new FlyPersistence.C3488e(str));
                if (num != null) {
                    return num.intValue();
                }
            } catch (FlyPersistence.NoValidDataException e11) {
                throw e11;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return i11;
            }
        }
        return i11;
    }

    public long getLong(String str, long j11) {
        try {
            return getLongThrowable(str, j11);
        } catch (FlyPersistence.NoValidDataException unused) {
            return j11;
        }
    }

    public long getLongThrowable(String str, long j11) throws FlyPersistence.NoValidDataException {
        if (this.f6076b != null) {
            try {
                Long l11 = (Long) this.f6076b.m7996a(new FlyPersistence.C3488e(str));
                if (l11 != null) {
                    return l11.longValue();
                }
            } catch (FlyPersistence.NoValidDataException e11) {
                throw e11;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return j11;
            }
        }
        return j11;
    }

    public <T extends Parcelable> T getParcel(String str, Class<T> cls, T t11) {
        try {
            return (T) getParcelThrowable(str, cls, t11);
        } catch (FlyPersistence.NoValidDataException unused) {
            return t11;
        }
    }

    public <T extends Parcelable> T[] getParcelArray(String str, Class<T> cls, T[] tArr) {
        try {
            return (T[]) getParcelArrayThrowable(str, cls, tArr);
        } catch (FlyPersistence.NoValidDataException unused) {
            return tArr;
        }
    }

    public <T extends Parcelable> T[] getParcelArrayThrowable(String str, final Class<T> cls, final T[] tArr) throws FlyPersistence.NoValidDataException {
        if (this.f6076b != null) {
            try {
                T[] tArr2 = (T[]) ((Parcelable[]) this.f6076b.m7996a((FlyPersistence.C3488e) new FlyPersistence.C3488e<T[]>(str) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.8
                    /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/Object;)[TT; */
                    @Override // cn.fly.tools.utils.FlyPersistence.C3488e
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Parcelable[] mo8014a(Object obj) {
                        if (obj == null) {
                            return tArr;
                        }
                        HashMap[] mapArr = (HashMap[]) obj;
                        Parcelable[] parcelableArr = (Parcelable[]) Array.newInstance((Class<?>) cls, mapArr.length);
                        for (int i11 = 0; i11 < parcelableArr.length; i11++) {
                            parcelableArr[i11] = FlyPersistence.C3485b.m8006a((HashMap<Byte, Object>) mapArr[i11]).m8008a((FlyPersistence.C3485b) null);
                        }
                        return parcelableArr;
                    }
                }));
                if (tArr2 != null) {
                    return tArr2;
                }
            } catch (FlyPersistence.NoValidDataException e11) {
                throw e11;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return tArr;
            }
        }
        return tArr;
    }

    public <T extends Parcelable> List<T> getParcelList(String str, Class<T> cls, List<T> list) {
        try {
            return getParcelListThrowable(str, cls, list);
        } catch (FlyPersistence.NoValidDataException unused) {
            return list;
        }
    }

    public <T extends Parcelable> List<T> getParcelListThrowable(String str, Class<T> cls, final List<T> list) throws FlyPersistence.NoValidDataException {
        if (this.f6076b != null) {
            try {
                List<T> list2 = (List) this.f6076b.m7996a((FlyPersistence.C3488e) new FlyPersistence.C3488e<List<T>>(str) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.6
                    @Override // cn.fly.tools.utils.FlyPersistence.C3488e
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public List<T> mo8014a(Object obj) {
                        if (obj == null) {
                            return list;
                        }
                        List list3 = (List) obj;
                        ArrayList linkedList = (!(list3 instanceof ArrayList) && (list3 instanceof LinkedList)) ? new LinkedList() : new ArrayList();
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            linkedList.add(FlyPersistence.C3485b.m8006a((HashMap<Byte, Object>) it.next()).m8008a((FlyPersistence.C3485b) null));
                        }
                        return linkedList;
                    }
                });
                if (list2 != null) {
                    return list2;
                }
            } catch (FlyPersistence.NoValidDataException e11) {
                throw e11;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return list;
            }
        }
        return list;
    }

    public <T extends Parcelable> Map<String, T> getParcelMap(String str, Class<T> cls, Map<String, T> map) {
        try {
            return getParcelMapThrowable(str, cls, map);
        } catch (FlyPersistence.NoValidDataException unused) {
            return map;
        }
    }

    public <T extends Parcelable> Map<String, T> getParcelMapThrowable(String str, Class<T> cls, final Map<String, T> map) throws FlyPersistence.NoValidDataException {
        if (this.f6076b != null) {
            try {
                Map<String, T> map2 = (Map) this.f6076b.m7996a((FlyPersistence.C3488e) new FlyPersistence.C3488e<Map<String, T>>(str) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.4
                    @Override // cn.fly.tools.utils.FlyPersistence.C3488e
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Map<String, T> mo8014a(Object obj) {
                        if (obj == null) {
                            return map;
                        }
                        Map map3 = (Map) obj;
                        HashMap map4 = map3 instanceof HashMap ? new HashMap() : map3 instanceof Hashtable ? new Hashtable() : map3 instanceof TreeMap ? new TreeMap() : new HashMap();
                        for (Map.Entry entry : map3.entrySet()) {
                            map4.put(entry.getKey(), FlyPersistence.C3485b.m8006a((HashMap<Byte, Object>) entry.getValue()).m8008a((FlyPersistence.C3485b) null));
                        }
                        return (Map<String, T>) map4;
                    }
                });
                if (map2 != null) {
                    return map2;
                }
            } catch (FlyPersistence.NoValidDataException e11) {
                throw e11;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return map;
            }
        }
        return map;
    }

    public <T> T getParcelThrowable(String str, Class<T> cls, final T t11) throws FlyPersistence.NoValidDataException {
        if (this.f6076b != null) {
            try {
                T t12 = (T) this.f6076b.m7996a(new FlyPersistence.C3488e<T>(str) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.2
                    @Override // cn.fly.tools.utils.FlyPersistence.C3488e
                    /* renamed from: a */
                    public T mo8014a(Object obj) {
                        return obj != null ? (T) FlyPersistence.C3485b.m8006a((HashMap<Byte, Object>) obj).m8008a((FlyPersistence.C3485b) t11) : (T) t11;
                    }
                });
                if (t12 != null) {
                    return t12;
                }
            } catch (FlyPersistence.NoValidDataException e11) {
                throw e11;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return t11;
            }
        }
        return t11;
    }

    public String getString(String str, String str2) {
        try {
            return getStringThrowable(str, str2);
        } catch (FlyPersistence.NoValidDataException unused) {
            return str2;
        }
    }

    public String getStringThrowable(String str, String str2) throws FlyPersistence.NoValidDataException {
        if (this.f6076b != null) {
            try {
                String str3 = (String) this.f6076b.m7996a(new FlyPersistence.C3488e(str));
                if (!TextUtils.isEmpty(str3)) {
                    return str3;
                }
            } catch (FlyPersistence.NoValidDataException e11) {
                throw e11;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return str2;
            }
        }
        return str2;
    }

    public Object getThrowable(String str, final Object obj) throws FlyPersistence.NoValidDataException {
        if (this.f6076b != null) {
            try {
                Object objM7996a = this.f6076b.m7996a(new FlyPersistence.C3488e<Object>(str) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.9
                    @Override // cn.fly.tools.utils.FlyPersistence.C3488e
                    /* renamed from: a */
                    public Object mo8014a(Object obj2) {
                        if (obj2 == null) {
                            return obj;
                        }
                        if ((obj2 instanceof String) && SharePrefrenceHelper.this.m8188b((String) obj2)) {
                            try {
                                return SharePrefrenceHelper.this.m8182a(Base64.decode((String) obj2, 2));
                            } catch (Throwable th2) {
                                FlyLog.getInstance().m7919d("Expected exc: " + th2.getMessage(), new Object[0]);
                            }
                        }
                        return obj2;
                    }
                });
                if (objM7996a != null) {
                    if ((objM7996a instanceof String) && m8188b((String) objM7996a)) {
                        try {
                            return m8182a(Base64.decode((String) objM7996a, 2));
                        } catch (Throwable th2) {
                            FlyLog.getInstance().m7919d("Expected exc: " + th2.getMessage(), new Object[0]);
                        }
                    }
                    return objM7996a;
                }
            } catch (FlyPersistence.NoValidDataException e11) {
                throw e11;
            } catch (Throwable th3) {
                FlyLog.getInstance().m7920d(th3);
                return obj;
            }
        }
        return obj;
    }

    public void open(String str, int i11) {
        open(str, i11, null);
    }

    public void put(String str, Object obj, long j11) {
        if (this.f6076b != null) {
            try {
                this.f6076b.m7997a(new FlyPersistence.C3493j(str, obj, j11));
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
    }

    @Deprecated
    public void putAll(HashMap<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public void putBoolean(String str, Boolean bool, long j11) {
        if (this.f6076b == null || bool == null) {
            return;
        }
        try {
            this.f6076b.m7997a(new FlyPersistence.C3493j(str, Byte.valueOf(bool.booleanValue() ? (byte) 1 : (byte) 0), j11));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    public void putDouble(String str, Double d11, long j11) {
        if (this.f6076b == null || d11 == null) {
            return;
        }
        try {
            this.f6076b.m7997a(new FlyPersistence.C3493j(str, d11, j11));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    public void putInt(String str, Integer num, long j11) {
        if (this.f6076b == null || num == null) {
            return;
        }
        try {
            this.f6076b.m7997a(new FlyPersistence.C3493j(str, num, j11));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    public void putLong(String str, Long l11, long j11) {
        if (this.f6076b == null || l11 == null) {
            return;
        }
        try {
            this.f6076b.m7997a(new FlyPersistence.C3493j(str, l11, j11));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    @Deprecated
    public void putObj(String str, Object obj) {
        if (obj == null && this.f6076b != null) {
            remove(str);
        } else if (this.f6076b != null) {
            put(str, obj);
        }
    }

    public void putParcel(String str, Parcelable parcelable, long j11) {
        if (this.f6076b != null) {
            try {
                this.f6076b.m7997a(new FlyPersistence.C3493j(str, parcelable, j11) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.1
                    @Override // cn.fly.tools.utils.FlyPersistence.C3493j
                    /* renamed from: c */
                    public Object mo8123c() {
                        Object objM8122b = m8122b();
                        if (objM8122b != null) {
                            return new FlyPersistence.C3485b((Parcelable) objM8122b).m8010b();
                        }
                        return null;
                    }
                });
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
    }

    public <T extends Parcelable> void putParcelArray(String str, T[] tArr, long j11) {
        if (this.f6076b == null || tArr == null || tArr.length <= 0) {
            return;
        }
        try {
            this.f6076b.m7997a(new FlyPersistence.C3493j(str, tArr, j11) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.7
                @Override // cn.fly.tools.utils.FlyPersistence.C3493j
                /* renamed from: c */
                public Object mo8123c() {
                    Object objM8122b = m8122b();
                    if (objM8122b != null) {
                        Parcelable[] parcelableArr = (Parcelable[]) objM8122b;
                        int length = parcelableArr.length;
                        HashMap[] mapArr = new HashMap[length];
                        for (int i11 = 0; i11 < length; i11++) {
                            mapArr[i11] = new FlyPersistence.C3485b(parcelableArr[i11]).m8010b();
                        }
                        return mapArr;
                    }
                    return null;
                }
            });
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    public <T extends Parcelable> void putParcelList(String str, List<T> list, long j11) {
        if (this.f6076b == null || list == null || list.isEmpty()) {
            return;
        }
        this.f6076b.m7997a(new FlyPersistence.C3493j(str, list, j11) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.5
            @Override // cn.fly.tools.utils.FlyPersistence.C3493j
            /* renamed from: c */
            public Object mo8123c() {
                List arrayList;
                Object objM8122b = m8122b();
                if (objM8122b != null) {
                    if (!(objM8122b instanceof ArrayList) && (objM8122b instanceof LinkedList)) {
                        arrayList = new LinkedList();
                    } else {
                        arrayList = new ArrayList();
                    }
                    Iterator it = ((List) objM8122b).iterator();
                    while (it.hasNext()) {
                        arrayList.add(new FlyPersistence.C3485b((Parcelable) it.next()).m8010b());
                    }
                    return arrayList;
                }
                return null;
            }
        });
    }

    public <T extends Parcelable> void putParcelMap(String str, Map<String, T> map, long j11) {
        if (this.f6076b == null || map == null || map.isEmpty()) {
            return;
        }
        try {
            this.f6076b.m7997a(new FlyPersistence.C3493j(str, map, j11) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.3
                @Override // cn.fly.tools.utils.FlyPersistence.C3493j
                /* renamed from: c */
                public Object mo8123c() {
                    Map map2;
                    Object objM8122b = m8122b();
                    if (objM8122b != null) {
                        if (objM8122b instanceof HashMap) {
                            map2 = new HashMap();
                        } else if (objM8122b instanceof Hashtable) {
                            map2 = new Hashtable();
                        } else if (objM8122b instanceof TreeMap) {
                            map2 = new TreeMap();
                        } else {
                            map2 = new HashMap();
                        }
                        for (Map.Entry entry : ((Map) objM8122b).entrySet()) {
                            map2.put(entry.getKey(), new FlyPersistence.C3485b((Parcelable) entry.getValue()).m8010b());
                        }
                        return map2;
                    }
                    return null;
                }
            });
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    public void putString(String str, String str2, long j11) {
        if (this.f6076b != null) {
            try {
                this.f6076b.m7997a(new FlyPersistence.C3493j(str, str2, j11));
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
    }

    public void remove(String str) {
        if (this.f6076b != null) {
            try {
                this.f6076b.m7999a(str);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
    }

    public SharePrefrenceHelper(Context context) {
        if (context != null) {
            this.f6075a = context.getApplicationContext();
        }
    }

    /* renamed from: a */
    public void m8190a(String str, int i11) {
        String str2 = str + "_" + i11;
        FlyLog.getInstance().m7919d("[CKCMP] mpf ck os, f: " + str2, new Object[0]);
        C3523h c3523h = new C3523h(this.f6075a, "ovsp_" + str2);
        if (m8185a(c3523h) && FlyPersistence.m7990b(this.f6075a, str2)) {
            c3523h.m8329b();
        }
    }

    @Deprecated
    public Object getObj(String str, Object obj) {
        return get(str, obj);
    }

    public void open(String str, int i11, String str2) {
        String str3 = str + "_" + i11;
        this.f6076b = new FlyPersistence(this.f6075a, str3, str2);
        m8183a(str3);
    }

    /* renamed from: b */
    private String m8187b() {
        return C3451e.m7745a(this.f6075a).m7748a("ro.build.version.release_or_codename");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m8188b(String str) {
        try {
            return Pattern.matches("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$", str);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return false;
        }
    }

    /* renamed from: a */
    private boolean m8185a(C3523h c3523h) {
        try {
            String strM8189c = m8189c(c3523h);
            String strM8187b = m8187b();
            int iM8186b = m8186b(c3523h);
            int iM8180a = m8180a();
            FlyLog.getInstance().m7919d("[CKCMP] mpf ck os, c_cn: " + strM8189c + ", r_cn: " + strM8187b + ", c_ov: " + iM8186b + ", r_ov: " + iM8180a, new Object[0]);
            return (strM8189c.equals(strM8187b) && iM8186b == iM8180a) ? false : true;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return false;
        }
    }

    /* renamed from: a */
    private int m8180a() {
        return Build.VERSION.SDK_INT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Object m8182a(byte[] bArr) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th2;
        ObjectInputStream objectInputStream;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    Object object = objectInputStream.readObject();
                    C3391r.m6924a(objectInputStream, byteArrayInputStream);
                    return object;
                } catch (Throwable th3) {
                    th2 = th3;
                    C3391r.m6924a(objectInputStream, byteArrayInputStream);
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
                objectInputStream = null;
            }
        } catch (Throwable th5) {
            byteArrayInputStream = null;
            th2 = th5;
            objectInputStream = null;
        }
    }

    /* renamed from: a */
    private void m8183a(String str) {
        HashMap<String, Object> mapM8197a;
        if (getBoolean("k_m_sp_cpt_dn") || !C3513a.m8195a(this.f6075a, str)) {
            return;
        }
        FlyLog.getInstance().m7919d("[MPF][" + str + "]Compat acquire", new Object[0]);
        C3513a c3513a = new C3513a(this.f6075a, str);
        if (this.f6076b != null) {
            mapM8197a = c3513a.m8197a();
            if (mapM8197a != null && !mapM8197a.isEmpty()) {
                putAll(mapM8197a);
            }
            putBoolean("k_m_sp_cpt_dn", Boolean.TRUE);
        } else {
            mapM8197a = null;
        }
        NLog flyLog = FlyLog.getInstance();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[MPF][");
        sb2.append(str);
        sb2.append("]Compat done, mv: ");
        sb2.append(mapM8197a != null ? Integer.valueOf(mapM8197a.size()) : null);
        flyLog.m7919d(sb2.toString(), new Object[0]);
    }
}
