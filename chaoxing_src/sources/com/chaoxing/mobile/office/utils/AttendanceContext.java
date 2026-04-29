package com.chaoxing.mobile.office.utils;

import com.chaoxing.mobile.office.bean.StatisticsFilterBean;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttendanceContext {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DailyFilterOptionEnum {
        OPTION1(-1, 1, "上班1打卡记录"),
        OPTION2(1, 1, "上班1未打卡人员"),
        OPTION3(-2, 2, "下班1打卡记录"),
        OPTION4(2, 2, "下班1未打卡人员"),
        OPTION5(-3, 1, "上班2打卡记录"),
        OPTION6(3, 1, "上班2未打卡人员"),
        OPTION7(-4, 2, "下班2打卡记录"),
        OPTION8(4, 2, "下班2未打卡人员");

        private static final List<StatisticsFilterBean> lookup = new ArrayList();
        private final int duty;
        private final String name;
        private final int seq;

        static {
            Iterator it = EnumSet.allOf(DailyFilterOptionEnum.class).iterator();
            while (it.hasNext()) {
                DailyFilterOptionEnum dailyFilterOptionEnum = (DailyFilterOptionEnum) it.next();
                lookup.add(new StatisticsFilterBean(dailyFilterOptionEnum.seq, dailyFilterOptionEnum.duty, dailyFilterOptionEnum.name));
            }
        }

        public static List<StatisticsFilterBean> valueOf() {
            return lookup;
        }

        DailyFilterOptionEnum(int seq, int duty, String name) {
            this.seq = seq;
            this.name = name;
            this.duty = duty;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PunchResultEnum {
        FREE_PUNCH(0, "正常打卡", "#26A555"),
        NORMAL(1, "正常打卡", "#26A555"),
        LATE(2, "迟到打卡", "#FF8126"),
        EARLY(3, "早退打卡", "#FF8126"),
        LEAVE_NO_PUNCH(4, "请假", "#903DA8"),
        OUT_NO_PUNCH(5, "外出", "#903DA8"),
        NO_PUNCH(6, "未打卡", "#FF4C26");

        private static final Map<Integer, PunchResultEnum> lookup = new HashMap();
        private final String color;
        private final String name;
        private final int type;

        static {
            Iterator it = EnumSet.allOf(PunchResultEnum.class).iterator();
            while (it.hasNext()) {
                PunchResultEnum punchResultEnum = (PunchResultEnum) it.next();
                lookup.put(Integer.valueOf(punchResultEnum.type), punchResultEnum);
            }
        }

        public static Map<Integer, PunchResultEnum> valueOf() {
            return lookup;
        }

        public String getColor() {
            return this.color;
        }

        public String getName() {
            return this.name;
        }

        PunchResultEnum(int type, String name, String color) {
            this.name = name;
            this.type = type;
            this.color = color;
        }
    }

    /* renamed from: a */
    public static List<StatisticsFilterBean> m79100a(int workShiftIndex, String[] defaultName, String[] punchText) {
        int i11 = workShiftIndex * 2;
        ArrayList arrayList = new ArrayList();
        int i12 = i11 - 1;
        StatisticsFilterBean statisticsFilterBean = new StatisticsFilterBean(-i12, 1, defaultName[0] + punchText[0], defaultName[0]);
        StatisticsFilterBean statisticsFilterBean2 = new StatisticsFilterBean(i12, 1, defaultName[0] + punchText[1], defaultName[0]);
        StatisticsFilterBean statisticsFilterBean3 = new StatisticsFilterBean(-i11, 2, defaultName[1] + punchText[0], defaultName[1]);
        StatisticsFilterBean statisticsFilterBean4 = new StatisticsFilterBean(i11, 2, defaultName[1] + punchText[1], defaultName[1]);
        arrayList.add(statisticsFilterBean);
        arrayList.add(statisticsFilterBean2);
        arrayList.add(statisticsFilterBean3);
        arrayList.add(statisticsFilterBean4);
        return arrayList;
    }
}
