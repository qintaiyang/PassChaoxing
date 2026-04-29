package com.efs.sdk.base.core.p285d;

import com.efs.sdk.base.core.config.GlobalInfo;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p280a.C25488a;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.protocol.record.AbsRecordLog;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25526b extends AbsRecordLog {

    /* renamed from: a */
    private String f97219a;

    /* renamed from: b */
    private String f97220b;

    /* renamed from: c */
    private String f97221c;

    /* renamed from: d */
    private String f97222d;

    /* renamed from: e */
    private long f97223e;

    /* renamed from: f */
    private long f97224f;

    public C25526b(String str, String str2, String str3) {
        super("wa");
        this.f97223e = 0L;
        this.f97224f = 0L;
        this.f97219a = str;
        this.f97220b = str2;
        this.f97222d = str3;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:SS", Locale.CHINA);
        C25488a.m104239a();
        this.f97221c = simpleDateFormat.format(new Date(C25488a.m104242b()));
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final String generateString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("lt=event`");
        sb2.append("ev_ct=");
        sb2.append(this.f97219a);
        sb2.append("`");
        sb2.append("ev_ac=");
        sb2.append(this.f97220b);
        sb2.append("`");
        sb2.append("tm=");
        sb2.append(this.f97221c);
        sb2.append("`");
        sb2.append("dn=");
        sb2.append(this.f97222d);
        sb2.append("`");
        for (Map.Entry<String, Object> entry : this.dataMap.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append("=");
            sb2.append(entry.getValue());
            sb2.append("`");
        }
        return sb2.subSequence(0, sb2.length() - 1).toString();
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final String getLinkId() {
        return "";
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final String getLinkKey() {
        return "";
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final long getLogBeginTime() {
        return this.f97223e;
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final long getLogEndTime() {
        return this.f97224f;
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final void insertGlobal(GlobalInfo globalInfo) {
        this.dataMap.putAll(globalInfo.getGlobalInfoMap());
        this.dataMap.putAll(ControllerCenter.getGlobalEnvStruct().getPublicParamMap());
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final void setLogBeginTime(long j11) {
        this.f97223e = j11;
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final void setLogEndTime(long j11) {
        this.f97224f = j11;
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final byte[] generate() {
        String strGenerateString = generateString();
        if (ControllerCenter.getGlobalEnvStruct().isPrintLogDetail()) {
            Log.m104359i("efs.base", strGenerateString);
        }
        return strGenerateString.getBytes();
    }
}
