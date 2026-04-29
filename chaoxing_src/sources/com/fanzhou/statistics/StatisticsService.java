package com.fanzhou.statistics;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.fanzhou.statistics.dao.StatisticInfo;
import p587fw.C33169a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class StatisticsService extends Service {

    /* renamed from: b */
    public static final String f100064b = ".addStatistic";

    /* renamed from: a */
    public C33169a f100065a;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String str = getPackageName() + f100064b;
        if (intent != null && intent.getAction() != null && intent.getAction().equals(str)) {
            this.f100065a.m134767b(this, (StatisticInfo) intent.getParcelableExtra("StatisticInfo"));
        }
        return super.onStartCommand(intent, flags, startId);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f100065a = C33169a.m134766c(this);
    }
}
