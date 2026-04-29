package com.chaoxing.mobile.office.utils;

import ae.C0133a;
import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import com.chaoxing.mobile.office.bean.FlexiblePunchSetBean;
import com.chaoxing.mobile.office.bean.FlexiblePunchSetEntity;
import com.chaoxing.mobile.office.bean.PunchLimitTimeBean;
import com.chaoxing.mobile.office.bean.PunchNameBean;
import com.chaoxing.mobile.office.bean.PunchOnOffBean;
import com.chaoxing.mobile.office.bean.PunchRecord;
import com.chaoxing.mobile.util.C22766f;
import com.fanzhou.util.C26115u;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20104j1 {

    /* renamed from: a */
    public static final String f73823a = "j1";

    /* renamed from: f */
    public static int m79341f(List<PunchRecord> list) {
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (list.get(i12).getClockinDate() != 0) {
                i11 = i12 + 1;
            }
        }
        return i11 > list.size() + (-1) ? list.size() - 1 : i11;
    }

    /* renamed from: g */
    public static long[] m79342g(long[] timeInterval) {
        int length = timeInterval.length - 1;
        long[] jArr = new long[length];
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            long j11 = timeInterval[i12];
            long j12 = timeInterval[i11];
            jArr[i11] = ((j11 - j12) / 2) + j12;
            i11 = i12;
        }
        return jArr;
    }

    /* renamed from: h */
    public static int m79343h(long[] midTime) {
        int i11 = 0;
        for (int i12 = 0; i12 < midTime.length; i12++) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis > midTime[i12]) {
                i11 = i12 + 1;
                C6335d.m22919d().m23008u().mo22905d("PunchGroupDelegate getPositionByTime", "position=" + i11 + "currentTimeMillis=" + jCurrentTimeMillis + "midTimeMillis=" + midTime[i12]);
            }
        }
        return i11;
    }

    /* renamed from: k */
    public static long[] m79346k(String[] timeArray) {
        long[] jArr = new long[timeArray.length];
        for (int i11 = 0; i11 < timeArray.length; i11++) {
            jArr[i11] = C20143w1.m79485b(timeArray[i11]);
        }
        return jArr;
    }

    /* renamed from: l */
    public static long[] m79347l(String[] timeArray) {
        long[] jArr = new long[timeArray.length];
        for (int i11 = 0; i11 < timeArray.length; i11++) {
            jArr[i11] = C20143w1.m79486c(timeArray[i11]);
        }
        return jArr;
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m79336a(AttendanceRules attendanceRules, int position) {
        if (position % 2 == 0 && attendanceRules.getPunchBeforeTime() > 0) {
            return System.currentTimeMillis() + (((long) attendanceRules.getPunchBeforeTime()) * 60000) >= m79346k(attendanceRules.getPunchTimeArray())[position];
        }
        return true;
    }

    /* renamed from: b */
    public static void m79337b(String punchTimeStr, List<PunchRecord> pList, List<PunchRecord> list, int[] autoPunchNoteArray) {
        String[] strArrSplit = punchTimeStr.split(",");
        HashMap map = new HashMap();
        if (autoPunchNoteArray != null && autoPunchNoteArray.length > 0) {
            for (int i11 : autoPunchNoteArray) {
                map.put(Integer.valueOf(i11), Boolean.TRUE);
            }
        }
        if (!C22766f.m91330a(list)) {
            for (int i12 = 0; i12 < list.size(); i12++) {
                PunchRecord punchRecord = list.get(i12);
                int size = ((strArrSplit.length == 2 && punchRecord.getSeq() == 4) ? list.size() : punchRecord.getSeq()) - 1;
                if (size >= 0 && size <= pList.size() - 1) {
                    pList.set(size, m79352q(pList.get(size), punchRecord));
                }
            }
        }
        if (C22766f.m91330a(pList)) {
            return;
        }
        for (PunchRecord punchRecord2 : pList) {
            if (!map.isEmpty() && map.containsKey(Integer.valueOf(punchRecord2.getSeq()))) {
                punchRecord2.setHideNode(true);
            }
        }
    }

    /* renamed from: i */
    public static int m79344i(Context context, AttendanceRules attendanceRules, int shouldPunchSeq) {
        if (attendanceRules == null) {
            return -1;
        }
        long[] jArrM79346k = m79346k(attendanceRules.getPunchTimeArray());
        long j11 = Integer.parseInt(C20089e1.m79296w(context)) * 60000;
        long j12 = Integer.parseInt(C20089e1.m79295v(context)) * 60000;
        long j13 = Integer.parseInt(C20089e1.m79292s(context)) * 60000;
        long j14 = Integer.parseInt(C20089e1.m79291r(context)) * 60000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (shouldPunchSeq >= 0 && shouldPunchSeq <= jArrM79346k.length - 1) {
            int i11 = shouldPunchSeq % 2;
            if (i11 == 0) {
                long j15 = jArrM79346k[shouldPunchSeq];
                if (jCurrentTimeMillis < j15 - j11 || jCurrentTimeMillis > j15 + j12) {
                }
                return shouldPunchSeq;
            }
            if (i11 != 0) {
                long j16 = jArrM79346k[shouldPunchSeq];
                if (jCurrentTimeMillis >= j13 + j16 && jCurrentTimeMillis <= j16 + j14) {
                    return shouldPunchSeq;
                }
            }
        }
        return -1;
    }

    /* renamed from: m */
    public static List<PunchRecord> m79348m(AttendanceRules attendanceRules, String[] defaultName) {
        int i11;
        ArrayList arrayList = new ArrayList();
        List<PunchLimitTimeBean> punchOnOffTimeList = attendanceRules.getPunchOnOffTimeList();
        ArrayList arrayList2 = new ArrayList();
        if (!C22766f.m91330a(attendanceRules.getPunchNameList())) {
            for (PunchNameBean punchNameBean : attendanceRules.getPunchNameList()) {
                arrayList2.add(C26115u.m106829l(punchNameBean.getStartName()) ? defaultName[0] : punchNameBean.getStartName());
                arrayList2.add(C26115u.m106829l(punchNameBean.getEndName()) ? defaultName[1] : punchNameBean.getEndName());
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (!C22766f.m91330a(attendanceRules.getPunchOnOff())) {
            for (PunchOnOffBean punchOnOffBean : attendanceRules.getPunchOnOff()) {
                arrayList3.add(Boolean.valueOf(punchOnOffBean.isStartPunchOn()));
                arrayList3.add(Boolean.valueOf(punchOnOffBean.isEndPunchOn()));
            }
        }
        int i12 = 0;
        while (i12 < attendanceRules.getPunchTimeArray().length) {
            PunchRecord punchRecord = new PunchRecord();
            punchRecord.setStatus(attendanceRules.getPunchShowStatus());
            if (i12 <= arrayList2.size() - 1) {
                punchRecord.setPunchName((String) arrayList2.get(i12));
            }
            if (C26115u.m106829l(punchRecord.getPunchName())) {
                punchRecord.setPunchName(i12 % 2 == 0 ? defaultName[0] : defaultName[1]);
            }
            if (!C22766f.m91330a(punchOnOffTimeList) && (i11 = i12 / 2) <= punchOnOffTimeList.size() - 1) {
                punchRecord.setPunchLimitTimeBean(punchOnOffTimeList.get(i11));
            }
            if (i12 <= arrayList3.size() - 1) {
                punchRecord.setNeedToPunch(((Boolean) arrayList3.get(i12)).booleanValue());
            }
            punchRecord.setHideNode(false);
            punchRecord.setDuty(i12 % 2 == 0 ? 1 : 2);
            int i13 = i12 + 1;
            punchRecord.setSeq(i13);
            punchRecord.setSettingTime(attendanceRules.getPunchTimeArray()[i12]);
            arrayList.add(punchRecord);
            i12 = i13;
        }
        return arrayList;
    }

    /* renamed from: n */
    public static List<PunchRecord> m79349n(String punchTimeStr, String[] defaultName, List<PunchNameBean> punchNameBeanList, List<PunchOnOffBean> punchOnOffList) {
        ArrayList arrayList = new ArrayList();
        if (!C22766f.m91330a(punchNameBeanList)) {
            for (PunchNameBean punchNameBean : punchNameBeanList) {
                arrayList.add(C26115u.m106829l(punchNameBean.getStartName()) ? defaultName[0] : punchNameBean.getStartName());
                arrayList.add(C26115u.m106829l(punchNameBean.getEndName()) ? defaultName[1] : punchNameBean.getEndName());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (!C22766f.m91330a(punchOnOffList)) {
            for (PunchOnOffBean punchOnOffBean : punchOnOffList) {
                arrayList2.add(Boolean.valueOf(punchOnOffBean.isStartPunchOn()));
                arrayList2.add(Boolean.valueOf(punchOnOffBean.isEndPunchOn()));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        String[] strArrSplit = punchTimeStr.split(",");
        int i11 = 0;
        while (i11 < strArrSplit.length) {
            String str = strArrSplit[i11];
            PunchRecord punchRecord = new PunchRecord();
            if (i11 <= arrayList.size() - 1) {
                punchRecord.setPunchName((String) arrayList.get(i11));
            }
            if (C26115u.m106829l(punchRecord.getPunchName())) {
                punchRecord.setPunchName(i11 % 2 == 0 ? defaultName[0] : defaultName[1]);
            }
            if (i11 <= arrayList2.size() - 1) {
                punchRecord.setNeedToPunch(((Boolean) arrayList2.get(i11)).booleanValue());
            }
            punchRecord.setDuty(i11 % 2 == 0 ? 1 : 2);
            punchRecord.setPunchTimeStr(punchTimeStr);
            i11++;
            punchRecord.setSeq(i11);
            punchRecord.setSettingTime(C20143w1.m79488e(str));
            arrayList3.add(punchRecord);
        }
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m79350o(AttendanceRules attendanceRules, int position) {
        int i11;
        FlexiblePunchSetEntity flexiblePunchSetEntity;
        if (position % 2 == 0) {
            return false;
        }
        long[] jArrM79347l = m79347l(attendanceRules.getPunchTimeArray());
        long jM79497n = C20143w1.m79497n();
        try {
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f73823a, (String) null, e11);
        }
        if (!C26115u.m106829l(attendanceRules.getFlexiblePunchSet())) {
            FlexiblePunchSetBean flexiblePunchSetBean = (FlexiblePunchSetBean) C0133a.m637b(attendanceRules.getFlexiblePunchSet(), FlexiblePunchSetBean.class);
            if (!C20086d1.m79259b(flexiblePunchSetBean) || C22766f.m91330a(flexiblePunchSetBean.getList())) {
                flexiblePunchSetEntity = null;
                if (C20086d1.m79259b(flexiblePunchSetEntity) || !flexiblePunchSetEntity.isOpen() || C26115u.m106829l(flexiblePunchSetEntity.getOffWorkHourMin())) {
                    i11 = 0;
                } else {
                    String[] strArrSplit = flexiblePunchSetEntity.getOffWorkHourMin().split(Constants.COLON_SEPARATOR);
                    i11 = (Integer.parseInt(strArrSplit[0]) * 3600) + (Integer.parseInt(strArrSplit[1]) * 60);
                }
            } else {
                int i12 = position / 2;
                List<FlexiblePunchSetEntity> list = flexiblePunchSetBean.getList();
                if (i12 >= 0 && i12 <= list.size() - 1) {
                    flexiblePunchSetEntity = list.get(i12);
                }
                if (C20086d1.m79259b(flexiblePunchSetEntity)) {
                    i11 = 0;
                }
            }
        }
        return attendanceRules.getPunchShowStatus() == 1 && jM79497n < jArrM79347l[position] - ((long) i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m79351p(AttendanceRules attendanceRules, int position) {
        int i11;
        FlexiblePunchSetEntity flexiblePunchSetEntity;
        if (position % 2 != 0) {
            return false;
        }
        long[] jArrM79347l = m79347l(attendanceRules.getPunchTimeArray());
        long jM79497n = C20143w1.m79497n();
        try {
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f73823a, (String) null, e11);
        }
        if (!C26115u.m106829l(attendanceRules.getFlexiblePunchSet())) {
            FlexiblePunchSetBean flexiblePunchSetBean = (FlexiblePunchSetBean) C0133a.m637b(attendanceRules.getFlexiblePunchSet(), FlexiblePunchSetBean.class);
            if (!C20086d1.m79259b(flexiblePunchSetBean) || C22766f.m91330a(flexiblePunchSetBean.getList())) {
                flexiblePunchSetEntity = null;
                if (C20086d1.m79259b(flexiblePunchSetEntity) || !flexiblePunchSetEntity.isOpen() || C26115u.m106829l(flexiblePunchSetEntity.getWorkHourMin())) {
                    i11 = 0;
                } else {
                    String[] strArrSplit = flexiblePunchSetEntity.getWorkHourMin().split(Constants.COLON_SEPARATOR);
                    i11 = (Integer.parseInt(strArrSplit[0]) * 3600) + (Integer.parseInt(strArrSplit[1]) * 60);
                }
            } else {
                int i12 = position / 2;
                List<FlexiblePunchSetEntity> list = flexiblePunchSetBean.getList();
                if (i12 >= 0 && i12 <= list.size() - 1) {
                    flexiblePunchSetEntity = list.get(i12);
                }
                if (C20086d1.m79259b(flexiblePunchSetEntity)) {
                    i11 = 0;
                }
            }
        }
        return attendanceRules.getPunchShowStatus() == 1 && jM79497n > jArrM79347l[position] + ((long) i11);
    }

    /* renamed from: c */
    public static PunchRecord m79338c(PunchRecord oldP, PunchRecord p11) {
        oldP.setDuty(p11.getDuty());
        oldP.setId(p11.getId());
        oldP.setAutomatic(p11.getAutomatic());
        oldP.setClockinLngLat(p11.getClockinLngLat());
        oldP.setClockinAddress(p11.getClockinAddress());
        oldP.setWifiMac(p11.getWifiMac());
        oldP.setUpdatetime(p11.getUpdatetime());
        oldP.setInserttime(p11.getInserttime());
        oldP.setDevice(p11.getDevice());
        oldP.setWifiName(p11.getWifiName());
        oldP.setPicture(p11.getPicture());
        oldP.setObjectId(p11.getObjectId());
        oldP.setMsign(p11.getMsign());
        oldP.setDeptId(p11.getDeptId());
        oldP.setRemark(p11.getRemark());
        oldP.setClockinDate(p11.getClockinDate());
        oldP.setSeq(p11.getSeq());
        oldP.setValid(p11.getValid());
        oldP.setCode(p11.getCode());
        oldP.setUid(p11.getUid());
        oldP.setEnc(p11.getEnc());
        oldP.setPunchBeforeTime(p11.getPunchBeforeTime());
        oldP.setSettingTime(p11.getSettingTime());
        oldP.setUname(p11.getUname());
        oldP.setRate(p11.getRate());
        oldP.setStatus(p11.getStatus());
        oldP.setPunchName(p11.getPunchName());
        oldP.setPunchResult(p11.getPunchResult());
        oldP.setAbnormalPunchTime(p11.getAbnormalPunchTime());
        oldP.setPunchSchedule(p11.getPunchSchedule());
        oldP.setPunchGroupId(p11.getPunchGroupId());
        oldP.setBluetoothMac(p11.getBluetoothMac());
        oldP.setBluetoothName(p11.getBluetoothName());
        return oldP;
    }

    /* renamed from: d */
    public static void m79339d(List<PunchRecord> pList, List<PunchRecord> list) {
        if (!C22766f.m91330a(list)) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                PunchRecord punchRecord = list.get(i11);
                int seq = punchRecord.getSeq() - 1;
                if (seq >= 0 && seq <= pList.size() - 1) {
                    pList.set(seq, m79352q(pList.get(seq), punchRecord));
                }
            }
        }
    }

    /* renamed from: e */
    public static int[] m79340e(String[] timeArray, List<PunchRecord> list) {
        long[] jArrM79342g = m79342g(m79346k(timeArray));
        int iM79341f = m79341f(list);
        C6335d.m22919d().m23008u().mo22905d("PunchGroupDelegate getDutySeq", "shouldPunchPosition=" + iM79341f);
        int iM79343h = m79343h(jArrM79342g);
        C6335d.m22919d().m23008u().mo22905d("PunchGroupDelegate getDutySeq", "timePosition=" + iM79343h);
        if (iM79341f < iM79343h) {
            iM79341f = iM79343h;
        }
        C6335d.m22919d().m23008u().mo22905d("PunchGroupDelegate getDutySeq", "final shouldPunchPosition=" + iM79341f);
        int i11 = 2;
        if ((iM79341f + 1) % 2 != 0) {
            i11 = 1;
        }
        return new int[]{i11, iM79341f};
    }

    /* renamed from: j */
    public static HashMap<Integer, Integer> m79345j(List<PunchRecord> list) {
        if (C22766f.m91330a(list)) {
            return new HashMap<>();
        }
        HashMap<Integer, Integer> map = new HashMap<>();
        for (PunchRecord punchRecord : list) {
            if (punchRecord.getSeq() > 0) {
                map.put(Integer.valueOf(punchRecord.getSeq()), Integer.valueOf(punchRecord.getPunchResult()));
            }
        }
        return map;
    }

    /* renamed from: q */
    public static PunchRecord m79352q(PunchRecord oldP, PunchRecord p11) {
        oldP.setDuty(p11.getDuty());
        oldP.setId(p11.getId());
        oldP.setAutomatic(p11.getAutomatic());
        oldP.setClockinLngLat(p11.getClockinLngLat());
        oldP.setClockinAddress(p11.getClockinAddress());
        oldP.setWifiMac(p11.getWifiMac());
        oldP.setUpdatetime(p11.getUpdatetime());
        oldP.setInserttime(p11.getInserttime());
        oldP.setDevice(p11.getDevice());
        oldP.setWifiName(p11.getWifiName());
        oldP.setPicture(p11.getPicture());
        oldP.setObjectId(p11.getObjectId());
        oldP.setMsign(p11.getMsign());
        oldP.setDeptId(p11.getDeptId());
        oldP.setRemark(p11.getRemark());
        oldP.setClockinDate(p11.getClockinDate());
        oldP.setSeq(p11.getSeq());
        oldP.setValid(p11.getValid());
        oldP.setCode(p11.getCode());
        oldP.setUid(p11.getUid());
        oldP.setPunchResult(p11.getPunchResult());
        oldP.setAbnormalPunchTime(p11.getAbnormalPunchTime());
        oldP.setPunchSchedule(p11.getPunchSchedule());
        oldP.setPunchGroupId(p11.getPunchGroupId());
        oldP.setBluetoothMac(p11.getBluetoothMac());
        oldP.setBluetoothName(p11.getBluetoothName());
        return oldP;
    }

    /* renamed from: r */
    public static void m79353r(List<PunchRecord> pList, PunchRecord punchRecord) {
        int seq;
        if (!C22766f.m91330a(pList) && !C20086d1.m79258a(punchRecord) && punchRecord.getSeq() - 1 >= 0 && seq <= pList.size() - 1) {
            pList.set(seq, m79352q(pList.get(seq), punchRecord));
        }
    }
}
