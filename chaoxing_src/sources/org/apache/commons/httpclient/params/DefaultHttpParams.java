package org.apache.commons.httpclient.params;

import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DefaultHttpParams implements HttpParams, Serializable, Cloneable {
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$params$DefaultHttpParams;
    private static HttpParamsFactory httpParamsFactory;
    private HttpParams defaults;
    private HashMap parameters;

    public DefaultHttpParams(HttpParams httpParams) {
        this.parameters = null;
        this.defaults = httpParams;
    }

    public void clear() {
        this.parameters = null;
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public synchronized HttpParams getDefaults() {
        return this.defaults;
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public synchronized Object getParameter(String str) {
        HashMap map = this.parameters;
        Object obj = map != null ? map.get(str) : null;
        if (obj != null) {
            return obj;
        }
        HttpParams httpParams = this.defaults;
        if (httpParams != null) {
            return httpParams.getParameter(str);
        }
        return null;
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public boolean isParameterFalse(String str) {
        return !getBooleanParameter(str, false);
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public boolean isParameterTrue(String str) {
        return getBooleanParameter(str, false);
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public synchronized void setDefaults(HttpParams httpParams) {
        this.defaults = httpParams;
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public synchronized void setParameter(String str, Object obj) {
        try {
            if (this.parameters == null) {
                this.parameters = new HashMap();
            }
            this.parameters.put(str, obj);
            Log log = LOG;
            if (log.isDebugEnabled()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Set parameter ");
                stringBuffer.append(str);
                stringBuffer.append(" = ");
                stringBuffer.append(obj);
                log.debug(stringBuffer.toString());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void setParameters(String[] strArr, Object obj) {
        for (String str : strArr) {
            setParameter(str, obj);
        }
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$params$DefaultHttpParams;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.params.DefaultHttpParams");
            class$org$apache$commons$httpclient$params$DefaultHttpParams = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
        httpParamsFactory = new DefaultHttpParamsFactory();
    }

    public static HttpParams getDefaultParams() {
        return httpParamsFactory.getDefaultParams();
    }

    public static void setHttpParamsFactory(HttpParamsFactory httpParamsFactory2) {
        if (httpParamsFactory2 == null) {
            throw new IllegalArgumentException("httpParamsFactory may not be null");
        }
        httpParamsFactory = httpParamsFactory2;
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public boolean isParameterSetLocally(String str) {
        HashMap map = this.parameters;
        return (map == null || map.get(str) == null) ? false : true;
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public void setBooleanParameter(String str, boolean z11) {
        setParameter(str, z11 ? Boolean.TRUE : Boolean.FALSE);
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public void setDoubleParameter(String str, double d11) {
        setParameter(str, new Double(d11));
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public void setIntParameter(String str, int i11) {
        setParameter(str, new Integer(i11));
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public void setLongParameter(String str, long j11) {
        setParameter(str, new Long(j11));
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public Object clone() throws CloneNotSupportedException {
        DefaultHttpParams defaultHttpParams = (DefaultHttpParams) super.clone();
        HashMap map = this.parameters;
        if (map != null) {
            defaultHttpParams.parameters = (HashMap) map.clone();
        }
        defaultHttpParams.setDefaults(this.defaults);
        return defaultHttpParams;
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public boolean getBooleanParameter(String str, boolean z11) {
        Object parameter = getParameter(str);
        if (parameter == null) {
            return z11;
        }
        return ((Boolean) parameter).booleanValue();
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public double getDoubleParameter(String str, double d11) {
        Object parameter = getParameter(str);
        if (parameter == null) {
            return d11;
        }
        return ((Double) parameter).doubleValue();
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public int getIntParameter(String str, int i11) {
        Object parameter = getParameter(str);
        if (parameter == null) {
            return i11;
        }
        return ((Integer) parameter).intValue();
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public long getLongParameter(String str, long j11) {
        Object parameter = getParameter(str);
        if (parameter == null) {
            return j11;
        }
        return ((Long) parameter).longValue();
    }

    @Override // org.apache.commons.httpclient.params.HttpParams
    public boolean isParameterSet(String str) {
        if (getParameter(str) != null) {
            return true;
        }
        return false;
    }

    public DefaultHttpParams() {
        this(getDefaultParams());
    }
}
