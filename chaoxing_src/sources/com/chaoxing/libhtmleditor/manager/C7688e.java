package com.chaoxing.libhtmleditor.manager;

import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.mobile.chat.C8623i;
import com.fanzhou.C25727R;
import java.util.ArrayList;
import java.util.List;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libhtmleditor.manager.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7688e {

    /* renamed from: A */
    public static int f24943A = 26;

    /* renamed from: B */
    public static int f24944B = 27;

    /* renamed from: C */
    public static int f24945C = 28;

    /* renamed from: D */
    public static int f24946D = 29;

    /* renamed from: E */
    public static int f24947E = 30;

    /* renamed from: F */
    public static int f24948F = 31;

    /* renamed from: G */
    public static int f24949G = 32;

    /* renamed from: H */
    public static int f24950H = 33;

    /* renamed from: I */
    public static int f24951I = 34;

    /* renamed from: J */
    public static int f24952J = 35;

    /* renamed from: K */
    public static int f24953K = 36;

    /* renamed from: L */
    public static int f24954L = 37;

    /* renamed from: M */
    public static int f24955M = 38;

    /* renamed from: N */
    public static int f24956N = 39;

    /* renamed from: O */
    public static int f24957O = 40;

    /* renamed from: P */
    public static int f24958P = 41;

    /* renamed from: Q */
    public static int f24959Q = 42;

    /* renamed from: R */
    public static int f24960R = 43;

    /* renamed from: S */
    public static int f24961S = 44;

    /* renamed from: T */
    public static int f24962T = 45;

    /* renamed from: U */
    public static int f24963U = 46;

    /* renamed from: V */
    public static int f24964V = 47;

    /* renamed from: W */
    public static int f24965W = 48;

    /* renamed from: X */
    public static int f24966X = 49;

    /* renamed from: Y */
    public static int f24967Y = 50;

    /* renamed from: Z */
    public static int f24968Z = 51;

    /* renamed from: a */
    public static int f24969a = 0;

    /* renamed from: a0 */
    public static int f24970a0 = 52;

    /* renamed from: b */
    public static int f24971b = 1;

    /* renamed from: b0 */
    public static int f24972b0 = 53;

    /* renamed from: c */
    public static int f24973c = 2;

    /* renamed from: c0 */
    public static C7688e f24974c0 = null;

    /* renamed from: d */
    public static int f24975d = 3;

    /* renamed from: e */
    public static int f24976e = 4;

    /* renamed from: f */
    public static int f24977f = 5;

    /* renamed from: g */
    public static int f24978g = 6;

    /* renamed from: h */
    public static int f24979h = 7;

    /* renamed from: i */
    public static int f24980i = 8;

    /* renamed from: j */
    public static int f24981j = 9;

    /* renamed from: k */
    public static int f24982k = 10;

    /* renamed from: l */
    public static int f24983l = 11;

    /* renamed from: m */
    public static int f24984m = 12;

    /* renamed from: n */
    public static int f24985n = 13;

    /* renamed from: o */
    public static int f24986o = 14;

    /* renamed from: p */
    public static int f24987p = 15;

    /* renamed from: q */
    public static int f24988q = 16;

    /* renamed from: r */
    public static int f24989r = 17;

    /* renamed from: s */
    public static int f24990s = 18;

    /* renamed from: t */
    public static int f24991t = 19;

    /* renamed from: u */
    public static int f24992u = 20;

    /* renamed from: v */
    public static int f24993v = 21;

    /* renamed from: w */
    public static int f24994w = 22;

    /* renamed from: x */
    public static int f24995x = 23;

    /* renamed from: y */
    public static int f24996y = 24;

    /* renamed from: z */
    public static int f24997z = 25;

    /* renamed from: b */
    public List<C8623i> m29179b(int[] iArr, boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (iArr == null || iArr.length <= 0) {
            arrayList.add(new C8623i(C7662R.string.attach_aubum, C25727R.drawable.image_icon));
            arrayList.add(new C8623i(C7662R.string.attach_take_pic, C25727R.drawable.photograph_icon));
            if (z11) {
                arrayList.add(new C8623i(C7662R.string.attach_voice, C25727R.drawable.item_voice));
            }
            arrayList.add(new C8623i(C7662R.string.attach_video, C25727R.drawable.item_chat_video));
            arrayList.add(new C8623i(C25727R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
            arrayList.add(new C8623i(C7662R.string.attach_file, C25727R.drawable.item_att_file));
            arrayList.add(new C8623i(C7662R.string.attach_qa, C25727R.drawable.item_chat_qa));
            arrayList.add(new C8623i(C7662R.string.attach_my, C25727R.drawable.item_chat_my));
            if (C40307a.m163725s().mo63339a()) {
                arrayList.add(new C8623i(C7662R.string.attach_note, C25727R.drawable.item_chat_note));
            }
            arrayList.add(new C8623i(C7662R.string.attach_grouplist, C25727R.drawable.item_mission_group));
            arrayList.add(new C8623i(C7662R.string.attach_live, C25727R.drawable.item_chat_live));
            arrayList.add(new C8623i(C7662R.string.attach_location, C25727R.drawable.item_chat_location));
            arrayList.add(new C8623i(C7662R.string.attach_linker, C25727R.drawable.item_chat_linkers));
            arrayList.add(new C8623i(C7662R.string.attach_grade, C25727R.drawable.item_chat_grade));
            return arrayList;
        }
        for (int i11 : iArr) {
            if (i11 == f24969a) {
                arrayList.add(new C8623i(C7662R.string.attach_picture, C25727R.drawable.image_icon));
            } else if (i11 == f24971b) {
                arrayList.add(new C8623i(C7662R.string.attach_take_pic, C25727R.drawable.photograph_icon));
            } else if (i11 != f24973c) {
                if (i11 == f24975d) {
                    if (C40307a.m163725s().mo63339a()) {
                        arrayList.add(new C8623i(C7662R.string.attach_note, C25727R.drawable.item_chat_note));
                    }
                } else if (i11 == f24976e) {
                    arrayList.add(new C8623i(C7662R.string.attach_my, C25727R.drawable.item_chat_my));
                } else if (i11 == f24977f) {
                    arrayList.add(new C8623i(C7662R.string.attach_discuss_mission, C25727R.drawable.item_chat_topic));
                } else if (i11 == f24978g) {
                    arrayList.add(new C8623i(C7662R.string.attach_vote, C25727R.drawable.item_chat_vote));
                } else if (i11 == f24979h) {
                    arrayList.add(new C8623i(C7662R.string.attach_vote_question, C25727R.drawable.item_chat_qa));
                } else if (i11 == f24980i) {
                    arrayList.add(new C8623i(C7662R.string.attach_qa, C25727R.drawable.item_chat_qa));
                } else if (i11 == f24981j) {
                    arrayList.add(new C8623i(C7662R.string.attach_live, C25727R.drawable.item_chat_live));
                } else if (i11 == f24982k) {
                    arrayList.add(new C8623i(C7662R.string.attach_sign_in, C25727R.drawable.item_chat_sign_in));
                } else if (i11 == f24983l) {
                    arrayList.add(new C8623i(C7662R.string.attach_preemptive_answer, C25727R.drawable.item_chat_preemptive_answer));
                } else if (i11 == f24984m) {
                    arrayList.add(new C8623i(C7662R.string.attach_sel_person, C25727R.drawable.item_chat_sel_person));
                } else if (i11 != f24985n && i11 != f24986o) {
                    if (i11 == f24987p) {
                        arrayList.add(new C8623i(C7662R.string.attach_grade, C25727R.drawable.item_chat_grade));
                    } else if (i11 == f24988q) {
                        arrayList.add(new C8623i(C7662R.string.attach_grouplist, C25727R.drawable.item_mission_group));
                    } else if (i11 != f24989r) {
                        if (i11 == f24990s) {
                            arrayList.add(new C8623i(C25727R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
                        } else if (i11 != f24991t && i11 != f24992u && i11 != f24993v) {
                            if (i11 == f24994w) {
                                if (z11) {
                                    arrayList.add(new C8623i(C7662R.string.attach_voice, C25727R.drawable.item_voice));
                                }
                            } else if (i11 != f24995x) {
                                if (i11 == f24996y) {
                                    arrayList.add(new C8623i(C7662R.string.attach_test_mission, C25727R.drawable.item_chat_test_mission));
                                } else if (i11 == f24997z) {
                                    arrayList.add(new C8623i(C7662R.string.attach_examination, C25727R.drawable.item_chat_test_mission));
                                } else if (i11 == f24943A) {
                                    arrayList.add(new C8623i(C7662R.string.attach_video, C25727R.drawable.item_chat_video));
                                } else if (i11 != f24944B && i11 != f24945C) {
                                    if (i11 == f24946D) {
                                        arrayList.add(new C8623i(C7662R.string.attach_select_chapter, C25727R.drawable.item_chat_knowledge));
                                    } else if (i11 != f24947E) {
                                        if (i11 == f24948F) {
                                            arrayList.add(new C8623i(C7662R.string.attach_datum, C25727R.drawable.item_chat_datum));
                                        } else if (i11 != f24949G) {
                                            if (i11 == f24950H) {
                                                arrayList.add(new C8623i(C7662R.string.attach_file, C25727R.drawable.item_att_file));
                                            } else if (i11 == f24951I) {
                                                arrayList.add(new C8623i(C7662R.string.attach_missions, C25727R.drawable.item_mission_activies));
                                            } else if (i11 == f24952J) {
                                                arrayList.add(new C8623i(C7662R.string.attach_notice, C25727R.drawable.item_notice));
                                            } else if (i11 != f24953K) {
                                                if (i11 == f24954L) {
                                                    arrayList.add(new C8623i(C7662R.string.attach_linker, C25727R.drawable.item_chat_linkers));
                                                } else if (i11 != f24955M) {
                                                    if (i11 == f24967Y) {
                                                        arrayList.add(new C8623i(C7662R.string.attach_punchcard, C25727R.drawable.item_topic_punchcard));
                                                    } else if (i11 == f24956N) {
                                                        arrayList.add(new C8623i(C7662R.string.attach_location, C25727R.drawable.item_chat_location));
                                                    } else if (i11 != f24957O && i11 != f24958P) {
                                                        if (i11 == f24959Q) {
                                                            arrayList.add(new C8623i(C7662R.string.attach_microcourse, C25727R.drawable.item_chat_weike));
                                                        } else if (i11 != f24960R) {
                                                            if (i11 == f24961S) {
                                                                arrayList.add(new C8623i(C25727R.string.att_class_task_timer, C25727R.drawable.ic_att_task_timer));
                                                            } else if (i11 == f24962T) {
                                                                arrayList.add(new C8623i(C25727R.string.attach_student_feed_back, C25727R.drawable.item_student_feed_back));
                                                            } else if (i11 == f24963U) {
                                                                arrayList.add(new C8623i(C7662R.string.attach_voice_input, C25727R.drawable.icon_voice_input));
                                                            } else if (i11 == f24964V) {
                                                                arrayList.add(new C8623i(C7662R.string.attach_homework, C25727R.drawable.item_att_homework));
                                                            } else if (i11 == f24965W) {
                                                                arrayList.add(new C8623i(C7662R.string.course_teach_res_lib, C25727R.drawable.item_att_teach_res_lib));
                                                            } else if (i11 == f24966X) {
                                                                arrayList.add(new C8623i(C7662R.string.attach_white_board, C25727R.drawable.item_att_whiteboard));
                                                            } else if (i11 == f24970a0) {
                                                                arrayList.add(new C8623i(C7662R.string.attach_aubum, C25727R.drawable.image_icon));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static C7688e m29178a() {
        if (f24974c0 == null) {
            f24974c0 = new C7688e();
        }
        return f24974c0;
    }
}
