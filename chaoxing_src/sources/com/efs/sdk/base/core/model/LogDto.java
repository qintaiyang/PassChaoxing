package com.efs.sdk.base.core.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.protocol.ILogProtocol;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LogDto {

    /* renamed from: a */
    private C25532a f97243a;

    /* renamed from: b */
    private C25533b f97244b = new C25533b();

    /* renamed from: c */
    private byte[] f97245c;

    /* renamed from: d */
    private File f97246d;

    public static LogDto buildLogDto(ILogProtocol iLogProtocol) {
        LogDto logDto = null;
        try {
            LogDto logDto2 = new LogDto(iLogProtocol.getLogType(), iLogProtocol.getLogProtocol());
            try {
                int bodyType = iLogProtocol.getBodyType();
                if (bodyType != 0) {
                    if (bodyType == 1) {
                        logDto2.setLogBodyType(1);
                        logDto2.setFile(new File(iLogProtocol.getFilePath()));
                        return logDto2;
                    }
                    Log.m104367w("efs.base", "Can not support body type: " + iLogProtocol.getBodyType());
                    return logDto2;
                }
                logDto2.setLogBodyType(0);
                logDto2.setData(iLogProtocol.generate());
                if (Constants.LOG_TYPE_CODELOGPERF.equals(logDto2.getLogType())) {
                    logDto2.setUid(ControllerCenter.getGlobalEnvStruct().getLogUid());
                    logDto2.setDid(ControllerCenter.getGlobalEnvStruct().getLogDid());
                    logDto2.setBeginTime(iLogProtocol.getLogBeginTime());
                    logDto2.setEndTime(iLogProtocol.getLogEndTime());
                }
                return logDto2;
            } catch (Exception e11) {
                e = e11;
                logDto = logDto2;
                Log.m104356e("efs.base", "log send error", e);
                return logDto;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    public long getBeginTime() {
        return this.f97243a.f97256j;
    }

    public String getCp() {
        return this.f97243a.f97250d;
    }

    public byte[] getData() {
        return this.f97245c;
    }

    public int getDe() {
        return this.f97243a.f97251e;
    }

    public String getDid() {
        return this.f97243a.f97255i;
    }

    public long getEndTime() {
        return this.f97243a.f97257k;
    }

    public File getFile() {
        return this.f97246d;
    }

    public int getLogBodyType() {
        return this.f97243a.f97249c;
    }

    public int getLogCnt() {
        return this.f97243a.f97253g;
    }

    public byte getLogProtocol() {
        return this.f97243a.f97248b;
    }

    public String getLogType() {
        return this.f97243a.f97247a;
    }

    @Nullable
    public HttpResponse getResponseDto() {
        return this.f97244b.f97260c;
    }

    public String getUid() {
        return this.f97243a.f97254h;
    }

    public boolean isCp() {
        return !"none".equals(this.f97243a.f97250d);
    }

    public boolean isDe() {
        return 1 != this.f97243a.f97251e;
    }

    public boolean isLimitByFlow() {
        return this.f97244b.f97259b;
    }

    public boolean isSendImediately() {
        return this.f97244b.f97258a;
    }

    public void setBeginTime(long j11) {
        this.f97243a.f97256j = j11;
    }

    public void setCp(String str) {
        this.f97243a.f97250d = str;
    }

    public void setData(byte[] bArr) {
        this.f97245c = bArr;
        m104349a();
    }

    public void setDe(int i11) {
        this.f97243a.f97251e = i11;
        m104349a();
    }

    public void setDid(String str) {
        this.f97243a.f97255i = str;
    }

    public void setEndTime(long j11) {
        this.f97243a.f97257k = j11;
    }

    public void setFile(File file) {
        this.f97246d = file;
    }

    public void setLimitByFlow(boolean z11) {
        this.f97244b.f97259b = z11;
    }

    public void setLogBodyType(int i11) {
        this.f97243a.f97249c = i11;
    }

    public void setLogCnt(int i11) {
        this.f97243a.f97253g = i11;
    }

    public void setResponseDto(@NonNull HttpResponse httpResponse) {
        this.f97244b.f97260c = httpResponse;
    }

    public void setSendImediately(boolean z11) {
        this.f97244b.f97258a = z11;
    }

    public void setUid(String str) {
        this.f97243a.f97254h = str;
    }

    public LogDto(String str, byte b11) {
        this.f97243a = new C25532a(str, b11);
    }

    /* renamed from: a */
    private void m104349a() {
        if (getLogBodyType() == 0 && getData() != null) {
            this.f97243a.f97252f = getData().length;
        } else if (getLogBodyType() == 1 && getFile().exists()) {
            this.f97243a.f97252f = getFile().length();
        }
    }

    public long getBodySize() {
        m104349a();
        return this.f97243a.f97252f;
    }
}
