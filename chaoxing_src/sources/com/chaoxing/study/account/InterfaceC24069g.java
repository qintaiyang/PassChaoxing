package com.chaoxing.study.account;

import okhttp3.RequestBody;
import p921rh.C39569b;
import p994uo.C40550a;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40251o;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC24069g {
    @InterfaceC40251o
    /* renamed from: a */
    InterfaceC39530d<LoginResult> m98097a(@InterfaceC40261y String str, @InterfaceC40237a RequestBody requestBody);

    @InterfaceC40251o("v11/loginregister")
    @InterfaceC40241e
    /* renamed from: b */
    InterfaceC39530d<PassportResult> m98098b(@InterfaceC40239c("logininfo") String str, @InterfaceC40239c("cfid") String str2, @InterfaceC40239c("countrycode") String str3, @InterfaceC40239c(C40550a.f147934l) int i11, @InterfaceC40239c("roleSelect") boolean z11, @InterfaceC40239c("entype") int i12);

    @InterfaceC40251o
    /* renamed from: c */
    InterfaceC39530d<LoginResult> m98099c(@InterfaceC40261y String str, @InterfaceC40237a RequestBody requestBody);

    @InterfaceC40251o("api/switchlogin")
    @InterfaceC40241e
    /* renamed from: d */
    InterfaceC39530d<PassportResult> m98100d(@InterfaceC40239c(C39569b.a.f143600m) String str);

    @InterfaceC40251o
    /* renamed from: e */
    InterfaceC39530d<PassportResult> m98101e(@InterfaceC40261y String str);

    @InterfaceC40251o("api/sendcaptcha")
    @InterfaceC40241e
    /* renamed from: f */
    InterfaceC39530d<RequestCodeResult> m98102f(@InterfaceC40239c("to") String str, @InterfaceC40239c("countrycode") String str2, @InterfaceC40239c("type") String str3, @InterfaceC40239c("time") long j11, @InterfaceC40239c("enc") String str4);

    @InterfaceC40251o
    /* renamed from: g */
    InterfaceC39530d<LoginResult> m98103g(@InterfaceC40261y String str, @InterfaceC40237a RequestBody requestBody);
}
