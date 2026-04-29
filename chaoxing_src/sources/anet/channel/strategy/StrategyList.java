package anet.channel.strategy;

import anet.channel.strategy.C2701l;
import anet.channel.strategy.utils.C2708d;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class StrategyList implements Serializable {

    /* renamed from: a */
    private List<IPConnStrategy> f2326a;

    /* renamed from: b */
    private Map<Integer, ConnHistoryItem> f2327b;

    /* renamed from: c */
    private boolean f2328c;

    /* renamed from: d */
    private transient Comparator<IPConnStrategy> f2329d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Predicate<T> {
        boolean apply(T t11);
    }

    public StrategyList() {
        this.f2326a = new ArrayList();
        this.f2327b = new SerialLruCache(40);
        this.f2328c = false;
        this.f2329d = null;
    }

    /* renamed from: a */
    private void m2589a(String str, int i11, C2701l.a aVar) {
        int iM2586a = m2586a(this.f2326a, new C2699j(this, aVar, str, ConnProtocol.valueOf(aVar)));
        if (iM2586a != -1) {
            IPConnStrategy iPConnStrategy = this.f2326a.get(iM2586a);
            iPConnStrategy.cto = aVar.f2378c;
            iPConnStrategy.rto = aVar.f2379d;
            iPConnStrategy.heartbeat = aVar.f2381f;
            iPConnStrategy.f2305a = i11;
            iPConnStrategy.f2306b = 0;
            iPConnStrategy.f2307c = false;
            return;
        }
        IPConnStrategy iPConnStrategyM2569a = IPConnStrategy.m2569a(str, aVar);
        if (iPConnStrategyM2569a != null) {
            iPConnStrategyM2569a.f2305a = i11;
            iPConnStrategyM2569a.f2306b = 0;
            if (!this.f2327b.containsKey(Integer.valueOf(iPConnStrategyM2569a.getUniqueId()))) {
                this.f2327b.put(Integer.valueOf(iPConnStrategyM2569a.getUniqueId()), new ConnHistoryItem());
            }
            this.f2326a.add(iPConnStrategyM2569a);
        }
    }

    public void checkInit() {
        if (this.f2326a == null) {
            this.f2326a = new ArrayList();
        }
        if (this.f2327b == null) {
            this.f2327b = new SerialLruCache(40);
        }
        Iterator<Map.Entry<Integer, ConnHistoryItem>> it = this.f2327b.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().m2567d()) {
                it.remove();
            }
        }
        for (IPConnStrategy iPConnStrategy : this.f2326a) {
            if (!this.f2327b.containsKey(Integer.valueOf(iPConnStrategy.getUniqueId()))) {
                this.f2327b.put(Integer.valueOf(iPConnStrategy.getUniqueId()), new ConnHistoryItem());
            }
        }
        Collections.sort(this.f2326a, m2587a());
    }

    public List<IConnStrategy> getStrategyList() {
        if (this.f2326a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        LinkedList linkedList = null;
        for (IPConnStrategy iPConnStrategy : this.f2326a) {
            ConnHistoryItem connHistoryItem = this.f2327b.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
            if (connHistoryItem == null || !connHistoryItem.m2566c()) {
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                linkedList.add(iPConnStrategy);
            } else {
                ALog.m2655i("awcn.StrategyList", "strategy ban!", null, Constants.KEY_STRATEGY, iPConnStrategy);
            }
        }
        return linkedList == null ? Collections.EMPTY_LIST : linkedList;
    }

    public void notifyConnEvent(IConnStrategy iConnStrategy, ConnEvent connEvent) {
        if (!(iConnStrategy instanceof IPConnStrategy) || this.f2326a.indexOf(iConnStrategy) == -1) {
            return;
        }
        this.f2327b.get(Integer.valueOf(((IPConnStrategy) iConnStrategy).getUniqueId())).m2564a(connEvent.isSuccess);
        Collections.sort(this.f2326a, this.f2329d);
    }

    public boolean shouldRefresh() {
        boolean z11 = true;
        boolean z12 = true;
        for (IPConnStrategy iPConnStrategy : this.f2326a) {
            if (!this.f2327b.get(Integer.valueOf(iPConnStrategy.getUniqueId())).m2565b()) {
                if (iPConnStrategy.f2305a == 0) {
                    z11 = false;
                }
                z12 = false;
            }
        }
        return (this.f2328c && z11) || z12;
    }

    public String toString() {
        return new ArrayList(this.f2326a).toString();
    }

    public void update(C2701l.b bVar) {
        Iterator<IPConnStrategy> it = this.f2326a.iterator();
        while (it.hasNext()) {
            it.next().f2307c = true;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < bVar.f2391h.length; i12++) {
            int i13 = 0;
            while (true) {
                String[] strArr = bVar.f2389f;
                if (i13 >= strArr.length) {
                    break;
                }
                m2589a(strArr[i13], 1, bVar.f2391h[i12]);
                i13++;
            }
            if (bVar.f2390g != null) {
                this.f2328c = true;
                int i14 = 0;
                while (true) {
                    String[] strArr2 = bVar.f2390g;
                    if (i14 < strArr2.length) {
                        m2589a(strArr2[i14], 0, bVar.f2391h[i12]);
                        i14++;
                    }
                }
            } else {
                this.f2328c = false;
            }
        }
        if (bVar.f2392i != null) {
            while (true) {
                C2701l.e[] eVarArr = bVar.f2392i;
                if (i11 >= eVarArr.length) {
                    break;
                }
                C2701l.e eVar = eVarArr[i11];
                String str = eVar.f2406a;
                m2589a(str, C2708d.m2648c(str) ? -1 : 1, eVar.f2407b);
                i11++;
            }
        }
        ListIterator<IPConnStrategy> listIterator = this.f2326a.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().f2307c) {
                listIterator.remove();
            }
        }
        Collections.sort(this.f2326a, m2587a());
    }

    public StrategyList(List<IPConnStrategy> list) {
        this.f2326a = new ArrayList();
        this.f2327b = new SerialLruCache(40);
        this.f2328c = false;
        this.f2329d = null;
        this.f2326a = list;
    }

    /* renamed from: a */
    private Comparator m2587a() {
        if (this.f2329d == null) {
            this.f2329d = new C2700k(this);
        }
        return this.f2329d;
    }

    /* renamed from: a */
    private static <T> int m2586a(Collection<T> collection, Predicate<T> predicate) {
        if (collection == null) {
            return -1;
        }
        Iterator<T> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext() && !predicate.apply(it.next())) {
            i11++;
        }
        if (i11 == collection.size()) {
            return -1;
        }
        return i11;
    }
}
