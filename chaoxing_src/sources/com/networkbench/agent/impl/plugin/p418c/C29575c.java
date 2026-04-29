package com.networkbench.agent.impl.plugin.p418c;

import com.networkbench.agent.impl.util.Logger;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29575c {

    /* renamed from: a */
    private static final String f111640a = "NBSAgent.LogTrackFileFilter";

    /* renamed from: b */
    private long f111641b;

    /* renamed from: c */
    private long f111642c;

    /* renamed from: d */
    private Map<String, Long> f111643d;

    /* renamed from: e */
    private String f111644e;

    /* renamed from: a */
    public String[] m118930a() {
        String[] strArr = new String[0];
        if (this.f111641b > this.f111642c) {
            Logger.error(f111640a, "start time is bigger than end time, skip");
            return strArr;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C37317b.f137893b);
            Date dateM118927a = m118927a(new Date(this.f111641b));
            Date dateM118927a2 = m118927a(new Date(this.f111642c));
            ArrayList arrayList = new ArrayList(10);
            Iterator<Map.Entry<String, Long>> it = this.f111643d.entrySet().iterator();
            while (it.hasNext()) {
                Date date = simpleDateFormat.parse(it.next().getKey());
                if (date.compareTo(dateM118927a) >= 0 && date.compareTo(dateM118927a2) <= 0) {
                    arrayList.add(simpleDateFormat.format(date));
                }
            }
            if (arrayList.size() == 0) {
                String str = simpleDateFormat.format(dateM118927a2);
                Logger.debug(f111640a, "not get start to end date file, add end day to arrays:" + str);
                arrayList.add(str);
                m118928a(this.f111644e + File.separator + dateM118927a2.getTime());
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Throwable th2) {
            Logger.error(f111640a, "getLogTrackDays error", th2);
            return strArr;
        }
    }

    public C29575c(long j11, long j12, Map<String, Long> map, String str) {
        this.f111641b = j11;
        this.f111642c = j12;
        this.f111643d = map;
        this.f111644e = str;
    }

    /* renamed from: a */
    private void m118928a(String str) throws IOException {
        Logger.debug(f111640a, "createFile in " + str);
        File file = new File(str);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    /* renamed from: a */
    private Date m118927a(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        m118929a(calendar);
        return calendar.getTime();
    }

    /* renamed from: a */
    private void m118929a(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }
}
