package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.strategy.utils.C2513d;
import anet.channel.util.ALog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p180d2.C5694c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2489a {

    /* renamed from: a */
    final ConcurrentHashMap<String, List<IPConnStrategy>> f1608a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public List m1664a(String str) {
        if (TextUtils.isEmpty(str) || !C2513d.m1712c(str) || DispatchConstants.getAmdcServerDomain().equalsIgnoreCase(str)) {
            return Collections.EMPTY_LIST;
        }
        if (ALog.isPrintLog(1)) {
            ALog.m1716d("awcn.LocalDnsStrategy", "try resolve ip with local dns", null, C5694c.f17705f, str);
        }
        List<IPConnStrategy> arrayList = Collections.EMPTY_LIST;
        List<IPConnStrategy> list = this.f1608a.get(str);
        if (list == null || list.isEmpty()) {
            m1663b(str);
        }
        List<IPConnStrategy> list2 = this.f1608a.get(str);
        if (list2 != null && list2 != arrayList) {
            arrayList = new ArrayList<>(list2);
        }
        ALog.m1719i("awcn.LocalDnsStrategy", "get local strategy", null, "strategyList", list2);
        return arrayList;
    }

    /* renamed from: b */
    private void m1663b(String str) {
        new RunnableC2490b(this, str).run();
    }

    /* renamed from: a */
    public void m1667a(String str, ConnProtocol connProtocol) {
        List<IPConnStrategy> list = this.f1608a.get(str);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<IPConnStrategy> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getProtocol().equals(connProtocol)) {
                return;
            }
        }
        list.add(IPConnStrategy.m1632a(list.get(0).getIp(), !m1668a(connProtocol) ? 80 : 443, connProtocol, 0, 0, 1, 45000));
        ALog.m1719i("awcn.LocalDnsStrategy", "setProtocolForHost", null, "strategyList", list);
    }

    /* renamed from: a */
    public void m1665a() {
        this.f1608a.clear();
    }

    /* renamed from: a */
    public void m1666a(String str, ConnEvent connEvent) {
        if (connEvent.isSuccess || TextUtils.isEmpty(str) || connEvent.isAccs) {
            return;
        }
        this.f1608a.remove(str);
    }

    /* renamed from: a */
    public boolean m1668a(ConnProtocol connProtocol) {
        return connProtocol.protocol.equalsIgnoreCase("https") || connProtocol.protocol.equalsIgnoreCase(ConnType.H2S) || !TextUtils.isEmpty(connProtocol.publicKey);
    }
}
