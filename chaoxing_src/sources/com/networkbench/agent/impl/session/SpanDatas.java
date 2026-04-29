package com.networkbench.agent.impl.session;

import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SpanDatas implements SpanFormat {
    private static final String TAG = "NBSAgent.SpanDatas";
    List<Event> shoulEventList;
    List<Span> shouldSendSpan;
    private static List<Span> transactionSpanList = new CopyOnWriteArrayList();
    private static List<Event> eventList = new CopyOnWriteArrayList();

    public void addEvent(Event event) {
        if (event != null) {
            Logger.debug(TAG, "angry happened: add event to harvestData :" + event.toString());
            eventList.add(event);
            try {
                if (C29705p.m119822v().m119870aG()) {
                    NBSAppAgent.debugLog(event.asJsonObject().toString(), "TingyunSDK_event");
                }
            } catch (Throwable th2) {
                C29245h.m117490q("addEvent debuglog has error :" + th2.getMessage());
            }
        }
    }

    public void addTransactionSpan(Span span) {
        if (span != null) {
            Logger.debug(TAG, "add span to harvestData");
            transactionSpanList.add(span);
            try {
                if (C29705p.m119822v().m119870aG()) {
                    NBSAppAgent.debugLog(span.asJsonObject().toString(), "TingyunSDK_transaction");
                }
            } catch (Throwable th2) {
                C29245h.m117490q("addTransactionSpan debuglog has error :" + th2.getMessage());
            }
        }
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public boolean checkData() {
        return transactionSpanList.size() == 0 && eventList.size() == 0;
    }

    public List<Event> getEventList() {
        return eventList;
    }

    public List<Span> getTransactionSpanList() {
        return transactionSpanList;
    }

    public void removeData() {
        List<Span> list = this.shouldSendSpan;
        if (list != null) {
            transactionSpanList.removeAll(list);
        }
        List<Event> list2 = this.shoulEventList;
        if (list2 != null) {
            eventList.removeAll(list2);
        }
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public String formatInfo() {
        if (checkData()) {
            return "";
        }
        this.shouldSendSpan = new ArrayList(transactionSpanList);
        this.shoulEventList = new ArrayList(eventList);
        if (this.shouldSendSpan.size() <= 0 && this.shoulEventList.size() <= 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<Span> it = this.shouldSendSpan.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().formatInfo());
            sb2.append("\n");
        }
        Iterator<Event> it2 = this.shoulEventList.iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next().formatInfo());
            sb2.append("\n");
        }
        return sb2.toString();
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public void reset() {
        removeData();
    }
}
