package i10;

import android.media.AudioDeviceInfo;
import f10.C32941a;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i10.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C33794r {

    /* renamed from: a */
    public static final C33794r f129166a = new C33794r();

    /* renamed from: b */
    public static final ConcurrentHashMap f129167b = new ConcurrentHashMap();

    /* renamed from: a */
    public final C32941a m136789a() {
        Object next;
        Collection collectionValues = f129167b.values();
        C35645f0.m144275o(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AudioDeviceInfo audioDeviceInfoM136753a = C33777i.m136753a(next);
            C33794r c33794r = f129166a;
            C35645f0.m144273m(audioDeviceInfoM136753a);
            if (c33794r.m136791c(audioDeviceInfoM136753a)) {
                break;
            }
        }
        AudioDeviceInfo audioDeviceInfoM136753a2 = C33777i.m136753a(next);
        if (audioDeviceInfoM136753a2 != null) {
            return new C32941a(C33793q.f129164a.m136776b(audioDeviceInfoM136753a2.getType()), audioDeviceInfoM136753a2.getProductName().toString());
        }
        return null;
    }

    /* renamed from: b */
    public final C32941a m136790b(String name) {
        C35645f0.m144276p(name, "name");
        int iHashCode = name.hashCode();
        if (iHashCode == -1290540065) {
            if (name.equals("SPEAKER")) {
                return m136796h();
            }
            return null;
        }
        if (iHashCode == 76105038) {
            if (name.equals("PHONE")) {
                return m136794f();
            }
            return null;
        }
        if (iHashCode == 460509838) {
            if (name.equals("BLUETOOTH")) {
                return m136789a();
            }
            return null;
        }
        if (iHashCode == 1513303650 && name.equals("HEADSET")) {
            return m136792d();
        }
        return null;
    }

    /* renamed from: c */
    public final boolean m136791c(AudioDeviceInfo audioDeviceInfo) {
        C35645f0.m144276p(audioDeviceInfo, "<this>");
        return audioDeviceInfo.getType() == 7;
    }

    /* renamed from: d */
    public final C32941a m136792d() {
        Object next;
        Collection collectionValues = f129167b.values();
        C35645f0.m144275o(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AudioDeviceInfo audioDeviceInfoM136753a = C33777i.m136753a(next);
            C33794r c33794r = f129166a;
            C35645f0.m144273m(audioDeviceInfoM136753a);
            if (c33794r.m136795g(audioDeviceInfoM136753a)) {
                break;
            }
        }
        AudioDeviceInfo audioDeviceInfoM136753a2 = C33777i.m136753a(next);
        if (audioDeviceInfoM136753a2 != null) {
            return new C32941a(C33793q.f129164a.m136776b(audioDeviceInfoM136753a2.getType()), audioDeviceInfoM136753a2.getProductName().toString());
        }
        return null;
    }

    /* renamed from: e */
    public final boolean m136793e(AudioDeviceInfo audioDeviceInfo) {
        C35645f0.m144276p(audioDeviceInfo, "<this>");
        return audioDeviceInfo.getType() == 1;
    }

    /* renamed from: f */
    public final C32941a m136794f() {
        Object next;
        Collection collectionValues = f129167b.values();
        C35645f0.m144275o(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AudioDeviceInfo audioDeviceInfoM136753a = C33777i.m136753a(next);
            C33794r c33794r = f129166a;
            C35645f0.m144273m(audioDeviceInfoM136753a);
            if (c33794r.m136793e(audioDeviceInfoM136753a)) {
                break;
            }
        }
        AudioDeviceInfo audioDeviceInfoM136753a2 = C33777i.m136753a(next);
        if (audioDeviceInfoM136753a2 != null) {
            return new C32941a(C33793q.f129164a.m136776b(audioDeviceInfoM136753a2.getType()), audioDeviceInfoM136753a2.getProductName().toString());
        }
        return null;
    }

    /* renamed from: g */
    public final boolean m136795g(AudioDeviceInfo audioDeviceInfo) {
        C35645f0.m144276p(audioDeviceInfo, "<this>");
        return audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 11;
    }

    /* renamed from: h */
    public final C32941a m136796h() {
        Object next;
        Collection collectionValues = f129167b.values();
        C35645f0.m144275o(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AudioDeviceInfo audioDeviceInfoM136753a = C33777i.m136753a(next);
            C33794r c33794r = f129166a;
            C35645f0.m144273m(audioDeviceInfoM136753a);
            if (c33794r.m136797i(audioDeviceInfoM136753a)) {
                break;
            }
        }
        AudioDeviceInfo audioDeviceInfoM136753a2 = C33777i.m136753a(next);
        if (audioDeviceInfoM136753a2 != null) {
            return new C32941a(C33793q.f129164a.m136776b(audioDeviceInfoM136753a2.getType()), audioDeviceInfoM136753a2.getProductName().toString());
        }
        return null;
    }

    /* renamed from: i */
    public final boolean m136797i(AudioDeviceInfo audioDeviceInfo) {
        C35645f0.m144276p(audioDeviceInfo, "<this>");
        return audioDeviceInfo.getType() == 2;
    }

    /* renamed from: j */
    public final ConcurrentHashMap m136798j() {
        return f129167b;
    }
}
