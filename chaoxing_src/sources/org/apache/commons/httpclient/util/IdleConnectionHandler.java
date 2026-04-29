package org.apache.commons.httpclient.util;

import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.httpclient.HttpConnection;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class IdleConnectionHandler {
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$util$IdleConnectionHandler;
    private Map connectionToAdded = new HashMap();

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$util$IdleConnectionHandler;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.util.IdleConnectionHandler");
            class$org$apache$commons$httpclient$util$IdleConnectionHandler = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    public void add(HttpConnection httpConnection) {
        Long l11 = new Long(System.currentTimeMillis());
        Log log = LOG;
        if (log.isDebugEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Adding connection at: ");
            stringBuffer.append(l11);
            log.debug(stringBuffer.toString());
        }
        this.connectionToAdded.put(httpConnection, l11);
    }

    public void remove(HttpConnection httpConnection) {
        this.connectionToAdded.remove(httpConnection);
    }

    public void removeAll() {
        this.connectionToAdded.clear();
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public void closeIdleConnections(long j11) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis() - j11;
        Log log = LOG;
        if (log.isDebugEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Checking for connections, idleTimeout: ");
            stringBuffer.append(jCurrentTimeMillis);
            log.debug(stringBuffer.toString());
        }
        Iterator it = this.connectionToAdded.keySet().iterator();
        while (it.hasNext()) {
            HttpConnection httpConnection = (HttpConnection) it.next();
            Long l11 = (Long) this.connectionToAdded.get(httpConnection);
            if (l11.longValue() <= jCurrentTimeMillis) {
                Log log2 = LOG;
                if (log2.isDebugEnabled()) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("Closing connection, connection time: ");
                    stringBuffer2.append(l11);
                    log2.debug(stringBuffer2.toString());
                }
                it.remove();
                httpConnection.close();
            }
        }
    }
}
