package anet.channel.statist;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Monitor(module = "networkPrefer", monitorPoint = "cookieMonitor")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class CookieMonitorStat extends StatObject {

    @Dimension
    public String cookieName;

    @Dimension
    public String cookieText;

    @Dimension
    public int missType;

    @Dimension
    public String setCookie;

    @Dimension
    public String url;

    public CookieMonitorStat(String str) {
        this.url = str;
    }
}
