package com.rkcloud.conferenceengine.http;

import com.squareup.moshi.InterfaceC30153g;
import com.squareup.moshi.InterfaceC30155i;
import kotlin.jvm.internal.C35645f0;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC30155i(generateAdapter = true)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Member {

    /* renamed from: a */
    public final int f113556a;

    /* renamed from: b */
    public final String f113557b;

    /* renamed from: c */
    public final String f113558c;

    /* renamed from: d */
    public final int f113559d;

    /* renamed from: e */
    public final String f113560e;

    /* renamed from: f */
    public final String f113561f;

    /* renamed from: g */
    public final int f113562g;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Member)) {
            return false;
        }
        Member member = (Member) obj;
        return this.f113556a == member.f113556a && C35645f0.m144267g(this.f113557b, member.f113557b) && C35645f0.m144267g(this.f113558c, member.f113558c) && this.f113559d == member.f113559d && C35645f0.m144267g(this.f113560e, member.f113560e) && C35645f0.m144267g(this.f113561f, member.f113561f) && this.f113562g == member.f113562g;
    }

    public Member(@InterfaceC30153g(name = "audioState") int i11, @InterfaceC30153g(name = "joinTime") String joinTime, @InterfaceC30153g(name = "leaveTime") String leaveTime, @InterfaceC30153g(name = "shareState") int i12, @InterfaceC30153g(name = "userId") String userId, @InterfaceC30153g(name = C41199a.f149530c) String userName, @InterfaceC30153g(name = "videoState") int i13) {
        C35645f0.m144276p(joinTime, "joinTime");
        C35645f0.m144276p(leaveTime, "leaveTime");
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(userName, "userName");
        this.f113556a = i11;
        this.f113557b = joinTime;
        this.f113558c = leaveTime;
        this.f113559d = i12;
        this.f113560e = userId;
        this.f113561f = userName;
        this.f113562g = i13;
    }

    /* renamed from: a */
    public final int m121192a() {
        return this.f113556a;
    }

    /* renamed from: b */
    public final String m121193b() {
        return this.f113557b;
    }

    /* renamed from: c */
    public final String m121194c() {
        return this.f113558c;
    }

    public final Member copy(@InterfaceC30153g(name = "audioState") int i11, @InterfaceC30153g(name = "joinTime") String joinTime, @InterfaceC30153g(name = "leaveTime") String leaveTime, @InterfaceC30153g(name = "shareState") int i12, @InterfaceC30153g(name = "userId") String userId, @InterfaceC30153g(name = C41199a.f149530c) String userName, @InterfaceC30153g(name = "videoState") int i13) {
        C35645f0.m144276p(joinTime, "joinTime");
        C35645f0.m144276p(leaveTime, "leaveTime");
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(userName, "userName");
        return new Member(i11, joinTime, leaveTime, i12, userId, userName, i13);
    }

    /* renamed from: d */
    public final int m121195d() {
        return this.f113559d;
    }

    /* renamed from: e */
    public final String m121196e() {
        return this.f113560e;
    }

    /* renamed from: f */
    public final String m121197f() {
        return this.f113561f;
    }

    /* renamed from: g */
    public final int m121198g() {
        return this.f113562g;
    }

    public int hashCode() {
        return (((((((((((this.f113556a * 31) + this.f113557b.hashCode()) * 31) + this.f113558c.hashCode()) * 31) + this.f113559d) * 31) + this.f113560e.hashCode()) * 31) + this.f113561f.hashCode()) * 31) + this.f113562g;
    }

    public String toString() {
        return "Member(audioState=" + this.f113556a + ", joinTime=" + this.f113557b + ", leaveTime=" + this.f113558c + ", shareState=" + this.f113559d + ", userId=" + this.f113560e + ", userName=" + this.f113561f + ", videoState=" + this.f113562g + ")";
    }
}
