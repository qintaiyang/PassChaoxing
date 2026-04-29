package p794nx;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.fastjson2.C3841a;
import com.alibaba.fastjson2.C3845b;
import com.baidu.platform.comapi.UIMsg;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chaoxing.input.ime.widget.RimeInputLayout;
import com.chaoxing.libhtmleditor.manager.C7690g;
import com.chaoxing.mobile.chat.p217ui.MoveConversationFolderActivity;
import com.chaoxing.mobile.group.p230ui.OneKeyOperationActivity;
import com.chaoxing.mobile.live.RequestLiveParamsActivity;
import com.chaoxing.mobile.note.p238ui.NoteBatchEditFragment;
import com.chaoxing.mobile.resource.ResourceAdapter;
import com.fanzhou.refresh.PullToRefreshBase;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.AR_DO;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.REF_AR_DO;
import com.landicorp.android.band.services.bean.LDDeviceOperatorMessage;
import com.p434rd.animation.type.AbstractC29915a;
import com.umeng.socialize.bean.HandlerRequestCode;
import com.vivo.push.BuildConfig;
import io.agora.rtc2.Constants;
import org.joda.time.DateTimeConstants;
import p501d1.C32362k;
import p501d1.C32365n;
import p501d1.InterfaceC32369r;
import p637hx.C33702b;
import p684jg.C35147f;
import p732l3.C37313d;
import p775n3.C37860b;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C38026a {

    /* renamed from: b */
    public static final int[][] f140437b = {new int[]{121, 120, 127, 126, 133, InterfaceC32369r.f125242t0, InterfaceC32369r.f125248v0, 138, 145, 144, InterfaceC32369r.f125141E0, 150, 157, InterfaceC32369r.f125151J0, InterfaceC32369r.f125165Q0, 162, InterfaceC32369r.f125175V0, DateTimeConstants.HOURS_PER_WEEK, InterfaceC32369r.f125189b1, InterfaceC32369r.f125186a1, InterfaceC32369r.f125207h1, 180, InterfaceC32369r.f125222m1, 186, 193, 192, InterfaceC32369r.f125246u1, 198, -2, -2}, new int[]{123, 122, InterfaceC32369r.f125233q0, 128, 135, 134, 141, 140, InterfaceC32369r.f125133A0, 146, 153, 152, InterfaceC32369r.f125157M0, InterfaceC32369r.f125155L0, InterfaceC32369r.f125169S0, InterfaceC32369r.f125167R0, InterfaceC32369r.f125179X0, InterfaceC32369r.f125177W0, InterfaceC32369r.f125195d1, InterfaceC32369r.f125192c1, InterfaceC32369r.f125213j1, InterfaceC32369r.f125210i1, 189, 188, InterfaceC32369r.f125240s1, InterfaceC32369r.f125237r1, 201, 200, 816, -3}, new int[]{125, InterfaceC32369r.f125218l0, 131, 130, 137, InterfaceC32369r.f125245u0, InterfaceC32369r.f125252x0, InterfaceC32369r.f125250w0, InterfaceC32369r.f125137C0, 148, InterfaceC32369r.f125149I0, InterfaceC32369r.f125147H0, 161, 160, 167, InterfaceC32369r.f125171T0, InterfaceC32369r.f125183Z0, InterfaceC32369r.f125181Y0, InterfaceC32369r.f125201f1, InterfaceC32369r.f125198e1, 185, InterfaceC32369r.f125216k1, InterfaceC32369r.f125228o1, InterfaceC32369r.f125225n1, 197, C32362k.f125020i, 203, 202, 818, 817}, new int[]{283, 282, 277, 276, 271, 270, 265, 264, 259, 258, 253, C32365n.f125068o, C32365n.f125065l, 246, 241, 240, 235, 234, 229, 228, 223, 222, 217, 216, 211, 210, 205, 204, BaseQuickAdapter.f16712T, -3}, new int[]{285, 284, 279, 278, 273, 272, 267, 266, 261, 260, 255, 254, C37313d.f137844j, C32365n.f125066m, 243, OneKeyOperationActivity.f53343q, 237, 236, 231, 230, 225, 224, 219, 218, 213, 212, 207, 206, 821, 820}, new int[]{287, 286, 281, 280, 275, DefaultImageHeaderParser.f16155n, MoveConversationFolderActivity.f32498j, 268, 263, 262, 257, 256, C32365n.f125067n, 250, 245, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 239, 238, 233, 232, AR_DO._TAG, REF_AR_DO._TAG, 221, 220, 215, 214, 209, 208, 822, -3}, new int[]{289, 288, 295, 294, 301, 300, 307, 306, 313, 312, 319, TypedValues.AttributesType.TYPE_PIVOT_TARGET, PullToRefreshBase.f98898D, C3845b.f7773x, 331, 330, 337, 336, 343, 342, 349, 348, 355, 354, 361, 360, 367, 366, 824, 823}, new int[]{291, 290, 297, 296, 303, 302, 309, 308, 315, 314, 321, 320, 327, 326, 333, 332, 339, 338, 345, 344, 351, AbstractC29915a.f113386d, 357, 356, 363, 362, 369, 368, 825, -3}, new int[]{293, 292, 299, 298, 305, 304, 311, 310, TypedValues.AttributesType.TYPE_EASING, TypedValues.AttributesType.TYPE_PATH_ROTATE, 323, 322, 329, 328, 335, 334, 341, C3841a.f7738g, 347, 346, 353, 352, 359, 358, 365, 364, LDDeviceOperatorMessage.MSG_INNER_RESOONSE_SOCIAL_REMIND, 370, 827, 826}, new int[]{409, 408, 403, 402, 397, 396, 391, 390, 79, 78, -2, -2, 13, 12, 37, 36, 2, -1, 44, 43, 109, 108, 385, C37860b.f139807b, 379, 378, 373, 372, 828, -3}, new int[]{411, 410, 405, 404, 399, 398, 393, 392, 81, 80, 40, -2, 15, 14, 39, 38, 3, -1, -1, 45, 111, 110, RimeInputLayout.f24678m, 386, 381, C35147f.f132722h, 375, 374, 830, 829}, new int[]{413, 412, 407, 406, 401, 400, 395, 394, 83, 82, 41, -3, -3, -3, -3, -3, 5, 4, 47, 46, 113, 112, 389, 388, 383, 382, 377, 376, 831, -3}, new int[]{415, 414, 421, 420, 427, 426, 103, 102, 55, 54, 16, -3, -3, -3, -3, -3, -3, -3, 20, 19, 85, 84, 433, 432, 439, 438, 445, 444, 833, 832}, new int[]{417, 416, 423, 422, 429, 428, 105, 104, 57, 56, -3, -3, -3, -3, -3, -3, -3, -3, 22, 21, 87, 86, 435, 434, 441, 440, 447, 446, 834, -3}, new int[]{419, 418, TypedValues.CycleType.TYPE_WAVE_PHASE, 424, 431, 430, 107, 106, 59, 58, -3, -3, -3, -3, -3, -3, -3, -3, -3, 23, 89, 88, 437, 436, 443, 442, 449, ResourceAdapter.f76802y, 836, 835}, new int[]{481, 480, 475, 474, 469, 468, 48, -2, 30, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, 0, 53, 52, 463, 462, 457, 456, 451, 450, 837, -3}, new int[]{483, 482, 477, 476, 471, 470, 49, -1, -2, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, -2, -1, 465, 464, 459, 458, 453, 452, 839, 838}, new int[]{485, 484, 479, 478, 473, 472, 51, 50, 31, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, 1, -2, 42, 467, 466, 461, 460, 455, 454, 840, -3}, new int[]{487, 486, 493, 492, 499, 498, 97, 96, 61, 60, -3, -3, -3, -3, -3, -3, -3, -3, -3, 26, 91, 90, 505, 504, 511, 510, 517, 516, 842, 841}, new int[]{489, BuildConfig.VERSION_CODE, 495, 494, 501, 500, 99, 98, 63, 62, -3, -3, -3, -3, -3, -3, -3, -3, 28, 27, 93, 92, 507, 506, 513, 512, 519, 518, 843, -3}, new int[]{491, 490, 497, 496, 503, 502, 101, 100, 65, 64, 17, -3, -3, -3, -3, -3, -3, -3, 18, 29, 95, 94, 509, 508, 515, 514, 521, 520, 845, 844}, new int[]{559, 558, 553, 552, 547, BaseQuickAdapter.f16711S, 541, 540, 73, 72, 32, -3, -3, -3, -3, -3, -3, 10, 67, 66, 115, 114, 535, 534, 529, 528, UIMsg.MsgDefine.MSG_COMMON_ENGINE, 522, 846, -3}, new int[]{561, 560, 555, 554, 549, 548, 543, 542, 75, 74, -2, -1, 7, 6, 35, 34, 11, -2, 69, 68, 117, 116, 537, 536, 531, 530, UIMsg.MsgDefine.MSG_MSG_CENTER, 524, 848, 847}, new int[]{563, 562, 557, 556, UIMsg.MsgDefine.MSG_LOG_GESTURE, 550, 545, 544, 77, 76, -2, 33, 9, 8, 25, 24, -1, -2, 71, 70, 119, 118, 539, 538, 533, 532, 527, 526, 849, -3}, new int[]{565, 564, 571, 570, 577, 576, 583, 582, 589, 588, 595, 594, 601, 600, 607, 606, 613, 612, 619, 618, 625, 624, 631, 630, 637, 636, 643, 642, 851, 850}, new int[]{C7690g.f25005u, 566, 573, 572, 579, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED_BASELINE, 585, 584, 591, 590, 597, 596, 603, 602, 609, 608, 615, 614, 621, 620, 627, 626, 633, 632, 639, 638, 645, 644, 852, -3}, new int[]{569, 568, 575, 574, 581, 580, 587, 586, 593, 592, 599, 598, 605, 604, 611, 610, 617, 616, 623, 622, 629, 628, 635, 634, 641, 640, 647, 646, 854, 853}, new int[]{727, 726, Constants.AUDIO_MIXING_REASON_ONE_LOOP_COMPLETED, 720, 715, Constants.AUDIO_MIXING_STATE_FAILED, 709, 708, 703, 702, 697, 696, 691, 690, 685, 684, 679, 678, 673, ResourceAdapter.f76801x, 667, 666, 661, 660, 655, 654, 649, 648, 855, -3}, new int[]{729, 728, Constants.AUDIO_MIXING_REASON_ALL_LOOPS_COMPLETED, 722, 717, 716, Constants.AUDIO_MIXING_STATE_PAUSED, Constants.AUDIO_MIXING_STATE_PLAYING, 705, 704, 699, 698, 693, 692, 687, 686, 681, 680, 675, 674, 669, 668, NoteBatchEditFragment.f64229J, 662, 657, 656, 651, 650, 857, 856}, new int[]{731, 730, 725, Constants.AUDIO_MIXING_REASON_STOPPED_BY_USER, 719, 718, Constants.AUDIO_MIXING_STATE_STOPPED, 712, TypedValues.TransitionType.TYPE_TRANSITION_FLAGS, 706, 701, 700, 695, 694, 689, 688, 683, 682, 677, 676, 671, 670, NoteBatchEditFragment.f64231L, NoteBatchEditFragment.f64230K, 659, 658, 653, 652, 858, -3}, new int[]{733, 732, 739, 738, 745, 744, 751, 750, 757, 756, 763, 762, RequestLiveParamsActivity.f59280d, 768, 775, 774, 781, 780, 787, 786, 793, 792, 799, 798, 805, 804, Constants.RHYTHM_PLAYER_STATE_OPENING, Constants.RHYTHM_PLAYER_STATE_IDLE, 860, 859}, new int[]{735, 734, 741, 740, 747, 746, 753, 752, 759, 758, HandlerRequestCode.SINA_SHARE_REQUEST_CODE, 764, 771, 770, 777, 776, 783, 782, 789, 788, 795, 794, 801, 800, 807, 806, Constants.RHYTHM_PLAYER_STATE_PLAYING, Constants.RHYTHM_PLAYER_STATE_DECODING, 861, -3}, new int[]{737, 736, 743, 742, 749, 748, 755, 754, 761, 760, 767, 766, 773, 772, 779, 778, 785, 784, 791, 790, 797, 796, Constants.RHYTHM_PLAYER_ERROR_FILE_OVER_DURATION_LIMIT, 802, 809, 808, 815, Constants.RHYTHM_PLAYER_STATE_FAILED, 863, 862}};

    /* renamed from: a */
    public final C33702b f140438a;

    /* renamed from: a */
    public byte[] m156639a() {
        byte[] bArr = new byte[144];
        int iM136470k = this.f140438a.m136470k();
        int iM136474o = this.f140438a.m136474o();
        for (int i11 = 0; i11 < iM136470k; i11++) {
            int[] iArr = f140437b[i11];
            for (int i12 = 0; i12 < iM136474o; i12++) {
                int i13 = iArr[i12];
                if (i13 >= 0 && this.f140438a.m136467f(i12, i11)) {
                    int i14 = i13 / 6;
                    bArr[i14] = (byte) (((byte) (1 << (5 - (i13 % 6)))) | bArr[i14]);
                }
            }
        }
        return bArr;
    }

    public C38026a(C33702b c33702b) {
        this.f140438a = c33702b;
    }
}
