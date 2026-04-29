package org.apache.commons.httpclient.params;

import java.util.HashMap;
import java.util.Map;
import org.apache.commons.httpclient.HostConfiguration;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpConnectionManagerParams extends HttpConnectionParams {
    public static final String MAX_HOST_CONNECTIONS = "http.connection-manager.max-per-host";
    public static final String MAX_TOTAL_CONNECTIONS = "http.connection-manager.max-total";

    public int getDefaultMaxConnectionsPerHost() {
        return getMaxConnectionsPerHost(HostConfiguration.ANY_HOST_CONFIGURATION);
    }

    public int getMaxConnectionsPerHost(HostConfiguration hostConfiguration) {
        HostConfiguration hostConfiguration2;
        Map map = (Map) getParameter(MAX_HOST_CONNECTIONS);
        if (map == null) {
            return 2;
        }
        Integer num = (Integer) map.get(hostConfiguration);
        if (num == null && hostConfiguration != (hostConfiguration2 = HostConfiguration.ANY_HOST_CONFIGURATION)) {
            return getMaxConnectionsPerHost(hostConfiguration2);
        }
        if (num == null) {
            return 2;
        }
        return num.intValue();
    }

    public int getMaxTotalConnections() {
        return getIntParameter(MAX_TOTAL_CONNECTIONS, 20);
    }

    public void setDefaultMaxConnectionsPerHost(int i11) {
        setMaxConnectionsPerHost(HostConfiguration.ANY_HOST_CONFIGURATION, i11);
    }

    public void setMaxConnectionsPerHost(HostConfiguration hostConfiguration, int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("maxHostConnections must be greater than 0");
        }
        Map map = (Map) getParameter(MAX_HOST_CONNECTIONS);
        HashMap map2 = map == null ? new HashMap() : new HashMap(map);
        map2.put(hostConfiguration, new Integer(i11));
        setParameter(MAX_HOST_CONNECTIONS, map2);
    }

    public void setMaxTotalConnections(int i11) {
        setIntParameter(MAX_TOTAL_CONNECTIONS, i11);
    }
}
