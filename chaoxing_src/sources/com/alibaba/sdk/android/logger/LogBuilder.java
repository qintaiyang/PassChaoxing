package com.alibaba.sdk.android.logger;

import com.alibaba.sdk.android.logger.interceptor.ILogInterceptor;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;
import com.alibaba.sdk.android.logger.interceptor.InterfaceC4415c;
import com.alibaba.sdk.android.logger.p109b.C4410f;
import com.alibaba.sdk.android.logger.p109b.C4411g;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LogBuilder {
    private Object instanceObject;
    private ArrayList<ILogInterceptor> logInterceptors = new ArrayList<>();
    private ArrayList<InterfaceC4415c> loggerInterceptors = new ArrayList<>();
    private InterceptorManager originInterceptorManager;
    private C4411g tagGenerator;

    public LogBuilder addLogInterceptor(ILogInterceptor iLogInterceptor) {
        this.logInterceptors.add(iLogInterceptor);
        return this;
    }

    public LogBuilder addLoggerInterceptor(InterfaceC4415c interfaceC4415c) {
        this.loggerInterceptors.add(interfaceC4415c);
        return this;
    }

    public ILog build() {
        InterceptorManager interceptorManagerM11757a = this.originInterceptorManager.m11757a();
        Iterator<ILogInterceptor> it = this.logInterceptors.iterator();
        while (it.hasNext()) {
            interceptorManagerM11757a.m11759a(it.next());
        }
        Iterator<InterfaceC4415c> it2 = this.loggerInterceptors.iterator();
        while (it2.hasNext()) {
            interceptorManagerM11757a.m11760a(it2.next());
        }
        return new C4410f(this.tagGenerator.m11753a(this.instanceObject), interceptorManagerM11757a);
    }

    public LogBuilder(InterceptorManager interceptorManager, Object obj, C4411g c4411g) {
        this.originInterceptorManager = interceptorManager;
        this.instanceObject = obj;
        this.tagGenerator = c4411g;
    }
}
