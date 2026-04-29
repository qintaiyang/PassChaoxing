package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseMissionItem implements Parcelable {
    public static final Parcelable.Creator<CourseMissionItem> CREATOR = new C7406a();
    private StudentMissionGroup group;
    private boolean isFold;
    private StudentMission mission;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.CourseMissionItem$a */
    public class C7406a implements Parcelable.Creator<CourseMissionItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseMissionItem createFromParcel(Parcel source) {
            return new CourseMissionItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseMissionItem[] newArray(int size) {
            return new CourseMissionItem[size];
        }
    }

    public CourseMissionItem() {
    }

    public static int getMissionIcon(int status, int type) {
        if (status == 2) {
            if (type == 4) {
                return C8207R.drawable.course_task_answer_gray;
            }
            if (type == 5) {
                return C8207R.drawable.course_task_discuss_gray;
            }
            switch (type) {
                case 2:
                    return C8207R.drawable.course_task_sign_in_gray;
                case 11:
                    return C8207R.drawable.course_task_select_gray;
                case 14:
                    return C8207R.drawable.course_task_question_gray;
                case 17:
                    return C8207R.drawable.course_task_live_gray;
                case 19:
                    return C8207R.drawable.course_task_work_gray;
                case 21:
                    return C8207R.drawable.course_task_exam_active_gray;
                case 23:
                    return C8207R.drawable.course_task_mark_gray;
                case 27:
                    return C8207R.drawable.course_task_ware_gray;
                case 35:
                    return C8207R.drawable.course_task_group_gray;
                case 49:
                    return C8207R.drawable.course_task_white_borad_gray;
                case 51:
                    return C8207R.drawable.course_task_sync_class_gray;
                case 58:
                    return C8207R.drawable.course_task_teach_plan_gray;
                default:
                    switch (type) {
                        case 40:
                            return C8207R.drawable.course_task_pptclass_gray;
                        case 41:
                            return C8207R.drawable.course_task_pptactive_gray;
                        case 42:
                            return C8207R.drawable.course_task_test_gray;
                        case 43:
                            return C8207R.drawable.course_task_vote_gray;
                        case 44:
                            return C8207R.drawable.course_task_resource_gray;
                        case 45:
                            return C8207R.drawable.course_task_notice_gray;
                        case 46:
                            return C8207R.drawable.course_task_feed_back_gray;
                        case 47:
                            return C8207R.drawable.course_task_timer_gray;
                        default:
                            return C8207R.drawable.course_task_default_gray;
                    }
            }
        }
        if (status == 1) {
            if (type == 4) {
                return C8207R.drawable.course_task_answer_normal;
            }
            if (type == 5) {
                return C8207R.drawable.course_task_discuss_normal;
            }
            switch (type) {
                case 2:
                    return C8207R.drawable.course_task_sign_in_normal;
                case 11:
                    return C8207R.drawable.course_task_select_normal;
                case 14:
                    return C8207R.drawable.course_task_question_normal;
                case 17:
                    return C8207R.drawable.course_task_live_normal;
                case 19:
                    return C8207R.drawable.course_task_work_normal;
                case 21:
                    return C8207R.drawable.course_task_exam_active_normal;
                case 23:
                    return C8207R.drawable.course_task_mark_normal;
                case 27:
                    return C8207R.drawable.course_task_ware_normal;
                case 35:
                    return C8207R.drawable.course_task_group_normal;
                case 40:
                    return C8207R.drawable.course_task_pptactive_normal;
                case 49:
                    return C8207R.drawable.course_task_white_borad_normal;
                case 51:
                    return C8207R.drawable.course_task_sync_class_normal;
                case 58:
                    return C8207R.drawable.course_task_teach_plan_normal;
                default:
                    switch (type) {
                        case 42:
                            return C8207R.drawable.course_task_test_normal;
                        case 43:
                            return C8207R.drawable.course_task_vote_normal;
                        case 44:
                            return C8207R.drawable.course_task_resource_normal;
                        case 45:
                            return C8207R.drawable.course_task_notice_normal;
                        case 46:
                            return C8207R.drawable.course_task_feed_back_normal;
                        case 47:
                            return C8207R.drawable.course_task_timer_normal;
                        default:
                            return C8207R.drawable.course_task_default_normal;
                    }
            }
        }
        if (type == 2) {
            return C8207R.drawable.course_task_sign_in_light_blue;
        }
        if (type == 11) {
            return C8207R.drawable.course_task_select_light_blue;
        }
        if (type == 14) {
            return C8207R.drawable.course_task_question_light_blue;
        }
        if (type == 17) {
            return C8207R.drawable.course_task_live_light_blue;
        }
        if (type == 19) {
            return C8207R.drawable.course_task_work_light_blue;
        }
        if (type == 21) {
            return C8207R.drawable.course_task_exam_active_light_blue;
        }
        if (type == 23) {
            return C8207R.drawable.course_task_mark_light_blue;
        }
        if (type == 35) {
            return C8207R.drawable.course_task_group_light_blue;
        }
        if (type == 49) {
            return C8207R.drawable.course_task_white_borad_light_blue;
        }
        if (type == 51) {
            return C8207R.drawable.course_task_sync_class_light_blue;
        }
        if (type == 4) {
            return C8207R.drawable.course_task_answer_light_blue;
        }
        if (type == 5) {
            return C8207R.drawable.course_task_discuss_light_blue;
        }
        switch (type) {
            case 42:
                return C8207R.drawable.course_task_test_light_blue;
            case 43:
                return C8207R.drawable.course_task_vote_light_blue;
            case 44:
                return C8207R.drawable.course_task_resource_light_blue;
            case 45:
                return C8207R.drawable.course_task_notice_light_blue;
            case 46:
                return C8207R.drawable.course_task_feed_back_light_blue;
            case 47:
                return C8207R.drawable.course_task_timer_light_blue;
            default:
                return C8207R.drawable.course_task_default_light_blue;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseMissionItem(Parcel in2) {
        this.type = in2.readInt();
        this.group = (StudentMissionGroup) in2.readParcelable(StudentMissionGroup.class.getClassLoader());
        this.mission = (StudentMission) in2.readParcelable(StudentMission.class.getClassLoader());
        this.isFold = in2.readByte() != 0;
    }

    public StudentMissionGroup getGroup() {
        return this.group;
    }

    public StudentMission getMission() {
        return this.mission;
    }

    public int getType() {
        return this.type;
    }

    public boolean isFold() {
        return this.isFold;
    }

    public void setFold(boolean fold) {
        this.isFold = fold;
    }

    public void setGroup(StudentMissionGroup group) {
        this.group = group;
    }

    public void setMission(StudentMission mission) {
        this.mission = mission;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.group, i11);
        parcel.writeParcelable(this.mission, i11);
        parcel.writeByte(this.isFold ? (byte) 1 : (byte) 0);
    }
}
