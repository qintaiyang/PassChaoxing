package com.huawei.hms.api;

import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.core.aidl.CodecLookup;
import com.huawei.hms.core.aidl.DataBuffer;
import com.huawei.hms.core.aidl.IAIDLCallback;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.MessageCodec;
import com.huawei.hms.core.aidl.ResponseHeader;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.log.HMSLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class IPCCallback extends IAIDLCallback.Stub {
    private static final String TAG = "IPCCallback";
    private final DatagramTransport.InterfaceC27840a mCallback;
    private final Class<? extends IMessageEntity> mResponseClass;

    public IMessageEntity newResponseInstance() {
        Class<? extends IMessageEntity> cls = this.mResponseClass;
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException | InstantiationException e11) {
            HMSLog.m112534e(TAG, "In newResponseInstance, instancing exception." + e11.getMessage());
            return null;
        }
    }

    public IPCCallback(Class<? extends IMessageEntity> cls, DatagramTransport.InterfaceC27840a interfaceC27840a) {
        this.mResponseClass = cls;
        this.mCallback = interfaceC27840a;
    }

    @Override // com.huawei.hms.core.aidl.IAIDLCallback
    public void call(DataBuffer dataBuffer) throws RemoteException {
        IMessageEntity iMessageEntityNewResponseInstance;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (dataBuffer != null && !TextUtils.isEmpty(dataBuffer.URI)) {
            MessageCodec messageCodecFind = CodecLookup.find(dataBuffer.getProtocol());
            if (dataBuffer.getBodySize() > 0) {
                iMessageEntityNewResponseInstance = newResponseInstance();
                if (iMessageEntityNewResponseInstance != null) {
                    messageCodecFind.decode(dataBuffer.getBody(), iMessageEntityNewResponseInstance);
                }
            } else {
                iMessageEntityNewResponseInstance = null;
            }
            DatagramTransport.InterfaceC27840a interfaceC27840a = this.mCallback;
            if (interfaceC27840a != null) {
                if (dataBuffer.header != null) {
                    ResponseHeader responseHeader = new ResponseHeader();
                    messageCodecFind.decode(dataBuffer.header, responseHeader);
                    this.mCallback.mo112488a(responseHeader.getStatusCode(), iMessageEntityNewResponseInstance);
                } else {
                    interfaceC27840a.mo112488a(0, iMessageEntityNewResponseInstance);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        HMSLog.m112534e(TAG, "In call, URI cannot be empty.");
        RemoteException remoteException = new RemoteException();
        NBSRunnableInstrumentation.sufRunMethod(this);
        throw remoteException;
    }
}
