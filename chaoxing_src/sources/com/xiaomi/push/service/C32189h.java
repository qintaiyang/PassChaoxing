package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.AbstractC32018fo;
import com.xiaomi.push.C31994er;
import com.xiaomi.push.C32016fm;
import com.xiaomi.push.C32017fn;
import com.xiaomi.push.C32020fq;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.service.C32159am;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32189h {

    /* renamed from: a */
    private C32208u f124131a = new C32208u();

    @SuppressLint({"WrongConstant"})
    /* renamed from: a */
    public void m130990a(Context context) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.push.service_started");
            if (C32097j.m130570c()) {
                intent.addFlags(16777216);
            }
            AbstractC31818b.m128227a("[Bcst] send ***.push.service_started broadcast to inform push service has started.");
            intent.setPackage("com.android.mms");
            context.sendBroadcast(intent);
        }
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: a */
    public void m130993a(Context context, C32159am.b bVar, boolean z11, int i11, String str) {
        if ("5".equalsIgnoreCase(bVar.f123986g)) {
            this.f124131a.m131149a(context, bVar, z11, i11, str);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_opened");
        intent.setPackage(bVar.f123976a);
        intent.putExtra("ext_succeeded", z11);
        if (!z11) {
            intent.putExtra("ext_reason", i11);
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ext_reason_msg", str);
        }
        intent.putExtra("ext_chid", bVar.f123986g);
        intent.putExtra(AbstractC32160an.f124040s, bVar.f123980b);
        intent.putExtra(AbstractC32160an.f124013J, bVar.f123988i);
        AbstractC31818b.m128227a(String.format("[Bcst] notify channel open result. %s,%s,%b,%d", bVar.f123986g, bVar.f123976a, Boolean.valueOf(z11), Integer.valueOf(i11)));
        m130987a(context, intent, bVar);
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: a */
    public void m130991a(Context context, C32159am.b bVar, int i11) {
        if ("5".equalsIgnoreCase(bVar.f123986g)) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_closed");
        intent.setPackage(bVar.f123976a);
        intent.putExtra(AbstractC32160an.f124043v, bVar.f123986g);
        intent.putExtra("ext_reason", i11);
        intent.putExtra(AbstractC32160an.f124040s, bVar.f123980b);
        intent.putExtra(AbstractC32160an.f124013J, bVar.f123988i);
        if (bVar.f123970a != null && "9".equals(bVar.f123986g)) {
            try {
                bVar.f123970a.send(Message.obtain(null, 17, intent));
                return;
            } catch (RemoteException unused) {
                bVar.f123970a = null;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("peer may died: ");
                String str = bVar.f123980b;
                sb2.append(str.substring(str.lastIndexOf(64)));
                AbstractC31818b.m128227a(sb2.toString());
                return;
            }
        }
        AbstractC31818b.m128227a(String.format("[Bcst] notify channel closed. %s,%s,%d", bVar.f123986g, bVar.f123976a, Integer.valueOf(i11)));
        m130987a(context, intent, bVar);
    }

    /* renamed from: a */
    public void m130995a(XMPushService xMPushService, String str, AbstractC32018fo abstractC32018fo) {
        String str2;
        C32159am.b bVarM130989a = m130989a(abstractC32018fo);
        if (bVarM130989a == null) {
            AbstractC31818b.m128241d("error while notify channel closed! channel " + str + " not registered");
            return;
        }
        if ("5".equalsIgnoreCase(str)) {
            this.f124131a.m131151a(xMPushService, abstractC32018fo, bVarM130989a);
            return;
        }
        String str3 = bVarM130989a.f123976a;
        if (abstractC32018fo instanceof C32017fn) {
            str2 = "com.xiaomi.push.new_msg";
        } else if (abstractC32018fo instanceof C32016fm) {
            str2 = "com.xiaomi.push.new_iq";
        } else if (abstractC32018fo instanceof C32020fq) {
            str2 = "com.xiaomi.push.new_pres";
        } else {
            AbstractC31818b.m128241d("unknown packet type, drop it");
            return;
        }
        Intent intent = new Intent();
        intent.setAction(str2);
        intent.setPackage(str3);
        intent.putExtra("ext_chid", str);
        intent.putExtra("ext_packet", abstractC32018fo.mo129708a());
        intent.putExtra(AbstractC32160an.f124013J, bVarM130989a.f123988i);
        intent.putExtra(AbstractC32160an.f124005B, bVarM130989a.f123987h);
        AbstractC31818b.m128227a(String.format("[Bcst] notify packet arrival. %s,%s,%s", bVarM130989a.f123986g, bVarM130989a.f123976a, abstractC32018fo.m129745j()));
        if ("3".equalsIgnoreCase(str)) {
            intent.putExtra(AbstractC32160an.f124044w, abstractC32018fo.f122772a);
            intent.putExtra(AbstractC32160an.f124045x, System.currentTimeMillis());
        }
        m130987a(xMPushService, intent, bVarM130989a);
    }

    /* renamed from: a */
    public void m130994a(XMPushService xMPushService, String str, C31994er c31994er) throws RemoteException {
        C32159am.b bVarM130988a = m130988a(c31994er);
        if (bVarM130988a == null) {
            AbstractC31818b.m128241d("error while notify channel closed! channel " + str + " not registered");
            return;
        }
        if ("5".equalsIgnoreCase(str)) {
            this.f124131a.m131150a(xMPushService, c31994er, bVarM130988a);
            return;
        }
        String str2 = bVarM130988a.f123976a;
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.new_msg");
        intent.setPackage(str2);
        intent.putExtra("ext_rcv_timestamp", SystemClock.elapsedRealtime());
        intent.putExtra("ext_chid", str);
        intent.putExtra("ext_raw_packet", c31994er.m129578a(bVarM130988a.f123987h));
        intent.putExtra(AbstractC32160an.f124013J, bVarM130988a.f123988i);
        intent.putExtra(AbstractC32160an.f124005B, bVarM130988a.f123987h);
        if (AbstractC32183e.m130962a(c31994er)) {
            intent.putExtra("ext_downward_pkt_id", c31994er.m129590e());
        }
        if (bVarM130988a.f123970a != null) {
            try {
                bVarM130988a.f123970a.send(Message.obtain(null, 17, intent));
                AbstractC31818b.m128227a("message was sent by messenger for chid=" + str);
                return;
            } catch (RemoteException unused) {
                bVarM130988a.f123970a = null;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("peer may died: ");
                String str3 = bVarM130988a.f123980b;
                sb2.append(str3.substring(str3.lastIndexOf(64)));
                AbstractC31818b.m128227a(sb2.toString());
            }
        }
        if ("com.xiaomi.xmsf".equals(str2)) {
            return;
        }
        AbstractC31818b.m128227a(String.format("[Bcst] notify packet(blob) arrival. %s,%s,%s", bVarM130988a.f123986g, bVarM130988a.f123976a, c31994er.m129590e()));
        if (AbstractC32183e.m130962a(c31994er)) {
            C32166at.m130884a().m130887a(c31994er.m129590e(), SystemClock.elapsedRealtime());
        }
        m130987a(xMPushService, intent, bVarM130988a);
    }

    /* renamed from: a */
    public C32159am.b m130989a(AbstractC32018fo abstractC32018fo) {
        Collection<C32159am.b> collectionM130838a = C32159am.m130833a().m130838a(abstractC32018fo.m129746k());
        if (collectionM130838a.isEmpty()) {
            return null;
        }
        Iterator<C32159am.b> it = collectionM130838a.iterator();
        if (collectionM130838a.size() == 1) {
            return it.next();
        }
        String strM129750m = abstractC32018fo.m129750m();
        String strM129748l = abstractC32018fo.m129748l();
        while (it.hasNext()) {
            C32159am.b next = it.next();
            if (TextUtils.equals(strM129750m, next.f123980b) || TextUtils.equals(strM129748l, next.f123980b)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: a */
    public C32159am.b m130988a(C31994er c31994er) {
        Collection<C32159am.b> collectionM130838a = C32159am.m130833a().m130838a(Integer.toString(c31994er.m129564a()));
        if (collectionM130838a.isEmpty()) {
            return null;
        }
        Iterator<C32159am.b> it = collectionM130838a.iterator();
        if (collectionM130838a.size() == 1) {
            return it.next();
        }
        String strM129592g = c31994er.m129592g();
        while (it.hasNext()) {
            C32159am.b next = it.next();
            if (TextUtils.equals(strM129592g, next.f123980b)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m130992a(Context context, C32159am.b bVar, String str, String str2) {
        if (bVar == null) {
            AbstractC31818b.m128241d("error while notify kick by server!");
            return;
        }
        if ("5".equalsIgnoreCase(bVar.f123986g)) {
            AbstractC31818b.m128241d("mipush kicked by server");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.kicked");
        intent.setPackage(bVar.f123976a);
        intent.putExtra("ext_kick_type", str);
        intent.putExtra("ext_kick_reason", str2);
        intent.putExtra("ext_chid", bVar.f123986g);
        intent.putExtra(AbstractC32160an.f124040s, bVar.f123980b);
        intent.putExtra(AbstractC32160an.f124013J, bVar.f123988i);
        AbstractC31818b.m128227a(String.format("[Bcst] notify packet(blob) arrival. %s,%s,%s", bVar.f123986g, bVar.f123976a, str2));
        m130987a(context, intent, bVar);
    }

    /* renamed from: a */
    private static void m130987a(Context context, Intent intent, C32159am.b bVar) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, m130986a(bVar));
        }
    }

    /* renamed from: a */
    public static String m130986a(C32159am.b bVar) {
        if (!"9".equals(bVar.f123986g)) {
            return bVar.f123976a + ".permission.MIPUSH_RECEIVE";
        }
        return bVar.f123976a + ".permission.MIMC_RECEIVE";
    }
}
