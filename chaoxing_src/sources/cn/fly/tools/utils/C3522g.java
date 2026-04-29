package cn.fly.tools.utils;

import android.os.Parcelable;
import cn.fly.FlySDK;
import cn.fly.commons.C3397x;
import cn.fly.tools.utils.FlyPersistence;
import java.util.List;
import java.util.Map;

/* renamed from: cn.fly.tools.utils.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3522g {

    /* renamed from: a */
    private static volatile C3522g f6147a;

    /* renamed from: b */
    private SharePrefrenceHelper f6148b;

    /* renamed from: a */
    public static C3522g m8272a() {
        if (f6147a == null) {
            synchronized (C3522g.class) {
                try {
                    if (f6147a == null) {
                        f6147a = new C3522g();
                    }
                } finally {
                }
            }
        }
        return f6147a;
    }

    /* renamed from: b */
    public static String m8273b() {
        return "dhp_1";
    }

    /* renamed from: c */
    public static boolean m8274c() {
        if (FlySDK.getContext() != null) {
            return SharePrefrenceHelper.isMpfFileExist(FlySDK.getContext(), "dhp", 1);
        }
        return false;
    }

    /* renamed from: d */
    public long m8313d(String str) {
        return this.f6148b.getLong(str);
    }

    /* renamed from: b */
    public String m8308b(String str, String str2) {
        return this.f6148b.getString(str, str2);
    }

    /* renamed from: d */
    public <T extends Parcelable> T[] m8314d(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return (T[]) this.f6148b.getParcelArrayThrowable(str, cls);
    }

    /* renamed from: e */
    public long m8315e(String str) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getLongThrowable(str);
    }

    /* renamed from: f */
    public int m8316f(String str) {
        return this.f6148b.getInt(str);
    }

    /* renamed from: g */
    public double m8317g(String str) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getDoubleThrowable(str);
    }

    /* renamed from: h */
    public Object m8318h(String str) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getThrowable(str);
    }

    /* renamed from: i */
    public void m8319i(String str) {
        this.f6148b.remove(str);
    }

    private C3522g() {
        if (this.f6148b == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            this.f6148b = sharePrefrenceHelper;
            sharePrefrenceHelper.m8190a("dhp", 1);
            this.f6148b.open("dhp", 1, C3397x.m6972b("016c'eeKbRcbdeEeSeggigchjgggegdiegkgh"));
        }
    }

    /* renamed from: b */
    public String m8307b(String str) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getStringThrowable(str);
    }

    /* renamed from: c */
    public String m8310c(String str, String str2) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getStringThrowable(str, str2);
    }

    /* renamed from: b */
    public int m8305b(String str, int i11) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getIntThrowable(str, i11);
    }

    /* renamed from: c */
    public boolean m8312c(String str) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getBooleanThrowable(str);
    }

    /* renamed from: b */
    public <T extends Parcelable> Map<String, T> m8309b(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getParcelMapThrowable(str, cls);
    }

    /* renamed from: c */
    public <T extends Parcelable> List<T> m8311c(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getParcelListThrowable(str, cls);
    }

    /* renamed from: b */
    public Object m8306b(String str, Object obj) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getThrowable(str, obj);
    }

    /* renamed from: a */
    public void m8295a(String str, String str2) {
        this.f6148b.putString(str, str2);
    }

    /* renamed from: a */
    public void m8296a(String str, String str2, long j11) {
        this.f6148b.putString(str, str2, j11);
    }

    /* renamed from: a */
    public String m8280a(String str) {
        return this.f6148b.getString(str);
    }

    /* renamed from: a */
    public void m8285a(String str, Boolean bool) {
        this.f6148b.putBoolean(str, bool);
    }

    /* renamed from: a */
    public void m8286a(String str, Boolean bool, long j11) {
        this.f6148b.putBoolean(str, bool, j11);
    }

    /* renamed from: a */
    public boolean m8303a(String str, boolean z11) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getBooleanThrowable(str, z11);
    }

    /* renamed from: a */
    public void m8291a(String str, Long l11) {
        this.f6148b.putLong(str, l11);
    }

    /* renamed from: a */
    public void m8292a(String str, Long l11, long j11) {
        this.f6148b.putLong(str, l11, j11);
    }

    /* renamed from: a */
    public long m8277a(String str, long j11) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getLongThrowable(str, j11);
    }

    /* renamed from: a */
    public void m8289a(String str, Integer num) {
        this.f6148b.putInt(str, num);
    }

    /* renamed from: a */
    public void m8290a(String str, Integer num, long j11) {
        this.f6148b.putInt(str, num, j11);
    }

    /* renamed from: a */
    public int m8276a(String str, int i11) {
        return this.f6148b.getInt(str, i11);
    }

    /* renamed from: a */
    public void m8287a(String str, Double d11) {
        this.f6148b.putDouble(str, d11);
    }

    /* renamed from: a */
    public void m8288a(String str, Double d11, long j11) {
        this.f6148b.putDouble(str, d11, j11);
    }

    /* renamed from: a */
    public double m8275a(String str, double d11) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getDoubleThrowable(str, d11);
    }

    /* renamed from: a */
    public void m8283a(String str, Parcelable parcelable) {
        this.f6148b.putParcel(str, parcelable);
    }

    /* renamed from: a */
    public void m8284a(String str, Parcelable parcelable, long j11) {
        this.f6148b.putParcel(str, parcelable, j11);
    }

    /* renamed from: a */
    public <T extends Parcelable> T m8278a(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return (T) this.f6148b.getParcelThrowable(str, cls);
    }

    /* renamed from: a */
    public <T> T m8279a(String str, Class<T> cls, T t11) throws FlyPersistence.NoValidDataException {
        return (T) this.f6148b.getParcelThrowable(str, cls, t11);
    }

    /* renamed from: a */
    public <T extends Parcelable> void m8299a(String str, Map<String, T> map) {
        this.f6148b.putParcelMap(str, map);
    }

    /* renamed from: a */
    public <T extends Parcelable> void m8300a(String str, Map<String, T> map, long j11) {
        this.f6148b.putParcelMap(str, map, j11);
    }

    /* renamed from: a */
    public <T extends Parcelable> Map<String, T> m8282a(String str, Class<T> cls, Map<String, T> map) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getParcelMapThrowable(str, cls, map);
    }

    /* renamed from: a */
    public <T extends Parcelable> void m8297a(String str, List<T> list) {
        this.f6148b.putParcelList(str, list);
    }

    /* renamed from: a */
    public <T extends Parcelable> void m8298a(String str, List<T> list, long j11) {
        this.f6148b.putParcelList(str, list, j11);
    }

    /* renamed from: a */
    public <T extends Parcelable> List<T> m8281a(String str, Class<T> cls, List<T> list) throws FlyPersistence.NoValidDataException {
        return this.f6148b.getParcelListThrowable(str, cls, list);
    }

    /* renamed from: a */
    public <T extends Parcelable> void m8301a(String str, T[] tArr) {
        this.f6148b.putParcelArray(str, tArr);
    }

    /* renamed from: a */
    public <T extends Parcelable> void m8302a(String str, T[] tArr, long j11) {
        this.f6148b.putParcelArray(str, tArr, j11);
    }

    /* renamed from: a */
    public <T extends Parcelable> T[] m8304a(String str, Class<T> cls, T[] tArr) throws FlyPersistence.NoValidDataException {
        return (T[]) this.f6148b.getParcelArrayThrowable(str, cls, tArr);
    }

    /* renamed from: a */
    public void m8293a(String str, Object obj) {
        this.f6148b.put(str, obj);
    }

    /* renamed from: a */
    public void m8294a(String str, Object obj, long j11) {
        this.f6148b.put(str, obj, j11);
    }
}
