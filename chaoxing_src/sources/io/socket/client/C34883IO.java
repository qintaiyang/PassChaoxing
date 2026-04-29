package io.socket.client;

import io.socket.client.Manager;
import io.socket.parser.Parser;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.socket.client.IO */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C34883IO {
    private static final Logger logger = Logger.getLogger(C34883IO.class.getName());
    private static final ConcurrentHashMap<String, Manager> managers = new ConcurrentHashMap<>();
    public static int protocol = Parser.protocol;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.socket.client.IO$Options */
    public static class Options extends Manager.Options {
        public boolean forceNew;
        public boolean multiplex = true;
    }

    public static Socket socket(String str) throws URISyntaxException {
        return socket(str, (Options) null);
    }

    public static void setDefaultHostnameVerifier(HostnameVerifier hostnameVerifier) {
        Manager.defaultHostnameVerifier = hostnameVerifier;
    }

    public static void setDefaultSSLContext(SSLContext sSLContext) {
        Manager.defaultSSLContext = sSLContext;
    }

    public static Socket socket(String str, Options options) throws URISyntaxException {
        return socket(new URI(str), options);
    }

    private C34883IO() {
    }

    public static Socket socket(URI uri) {
        return socket(uri, (Options) null);
    }

    public static Socket socket(URI uri, Options options) throws URISyntaxException {
        Manager manager;
        if (options == null) {
            options = new Options();
        }
        URL url = Url.parse(uri);
        try {
            URI uri2 = url.toURI();
            String strExtractId = Url.extractId(url);
            String path = url.getPath();
            ConcurrentHashMap<String, Manager> concurrentHashMap = managers;
            boolean z11 = concurrentHashMap.containsKey(strExtractId) && concurrentHashMap.get(strExtractId).nsps.containsKey(path);
            if (!options.forceNew && options.multiplex && !z11) {
                if (!concurrentHashMap.containsKey(strExtractId)) {
                    logger.fine(String.format("new io instance for %s", uri2));
                    concurrentHashMap.putIfAbsent(strExtractId, new Manager(uri2, options));
                }
                manager = concurrentHashMap.get(strExtractId);
            } else {
                logger.fine(String.format("ignoring socket cache for %s", uri2));
                manager = new Manager(uri2, options);
            }
            return manager.socket(url.getPath());
        } catch (URISyntaxException e11) {
            throw new RuntimeException(e11);
        }
    }
}
