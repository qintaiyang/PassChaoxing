package com.chaoxing.mobile.office.utils;

import android.content.Context;
import com.chaoxing.mobile.office.bean.PunchParams;
import com.chaoxing.mobile.office.bean.PunchRecord;
import com.chaoxing.mobile.office.bean.WiFiBean;
import com.chaoxing.study.account.AccountManager;
import java.net.SocketException;
import java.security.NoSuchAlgorithmException;
import p584ft.C33154n;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20110l1 {
    /* renamed from: a */
    public static PunchRecord m79364a(PunchParams punchParams, Context context) throws NoSuchAlgorithmException {
        String strM79231d;
        String strM79239l;
        String strM79246s;
        String strM79245r;
        PunchRecord punchRecord = new PunchRecord();
        if (punchParams.getPunchRecord() != null) {
            punchRecord = C20104j1.m79338c(punchRecord, punchParams.getPunchRecord());
        }
        if (punchParams.getPoiInfo() == null) {
            strM79231d = C20077a2.m79231d(punchParams.getBdLocation());
            strM79239l = C20077a2.m79238k(punchParams.getBdLocation());
        } else {
            strM79231d = punchParams.getPoiInfo().address + punchParams.getPoiInfo().name;
            strM79239l = C20077a2.m79239l(punchParams.getPoiInfo());
        }
        if (punchParams.isWiFiPunch()) {
            strM79246s = C20077a2.m79246s(C20077a2.m79244q(context.getApplicationContext()));
            strM79245r = C20077a2.m79245r(C20077a2.m79244q(context.getApplicationContext()));
        } else {
            strM79246s = "";
            strM79245r = strM79246s;
        }
        String[] strArrM79233f = C20077a2.m79233f();
        long jM79498o = C20143w1.m79498o();
        String strM79499p = C20143w1.m79499p(jM79498o);
        StringBuilder sb2 = new StringBuilder();
        punchRecord.setObjectId(punchParams.getObjectId());
        punchRecord.setRemark(punchParams.getRemark());
        sb2.append("[address=");
        sb2.append(strM79231d);
        sb2.append("]");
        sb2.append("[automatic=0]");
        sb2.append("[code=");
        sb2.append(punchParams.isAbnormalPunch() ? -1 : 0);
        sb2.append("]");
        sb2.append("[datetime=");
        sb2.append(strM79499p);
        sb2.append("]");
        sb2.append("[deptId=");
        sb2.append(C39002a2.m159036a());
        sb2.append("]");
        sb2.append("[device=");
        sb2.append(strArrM79233f[1] + "(" + strArrM79233f[2] + ")");
        sb2.append("]");
        sb2.append("[duty=");
        sb2.append(punchRecord.getId() != 0 ? punchRecord.getDuty() : punchParams.getDuty());
        sb2.append("]");
        sb2.append(punchRecord.getId() != 0 ? "[id=" : "");
        sb2.append(punchRecord.getId() != 0 ? Integer.valueOf(punchRecord.getId()) : "");
        sb2.append(punchRecord.getId() != 0 ? "]" : "");
        sb2.append("[lngLat=");
        sb2.append(strM79239l);
        sb2.append("]");
        sb2.append("[msign=");
        sb2.append(strArrM79233f[0]);
        sb2.append("]");
        sb2.append("[objectId=");
        sb2.append(punchRecord.getObjectId());
        sb2.append("]");
        sb2.append("[remark=");
        sb2.append(punchRecord.getRemark());
        sb2.append("]");
        sb2.append("[seq=");
        sb2.append(punchRecord.getSeq());
        sb2.append("]");
        sb2.append("[sign=officeApp]");
        sb2.append("[uid=");
        sb2.append(AccountManager.m97946E().m97969F().getPuid());
        sb2.append("]");
        sb2.append("[wifiMac=");
        sb2.append(strM79245r);
        sb2.append("]");
        sb2.append("[wifiName=");
        sb2.append(strM79246s);
        sb2.append("]");
        sb2.append(C20077a2.m79228a());
        String strM134641f = C33154n.m134641f(sb2.toString());
        punchRecord.setWifiName(strM79246s);
        punchRecord.setWifiMac(strM79245r);
        punchRecord.setDuty(punchRecord.getId() != 0 ? punchRecord.getDuty() : punchParams.getDuty());
        punchRecord.setClockinAddress(strM79231d);
        punchRecord.setClockinLngLat(strM79239l);
        punchRecord.setInserttime(jM79498o);
        punchRecord.setCode(punchParams.isAbnormalPunch() ? -1 : 0);
        punchRecord.setSeq(punchRecord.getSeq());
        punchRecord.setUpdatetime(jM79498o);
        punchRecord.setDeptId(String.valueOf(C39002a2.m159036a()));
        punchRecord.setUid(AccountManager.m97946E().m97969F().getPuid());
        punchRecord.setClockinDate(jM79498o);
        punchRecord.setDatetime(strM79499p);
        punchRecord.setAutomatic(0);
        punchRecord.setEnc(strM134641f);
        punchRecord.setDevice(strArrM79233f[1] + "(" + strArrM79233f[2] + ")");
        punchRecord.setMsign(strArrM79233f[0]);
        return punchRecord;
    }

    /* renamed from: b */
    public static PunchRecord m79365b(PunchParams punchParams, Context context) throws SocketException, NoSuchAlgorithmException {
        int seq;
        int duty;
        String strM79231d;
        String strM79239l;
        String strM79245r;
        String strM79246s;
        PunchRecord punchRecord = new PunchRecord();
        if (punchParams.getPunchRecord() == null || punchParams.getPunchRecord().getClockinDate() == 0) {
            seq = punchParams.getSeq();
            duty = punchParams.getDuty();
        } else {
            punchRecord = C20104j1.m79338c(punchRecord, punchParams.getPunchRecord());
            duty = punchRecord.getDuty();
            seq = punchRecord.getSeq() == 0 ? punchParams.getSeq() : punchRecord.getSeq();
        }
        if (punchParams.getPoiInfo() == null) {
            strM79231d = C20077a2.m79231d(punchParams.getBdLocation());
            strM79239l = C20077a2.m79238k(punchParams.getBdLocation());
        } else {
            strM79231d = punchParams.getPoiInfo().address + punchParams.getPoiInfo().name;
            strM79239l = C20077a2.m79239l(punchParams.getPoiInfo());
        }
        if (punchParams.isWiFiPunch()) {
            WiFiBean wiFiBeanM79244q = C20077a2.m79244q(context.getApplicationContext());
            strM79246s = C20077a2.m79246s(wiFiBeanM79244q);
            strM79245r = C20077a2.m79245r(wiFiBeanM79244q);
        } else {
            strM79245r = "";
            strM79246s = strM79245r;
        }
        String[] strArrM79233f = C20077a2.m79233f();
        long jM79498o = C20143w1.m79498o();
        String strM79499p = C20143w1.m79499p(jM79498o);
        StringBuilder sb2 = new StringBuilder();
        if (punchParams.isAbnormalPunch()) {
            punchRecord.setRemark(punchParams.getRemark());
            punchRecord.setObjectId(punchParams.getObjectId());
        } else {
            punchRecord.setRemark("");
            punchRecord.setObjectId("");
        }
        sb2.append("[address=");
        sb2.append(strM79231d);
        sb2.append("]");
        sb2.append("[automatic=0]");
        sb2.append("[code=");
        sb2.append(punchParams.isShowIcon() ? -1 : 0);
        sb2.append("]");
        sb2.append("[datetime=");
        sb2.append(strM79499p);
        sb2.append("]");
        sb2.append("[deptId=");
        sb2.append(C39002a2.m159036a());
        sb2.append("]");
        sb2.append("[device=");
        sb2.append(strArrM79233f[1] + "(" + strArrM79233f[2] + ")");
        sb2.append("]");
        sb2.append("[duty=");
        sb2.append(duty);
        sb2.append("]");
        sb2.append(punchRecord.getId() != 0 ? "[id=" : "");
        sb2.append(punchRecord.getId() != 0 ? Integer.valueOf(punchRecord.getId()) : "");
        sb2.append(punchRecord.getId() != 0 ? "]" : "");
        sb2.append("[lngLat=");
        sb2.append(strM79239l);
        sb2.append("]");
        sb2.append("[msign=");
        sb2.append(strArrM79233f[0]);
        sb2.append("]");
        sb2.append("[objectId=");
        sb2.append(punchRecord.getObjectId());
        sb2.append("]");
        sb2.append("[remark=");
        sb2.append(punchRecord.getRemark());
        sb2.append("]");
        sb2.append("[seq=");
        sb2.append(seq);
        sb2.append("]");
        sb2.append("[sign=officeApp]");
        sb2.append("[uid=");
        sb2.append(AccountManager.m97946E().m97969F().getPuid());
        sb2.append("]");
        sb2.append("[wifiMac=");
        sb2.append(strM79245r);
        sb2.append("]");
        sb2.append("[wifiName=");
        sb2.append(strM79246s);
        sb2.append("]");
        sb2.append(C20077a2.m79228a());
        String strM134641f = C33154n.m134641f(sb2.toString());
        punchRecord.setWifiName(strM79246s);
        punchRecord.setWifiMac(strM79245r);
        punchRecord.setDuty(duty);
        punchRecord.setClockinAddress(strM79231d);
        punchRecord.setClockinLngLat(strM79239l);
        punchRecord.setInserttime(jM79498o);
        punchRecord.setSeq(seq);
        punchRecord.setCode(punchParams.isShowIcon() ? -1 : 0);
        punchRecord.setUpdatetime(jM79498o);
        punchRecord.setDeptId(String.valueOf(C39002a2.m159036a()));
        punchRecord.setUid(AccountManager.m97946E().m97969F().getPuid());
        punchRecord.setClockinDate(jM79498o);
        punchRecord.setDatetime(strM79499p);
        punchRecord.setAutomatic(0);
        punchRecord.setEnc(strM134641f);
        punchRecord.setDevice(strArrM79233f[1] + "(" + strArrM79233f[2] + ")");
        punchRecord.setMsign(strArrM79233f[0]);
        return punchRecord;
    }
}
