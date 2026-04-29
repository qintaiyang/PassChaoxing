package com.hihonor.push.sdk;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.hihonor.push.framework.aidl.DataBuffer;
import com.hihonor.push.framework.aidl.IMessageEntity;
import com.hihonor.push.framework.aidl.IPushCallback;
import com.hihonor.push.framework.aidl.MessageCodec;
import com.hihonor.push.framework.aidl.entity.ResponseHeader;
import com.hihonor.push.sdk.C27197z;
import com.hihonor.push.sdk.common.data.ApiException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BinderC27161h0 extends IPushCallback.Stub {

    /* renamed from: a */
    public final Object f102271a;

    /* renamed from: b */
    public final InterfaceC27164i0 f102272b;

    @Override // com.hihonor.push.framework.aidl.IPushCallback
    public void onResult(DataBuffer dataBuffer) {
        Log.i("IPCCallback", "onResult parse start.");
        Bundle header = dataBuffer.getHeader();
        Bundle body = dataBuffer.getBody();
        ResponseHeader responseHeader = new ResponseHeader();
        MessageCodec.parseMessageEntity(header, responseHeader);
        Object obj = this.f102271a;
        if (obj instanceof IMessageEntity) {
            MessageCodec.parseMessageEntity(body, (IMessageEntity) obj);
        }
        InterfaceC27164i0 interfaceC27164i0 = this.f102272b;
        ApiException apiException = new ApiException(responseHeader.getStatusCode(), responseHeader.getStatusMessage());
        Object obj2 = this.f102271a;
        C27197z.b bVar = (C27197z.b) interfaceC27164i0;
        bVar.getClass();
        C27197z c27197z = C27197z.f102340c;
        AbstractC27156f1<?> abstractC27156f1 = bVar.f102349a;
        c27197z.getClass();
        Log.i("HonorApiManager", "sendResolveResult start");
        Handler handler = c27197z.f102341a;
        handler.sendMessage(handler.obtainMessage(2, abstractC27156f1));
        bVar.f102349a.m109293b(apiException, obj2);
        Log.i("IPCCallback", "onResult parse end.");
    }

    public BinderC27161h0(Object obj, InterfaceC27164i0 interfaceC27164i0) {
        this.f102271a = obj;
        this.f102272b = interfaceC27164i0;
    }
}
