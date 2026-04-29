package com.xiaomi.push;

import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31949d extends IOException {
    /* renamed from: a */
    public static C31949d m129127a() {
        return new C31949d("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    /* renamed from: b */
    public static C31949d m129128b() {
        return new C31949d("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* renamed from: c */
    public static C31949d m129129c() {
        return new C31949d("CodedInputStream encountered a malformed varint.");
    }

    /* renamed from: d */
    public static C31949d m129130d() {
        return new C31949d("Protocol message contained an invalid tag (zero).");
    }

    /* renamed from: e */
    public static C31949d m129131e() {
        return new C31949d("Protocol message end-group tag did not match expected tag.");
    }

    /* renamed from: f */
    public static C31949d m129132f() {
        return new C31949d("Protocol message tag had invalid wire type.");
    }

    /* renamed from: g */
    public static C31949d m129133g() {
        return new C31949d("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    /* renamed from: h */
    public static C31949d m129134h() {
        return new C31949d("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public C31949d(String str) {
        super(str);
    }
}
