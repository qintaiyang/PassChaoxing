package af;

import android.text.TextUtils;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.hyphenate.chat.EMGroup;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: af.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0139f {

    /* renamed from: a */
    public EMGroup f423a;

    /* renamed from: b */
    public String f424b;

    /* renamed from: c */
    public String f425c;

    /* renamed from: d */
    public List<String> f426d;

    /* renamed from: e */
    public List<String> f427e;

    /* renamed from: f */
    public String f428f;

    /* renamed from: g */
    public String f429g;

    /* renamed from: h */
    public int f430h = -1;

    /* renamed from: i */
    public C0134a f431i;

    /* renamed from: a */
    public List<String> m689a() {
        EMGroup eMGroup;
        List<String> list = this.f427e;
        if ((list == null || list.isEmpty()) && (eMGroup = this.f423a) != null) {
            this.f427e = eMGroup.getAdminList();
        }
        return new ArrayList(this.f427e);
    }

    /* renamed from: b */
    public C0134a m690b() {
        if (this.f431i == null) {
            C0134a c0134a = new C0134a();
            this.f431i = c0134a;
            c0134a.m657o(this.f423a);
        }
        return this.f431i;
    }

    /* renamed from: c */
    public String m691c() {
        EMGroup eMGroup;
        if (this.f429g == null && (eMGroup = this.f423a) != null) {
            this.f429g = eMGroup.getDescription();
        }
        return this.f429g;
    }

    /* renamed from: d */
    public EMGroup m692d() {
        return this.f423a;
    }

    /* renamed from: e */
    public String m693e() {
        EMGroup eMGroup;
        if (this.f424b == null && (eMGroup = this.f423a) != null) {
            this.f424b = eMGroup.getGroupId();
        }
        return this.f424b;
    }

    /* renamed from: f */
    public String m694f() {
        EMGroup eMGroup;
        if (TextUtils.isEmpty(this.f425c) && (eMGroup = this.f423a) != null) {
            this.f425c = eMGroup.getGroupName();
        }
        return this.f425c;
    }

    /* renamed from: g */
    public int m695g() {
        return this.f423a.getMaxUserCount();
    }

    /* renamed from: h */
    public int m696h() {
        EMGroup eMGroup;
        if (this.f430h <= 0 && (eMGroup = this.f423a) != null) {
            this.f430h = C8717g0.m33289k0(eMGroup);
        }
        return this.f430h;
    }

    /* renamed from: i */
    public List<String> m697i() {
        EMGroup eMGroup;
        List<String> list = this.f426d;
        if ((list == null || list.isEmpty()) && (eMGroup = this.f423a) != null) {
            this.f426d = eMGroup.getMembers();
        }
        return new ArrayList(this.f426d);
    }

    /* renamed from: j */
    public String m698j() {
        EMGroup eMGroup;
        if (this.f428f == null && (eMGroup = this.f423a) != null) {
            this.f428f = eMGroup.getOwner();
        }
        return this.f428f;
    }

    public C0139f(EMGroup emGroup) {
        this.f423a = emGroup;
    }
}
