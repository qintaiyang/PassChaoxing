package p1084xf;

import com.chaoxing.mobile.conferencesw.bean.MeetRole;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xf.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41385d {

    /* renamed from: a */
    public MeetRole f150588a;

    /* renamed from: b */
    public String f150589b;

    /* renamed from: c */
    public String f150590c;

    /* renamed from: a */
    public String m167646a() {
        return this.f150589b;
    }

    /* renamed from: b */
    public String m167647b() {
        return this.f150590c;
    }

    /* renamed from: c */
    public MeetRole m167648c() {
        return this.f150588a;
    }

    /* renamed from: d */
    public void m167649d(String chatId) {
        this.f150589b = chatId;
    }

    /* renamed from: e */
    public void m167650e(String puid) {
        this.f150590c = puid;
    }

    /* renamed from: f */
    public void m167651f(MeetRole role) {
        this.f150588a = role;
    }

    public String toString() {
        return "MeetRoleChangerEvent{role=" + this.f150588a + ", chatId='" + this.f150589b + "', puid='" + this.f150590c + "'}";
    }

    public C41385d(MeetRole role, String chatId, String puid) {
        this.f150588a = role;
        this.f150589b = chatId;
        this.f150590c = puid;
    }
}
