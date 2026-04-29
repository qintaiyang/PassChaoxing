package cn.fly.tools.utils;

import android.os.Parcelable;
import cn.fly.FlySDK;
import cn.fly.commons.C2881x;
import cn.fly.tools.utils.FlyPersistence;
import java.util.List;
import java.util.Map;

/* renamed from: cn.fly.tools.utils.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3006g {

    /* renamed from: a */
    private static volatile C3006g f4440a;

    /* renamed from: b */
    private SharePrefrenceHelper f4441b;

    /* renamed from: a */
    public static C3006g m4981a() {
        if (f4440a == null) {
            synchronized (C3006g.class) {
                try {
                    if (f4440a == null) {
                        f4440a = new C3006g();
                    }
                } finally {
                }
            }
        }
        return f4440a;
    }

    /* renamed from: b */
    public static String m4982b() {
        return "dhp_1";
    }

    /* renamed from: c */
    public static boolean m4983c() {
        if (FlySDK.getContext() != null) {
            return SharePrefrenceHelper.isMpfFileExist(FlySDK.getContext(), "dhp", 1);
        }
        return false;
    }

    /* renamed from: d */
    public long m5022d(String str) {
        return this.f4441b.getLong(str);
    }

    /* renamed from: b */
    public String m5017b(String str, String str2) {
        return this.f4441b.getString(str, str2);
    }

    /* renamed from: d */
    public <T extends Parcelable> T[] m5023d(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return (T[]) this.f4441b.getParcelArrayThrowable(str, cls);
    }

    /* renamed from: e */
    public long m5024e(String str) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getLongThrowable(str);
    }

    /* renamed from: f */
    public int m5025f(String str) {
        return this.f4441b.getInt(str);
    }

    /* renamed from: g */
    public double m5026g(String str) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getDoubleThrowable(str);
    }

    /* renamed from: h */
    public Object m5027h(String str) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getThrowable(str);
    }

    /* renamed from: i */
    public void m5028i(String str) {
        this.f4441b.remove(str);
    }

    private C3006g() {
        if (this.f4441b == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            this.f4441b = sharePrefrenceHelper;
            sharePrefrenceHelper.m4899a("dhp", 1);
            this.f4441b.open("dhp", 1, C2881x.m3681b("016c'eeKbRcbdeEeSeggigchjgggegdiegkgh"));
        }
    }

    /* renamed from: b */
    public String m5016b(String str) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getStringThrowable(str);
    }

    /* renamed from: c */
    public String m5019c(String str, String str2) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getStringThrowable(str, str2);
    }

    /* renamed from: b */
    public int m5014b(String str, int i9) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getIntThrowable(str, i9);
    }

    /* renamed from: c */
    public boolean m5021c(String str) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getBooleanThrowable(str);
    }

    /* renamed from: b */
    public <T extends Parcelable> Map<String, T> m5018b(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getParcelMapThrowable(str, cls);
    }

    /* renamed from: c */
    public <T extends Parcelable> List<T> m5020c(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getParcelListThrowable(str, cls);
    }

    /* renamed from: b */
    public Object m5015b(String str, Object obj) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getThrowable(str, obj);
    }

    /* renamed from: a */
    public void m5004a(String str, String str2) {
        this.f4441b.putString(str, str2);
    }

    /* renamed from: a */
    public void m5005a(String str, String str2, long j9) {
        this.f4441b.putString(str, str2, j9);
    }

    /* renamed from: a */
    public String m4989a(String str) {
        return this.f4441b.getString(str);
    }

    /* renamed from: a */
    public void m4994a(String str, Boolean bool) {
        this.f4441b.putBoolean(str, bool);
    }

    /* renamed from: a */
    public void m4995a(String str, Boolean bool, long j9) {
        this.f4441b.putBoolean(str, bool, j9);
    }

    /* renamed from: a */
    public boolean m5012a(String str, boolean z9) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getBooleanThrowable(str, z9);
    }

    /* renamed from: a */
    public void m5000a(String str, Long l9) {
        this.f4441b.putLong(str, l9);
    }

    /* renamed from: a */
    public void m5001a(String str, Long l9, long j9) {
        this.f4441b.putLong(str, l9, j9);
    }

    /* renamed from: a */
    public long m4986a(String str, long j9) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getLongThrowable(str, j9);
    }

    /* renamed from: a */
    public void m4998a(String str, Integer num) {
        this.f4441b.putInt(str, num);
    }

    /* renamed from: a */
    public void m4999a(String str, Integer num, long j9) {
        this.f4441b.putInt(str, num, j9);
    }

    /* renamed from: a */
    public int m4985a(String str, int i9) {
        return this.f4441b.getInt(str, i9);
    }

    /* renamed from: a */
    public void m4996a(String str, Double d10) {
        this.f4441b.putDouble(str, d10);
    }

    /* renamed from: a */
    public void m4997a(String str, Double d10, long j9) {
        this.f4441b.putDouble(str, d10, j9);
    }

    /* renamed from: a */
    public double m4984a(String str, double d10) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getDoubleThrowable(str, d10);
    }

    /* renamed from: a */
    public void m4992a(String str, Parcelable parcelable) {
        this.f4441b.putParcel(str, parcelable);
    }

    /* renamed from: a */
    public void m4993a(String str, Parcelable parcelable, long j9) {
        this.f4441b.putParcel(str, parcelable, j9);
    }

    /* renamed from: a */
    public <T extends Parcelable> T m4987a(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return (T) this.f4441b.getParcelThrowable(str, cls);
    }

    /* renamed from: a */
    public <T> T m4988a(String str, Class<T> cls, T t9) throws FlyPersistence.NoValidDataException {
        return (T) this.f4441b.getParcelThrowable(str, cls, t9);
    }

    /* renamed from: a */
    public <T extends Parcelable> void m5008a(String str, Map<String, T> map) {
        this.f4441b.putParcelMap(str, map);
    }

    /* renamed from: a */
    public <T extends Parcelable> void m5009a(String str, Map<String, T> map, long j9) {
        this.f4441b.putParcelMap(str, map, j9);
    }

    /* renamed from: a */
    public <T extends Parcelable> Map<String, T> m4991a(String str, Class<T> cls, Map<String, T> map) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getParcelMapThrowable(str, cls, map);
    }

    /* renamed from: a */
    public <T extends Parcelable> void m5006a(String str, List<T> list) {
        this.f4441b.putParcelList(str, list);
    }

    /* renamed from: a */
    public <T extends Parcelable> void m5007a(String str, List<T> list, long j9) {
        this.f4441b.putParcelList(str, list, j9);
    }

    /* renamed from: a */
    public <T extends Parcelable> List<T> m4990a(String str, Class<T> cls, List<T> list) throws FlyPersistence.NoValidDataException {
        return this.f4441b.getParcelListThrowable(str, cls, list);
    }

    /* renamed from: a */
    public <T extends Parcelable> void m5010a(String str, T[] tArr) {
        this.f4441b.putParcelArray(str, tArr);
    }

    /* renamed from: a */
    public <T extends Parcelable> void m5011a(String str, T[] tArr, long j9) {
        this.f4441b.putParcelArray(str, tArr, j9);
    }

    /* renamed from: a */
    public <T extends Parcelable> T[] m5013a(String str, Class<T> cls, T[] tArr) throws FlyPersistence.NoValidDataException {
        return (T[]) this.f4441b.getParcelArrayThrowable(str, cls, tArr);
    }

    /* renamed from: a */
    public void m5002a(String str, Object obj) {
        this.f4441b.put(str, obj);
    }

    /* renamed from: a */
    public void m5003a(String str, Object obj, long j9) {
        this.f4441b.put(str, obj, j9);
    }
}
