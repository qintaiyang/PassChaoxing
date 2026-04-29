package com.networkbench.agent.impl.grpc;

import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.session.ISpan;
import com.networkbench.agent.impl.session.SpanStatus;
import io.grpc.CallOptions;
import io.grpc.Channel;
import io.grpc.ClientCall;
import io.grpc.ClientInterceptor;
import io.grpc.ClientInterceptors;
import io.grpc.ForwardingClientCall;
import io.grpc.ForwardingClientCallListener;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSGRPCInterceptor implements ClientInterceptor {

    /* renamed from: a */
    private static InterfaceC29242e f111004a = C29243f.m117462a();

    /* renamed from: b */
    private ISpan f111005b;

    public Channel intercept(Channel channel) {
        return ClientInterceptors.intercept(channel, new ClientInterceptor[]{this});
    }

    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions, Channel channel) {
        f111004a.mo117454a("ClientCall method:" + methodDescriptor.getServiceName() + ", method.toString:" + methodDescriptor.toString());
        ISpan iSpanStartTransaction = NBSAppAgent.startTransaction("grpc", "grpc request");
        this.f111005b = iSpanStartTransaction;
        final ISpan iSpanStartChild = iSpanStartTransaction.startChild("grpc request begin", "grpc request begin");
        iSpanStartChild.setTag("fullMethodName", methodDescriptor.getFullMethodName());
        iSpanStartChild.setTag("bareMethodName", methodDescriptor.getBareMethodName());
        iSpanStartChild.setTag("serviceName", methodDescriptor.getServiceName());
        return new ForwardingClientCall.SimpleForwardingClientCall<ReqT, RespT>(channel.newCall(methodDescriptor, callOptions)) { // from class: com.networkbench.agent.impl.grpc.NBSGRPCInterceptor.1
            public void start(ClientCall.Listener<RespT> listener, Metadata metadata) {
                ForwardingClientCallListener.SimpleForwardingClientCallListener<RespT> simpleForwardingClientCallListener = new ForwardingClientCallListener.SimpleForwardingClientCallListener<RespT>(listener) { // from class: com.networkbench.agent.impl.grpc.NBSGRPCInterceptor.1.1
                    public void onClose(Status status, Metadata metadata2) {
                        NBSGRPCInterceptor.f111004a.mo117454a("tracingResponseListener onClose status:" + status.toString() + ", trailers:" + metadata2.toString());
                        super.onClose(status, metadata2);
                        if (status.getCode() != Status.Code.OK) {
                            iSpanStartChild.setData("error", status.getCode());
                            iSpanStartChild.finish(SpanStatus.SPAN_STATUS_UNKNOWN);
                        } else {
                            iSpanStartChild.finish();
                        }
                        iSpanStartChild.getTransaction().finish();
                    }

                    public void onHeaders(Metadata metadata2) {
                        NBSGRPCInterceptor.f111004a.mo117454a("tracingResponseListener onHeaders:" + metadata2.toString());
                        super.onHeaders(metadata2);
                    }

                    public void onMessage(RespT respt) {
                        NBSGRPCInterceptor.f111004a.mo117454a("tracingResponseListener onMessage:" + respt.getClass().getName());
                        iSpanStartChild.setTag("onMessage", respt.getClass().getName());
                        super.onMessage(respt);
                    }

                    public void onReady() {
                        NBSGRPCInterceptor.f111004a.mo117454a("tracingResponseListener onReady");
                        super.onReady();
                    }
                };
                NBSGRPCInterceptor.f111004a.mo117454a("ClientCall start begin headres:" + metadata.toString());
                super.start(simpleForwardingClientCallListener, metadata);
                NBSGRPCInterceptor.f111004a.mo117454a("ClientCall start end");
            }

            public void cancel(String str, Throwable th2) {
                NBSGRPCInterceptor.f111004a.mo117454a("ClientCall cancel");
                super.cancel(str, th2);
            }

            public void halfClose() {
                NBSGRPCInterceptor.f111004a.mo117454a("ClientCall halfClose");
                super.halfClose();
            }

            public boolean isReady() {
                NBSGRPCInterceptor.f111004a.mo117454a("ClientCall isReady");
                return super.isReady();
            }

            public void request(int i11) {
                NBSGRPCInterceptor.f111004a.mo117454a("ClientCall request numMsg:" + i11);
                super.request(i11);
            }

            public void sendMessage(ReqT reqt) {
                NBSGRPCInterceptor.f111004a.mo117454a("ClientCall 2222");
                super.sendMessage(reqt);
            }
        };
    }
}
