package com.chaoxing.study.contacts.widget;

import android.text.TextUtils;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.widget.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24545q {

    /* renamed from: b */
    public static final String f93440b = "HanziToPinyin";

    /* renamed from: c */
    public static final boolean f93441c = false;

    /* renamed from: f */
    public static final String f93444f = "阿";

    /* renamed from: g */
    public static final String f93445g = "鿿";

    /* renamed from: i */
    public static C24545q f93447i;

    /* renamed from: a */
    public final boolean f93448a;

    /* renamed from: d */
    public static final char[] f93442d = {38463, 21710, 23433, 32942, 20985, 20843, 25344, 25203, 37030, 21241, 38466, 22868, 20283, 23620, 36793, 28780, 24971, 27715, 20907, 30326, 23788, 22163, 20594, 21442, 20179, 25761, 20874, 23934, 26365, 26366, 23652, 21449, 33414, 36799, 20261, 25220, 36710, 25275, 27784, 27785, 38455, 21507, 20805, 25277, 20986, 27451, 25571, 24027, 20997, 21561, 26110, 36916, 21618, 21254, 20945, 31895, 27718, 23828, 37032, 25619, 21649, 21574, 20025, 24403, 20992, 22042, 25189, 28783, 27664, 22002, 30008, 20993, 29241, 19969, 19999, 19996, 21562, 21438, 32785, 35176, 21544, 22810, 22968, 35830, 22848, 38821, 20799, 21457, 24070, 21274, 39134, 20998, 20016, 35205, 20175, 32017, 20245, 26094, 20357, 29976, 20872, 30347, 25096, 32473, 26681, 21039, 24037, 21246, 20272, 29916, 20054, 20851, 20809, 24402, 20008, 21593, 21704, 21645, 20292, 22831, 33568, 35779, 40658, 25323, 20136, 22135, 21503, 40769, 20079, 33457, 24576, 29375, 24031, 28784, 26127, 21529, 19980, 21152, 25099, 27743, 33405, 38454, 24062, 22357, 20866, 20009, 20965, 23010, 22104, 20891, 21652, 24320, 21002, 24572, 23611, 21308, 32910, 21157, 31354, 25248, 25181, 22840, 33967, 23485, 21281, 20111, 22372, 25193, 22403, 26469, 20848, 21879, 25438, 32907, 21202, 23834, 21013, 20457, 22849, 33391, 25769, 21015, 25294, 21026, 28316, 22230, 40857, 30620, 22108, 23048, 30055, 25249, 32599, 21603, 22920, 22475, 23258, 29284, 29483, 20040, 21573, 38376, 30015, 21674, 23424, 21941, 20060, 27665, 21517, 35884, 25720, 21726, 27626, 21999, 25295, 33097, 22241, 22228, 23404, 30098, 23070, 24641, 33021, 22958, 25288, 23330, 40479, 25423, 22236, 23425, 22942, 20892, 32698, 22900, 22907, 30111, 40641, 37069, 21908, 35764, 22929, 25293, 30469, 20051, 25243, 21624, 21943, 21257, 19989, 22248, 21117, 27669, 23000, 20050, 38027, 21078, 20166, 19971, 25488, 21315, 21595, 24708, 30335, 20146, 29381, 33422, 19992, 21306, 23761, 32570, 22795, 21605, 31331, 23046, 24825, 20154, 25172, 26085, 33592, 21433, 37018, 25404, 22567, 23121, 30628, 25468, 20200, 27618, 19977, 26706, 25531, 38314, 26862, 20711, 26432, 31579, 23665, 20260, 24368, 22882, 30003, 33688, 25938, 21319, 23608, 21454, 20070, 21047, 34928, 38377, 21452, 35841, 21550, 35828, 21430, 24554, 25436, 33487, 29435, 22794, 23385, 21766, 20182, 22268, 22349, 27748, 22834, 24529, 29093, 21076, 22825, 26091, 24086, 21381, 22258, 20599, 20984, 28237, 25512, 21534, 20039, 31349, 27498, 24367, 23587, 21361, 26167, 32705, 25373, 20044, 22805, 34418, 20186, 20065, 28785, 20123, 24515, 26143, 20982, 20241, 21505, 21509, 21066, 22339, 20011, 24697, 22830, 24186, 20539, 19968, 22233, 24212, 21727, 20323, 20248, 25180, 22246, 26352, 26197, 31584, 31612, 24064, 28797, 20802, 21288, 20654, 21017, 36156, 24590, 22679, 25166, 25434, 27838, 24352, 38271, 38263, 20299, 34567, 36126, 20105, 20043, 23769, 24226, 20013, 24030, 26417, 25235, 25341, 19987, 22918, 38585, 23442, 21331, 20082, 23447, 37049, 31199, 38075, 21404, 23562, 26152, 20825, 40899, 40900};

    /* renamed from: e */
    public static final byte[][] f93443e = {new byte[]{65, 0, 0, 0, 0, 0}, new byte[]{65, 73, 0, 0, 0, 0}, new byte[]{65, 78, 0, 0, 0, 0}, new byte[]{65, 78, InterfaceC3877j.a.f7836i0, 0, 0, 0}, new byte[]{65, ASN1.TAG_ApplIdentifier, 0, 0, 0, 0}, new byte[]{66, 65, 0, 0, 0, 0}, new byte[]{66, 65, 73, 0, 0, 0}, new byte[]{66, 65, 78, 0, 0, 0}, new byte[]{66, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{66, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{66, 69, 73, 0, 0, 0}, new byte[]{66, 69, 78, 0, 0, 0}, new byte[]{66, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{66, 73, 0, 0, 0, 0}, new byte[]{66, 73, 65, 78, 0, 0}, new byte[]{66, 73, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{66, 73, 69, 0, 0, 0}, new byte[]{66, 73, 78, 0, 0, 0}, new byte[]{66, 73, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{66, ASN1.TAG_ApplIdentifier, 0, 0, 0, 0}, new byte[]{66, 85, 0, 0, 0, 0}, new byte[]{67, 65, 0, 0, 0, 0}, new byte[]{67, 65, 73, 0, 0, 0}, new byte[]{67, 65, 78, 0, 0, 0}, new byte[]{67, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{67, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{67, 69, 0, 0, 0, 0}, new byte[]{67, 69, 78, 0, 0, 0}, new byte[]{67, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{90, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{67, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 65, 0, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 65, 73, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 65, 78, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 65, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 69, 0, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 69, 78, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 69, 78, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 69, 78, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 69, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 73, 0, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, ASN1.TAG_ApplIdentifier, 85, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 85, 0, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 85, 65, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 85, 65, 73, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 85, 65, 78, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 85, 65, 78, InterfaceC3877j.a.f7836i0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 85, 73, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 85, 78, 0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 85, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{67, 73, 0, 0, 0, 0}, new byte[]{67, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{67, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{67, 85, 0, 0, 0, 0}, new byte[]{67, 85, 65, 78, 0, 0}, new byte[]{67, 85, 73, 0, 0, 0}, new byte[]{67, 85, 78, 0, 0, 0}, new byte[]{67, 85, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{68, 65, 0, 0, 0, 0}, new byte[]{68, 65, 73, 0, 0, 0}, new byte[]{68, 65, 78, 0, 0, 0}, new byte[]{68, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{68, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{68, 69, 0, 0, 0, 0}, new byte[]{68, 69, 78, 0, 0, 0}, new byte[]{68, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{68, 73, 0, 0, 0, 0}, new byte[]{68, 73, 65, 0, 0, 0}, new byte[]{68, 73, 65, 78, 0, 0}, new byte[]{68, 73, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{68, 73, 69, 0, 0, 0}, new byte[]{68, 73, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{68, 73, 85, 0, 0, 0}, new byte[]{68, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{68, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{68, 85, 0, 0, 0, 0}, new byte[]{68, 85, 65, 78, 0, 0}, new byte[]{68, 85, 73, 0, 0, 0}, new byte[]{68, 85, 78, 0, 0, 0}, new byte[]{68, 85, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{69, 0, 0, 0, 0, 0}, new byte[]{69, 73, 0, 0, 0, 0}, new byte[]{69, 78, 0, 0, 0, 0}, new byte[]{69, 78, InterfaceC3877j.a.f7836i0, 0, 0, 0}, new byte[]{69, 82, 0, 0, 0, 0}, new byte[]{ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 65, 0, 0, 0, 0}, new byte[]{ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 65, 78, 0, 0, 0}, new byte[]{ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 69, 73, 0, 0, 0}, new byte[]{ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 69, 78, 0, 0, 0}, new byte[]{ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 73, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, ASN1.TAG_ApplIdentifier, 0, 0, 0, 0}, new byte[]{ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 85, 0, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 65, 0, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 65, 73, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 65, 78, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 69, 0, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 69, 73, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 69, 78, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 85, 0, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 85, 65, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 85, 65, 73, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 85, 65, 78, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 85, 65, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 85, 73, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 85, 78, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7836i0, 85, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 65, 0, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 65, 73, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 65, 78, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 69, 0, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 69, 73, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 69, 78, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 77, 0, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 85, 0, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 85, 65, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 85, 65, 73, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 85, 65, 78, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 85, 65, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 85, 73, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 85, 78, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7838j0, 85, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 73, 0, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 73, 65, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 73, 65, 78, 0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 73, 65, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 73, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 73, 69, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 73, 78, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 73, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 73, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 73, 85, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 85, 0, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 85, 65, 78, 0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 85, 69, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 85, 78, 0, 0, 0}, new byte[]{75, 65, 0, 0, 0, 0}, new byte[]{75, 65, 73, 0, 0, 0}, new byte[]{75, 65, 78, 0, 0, 0}, new byte[]{75, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{75, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{75, 69, 0, 0, 0, 0}, new byte[]{75, 69, 78, 0, 0, 0}, new byte[]{75, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{75, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{75, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{75, 85, 0, 0, 0, 0}, new byte[]{75, 85, 65, 0, 0, 0}, new byte[]{75, 85, 65, 73, 0, 0}, new byte[]{75, 85, 65, 78, 0, 0}, new byte[]{75, 85, 65, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{75, 85, 73, 0, 0, 0}, new byte[]{75, 85, 78, 0, 0, 0}, new byte[]{75, 85, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{76, 65, 0, 0, 0, 0}, new byte[]{76, 65, 73, 0, 0, 0}, new byte[]{76, 65, 78, 0, 0, 0}, new byte[]{76, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{76, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{76, 69, 0, 0, 0, 0}, new byte[]{76, 69, 73, 0, 0, 0}, new byte[]{76, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{76, 73, 0, 0, 0, 0}, new byte[]{76, 73, 65, 0, 0, 0}, new byte[]{76, 73, 65, 78, 0, 0}, new byte[]{76, 73, 65, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{76, 73, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{76, 73, 69, 0, 0, 0}, new byte[]{76, 73, 78, 0, 0, 0}, new byte[]{76, 73, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{76, 73, 85, 0, 0, 0}, new byte[]{76, ASN1.TAG_ApplIdentifier, 0, 0, 0, 0}, new byte[]{76, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{76, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{76, 85, 0, 0, 0, 0}, new byte[]{76, 85, 65, 78, 0, 0}, new byte[]{76, 85, 69, 0, 0, 0}, new byte[]{76, 85, 78, 0, 0, 0}, new byte[]{76, 85, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{77, 0, 0, 0, 0, 0}, new byte[]{77, 65, 0, 0, 0, 0}, new byte[]{77, 65, 73, 0, 0, 0}, new byte[]{77, 65, 78, 0, 0, 0}, new byte[]{77, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{77, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{77, 69, 0, 0, 0, 0}, new byte[]{77, 69, 73, 0, 0, 0}, new byte[]{77, 69, 78, 0, 0, 0}, new byte[]{77, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{77, 73, 0, 0, 0, 0}, new byte[]{77, 73, 65, 78, 0, 0}, new byte[]{77, 73, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{77, 73, 69, 0, 0, 0}, new byte[]{77, 73, 78, 0, 0, 0}, new byte[]{77, 73, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{77, 73, 85, 0, 0, 0}, new byte[]{77, ASN1.TAG_ApplIdentifier, 0, 0, 0, 0}, new byte[]{77, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{77, 85, 0, 0, 0, 0}, new byte[]{78, 0, 0, 0, 0, 0}, new byte[]{78, 65, 0, 0, 0, 0}, new byte[]{78, 65, 73, 0, 0, 0}, new byte[]{78, 65, 78, 0, 0, 0}, new byte[]{78, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{78, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{78, 69, 0, 0, 0, 0}, new byte[]{78, 69, 73, 0, 0, 0}, new byte[]{78, 69, 78, 0, 0, 0}, new byte[]{78, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{78, 73, 0, 0, 0, 0}, new byte[]{78, 73, 65, 78, 0, 0}, new byte[]{78, 73, 65, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{78, 73, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{78, 73, 69, 0, 0, 0}, new byte[]{78, 73, 78, 0, 0, 0}, new byte[]{78, 73, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{78, 73, 85, 0, 0, 0}, new byte[]{78, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{78, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{78, 85, 0, 0, 0, 0}, new byte[]{78, 85, 65, 78, 0, 0}, new byte[]{78, 85, 69, 0, 0, 0}, new byte[]{78, 85, 78, 0, 0, 0}, new byte[]{78, 85, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{ASN1.TAG_ApplIdentifier, 0, 0, 0, 0, 0}, new byte[]{ASN1.TAG_ApplIdentifier, 85, 0, 0, 0, 0}, new byte[]{80, 65, 0, 0, 0, 0}, new byte[]{80, 65, 73, 0, 0, 0}, new byte[]{80, 65, 78, 0, 0, 0}, new byte[]{80, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{80, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{80, 69, 73, 0, 0, 0}, new byte[]{80, 69, 78, 0, 0, 0}, new byte[]{80, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{80, 73, 0, 0, 0, 0}, new byte[]{80, 73, 65, 78, 0, 0}, new byte[]{80, 73, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{80, 73, 69, 0, 0, 0}, new byte[]{80, 73, 78, 0, 0, 0}, new byte[]{80, 73, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{80, ASN1.TAG_ApplIdentifier, 0, 0, 0, 0}, new byte[]{80, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{80, 85, 0, 0, 0, 0}, new byte[]{ASN1.TAG_ApplPath, 73, 0, 0, 0, 0}, new byte[]{ASN1.TAG_ApplPath, 73, 65, 0, 0, 0}, new byte[]{ASN1.TAG_ApplPath, 73, 65, 78, 0, 0}, new byte[]{ASN1.TAG_ApplPath, 73, 65, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{ASN1.TAG_ApplPath, 73, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{ASN1.TAG_ApplPath, 73, 69, 0, 0, 0}, new byte[]{ASN1.TAG_ApplPath, 73, 78, 0, 0, 0}, new byte[]{ASN1.TAG_ApplPath, 73, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{ASN1.TAG_ApplPath, 73, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{ASN1.TAG_ApplPath, 73, 85, 0, 0, 0}, new byte[]{ASN1.TAG_ApplPath, 85, 0, 0, 0, 0}, new byte[]{ASN1.TAG_ApplPath, 85, 65, 78, 0, 0}, new byte[]{ASN1.TAG_ApplPath, 85, 69, 0, 0, 0}, new byte[]{ASN1.TAG_ApplPath, 85, 78, 0, 0, 0}, new byte[]{82, 65, 78, 0, 0, 0}, new byte[]{82, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{82, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{82, 69, 0, 0, 0, 0}, new byte[]{82, 69, 78, 0, 0, 0}, new byte[]{82, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{82, 73, 0, 0, 0, 0}, new byte[]{82, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{82, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{82, 85, 0, 0, 0, 0}, new byte[]{82, 85, 65, 0, 0, 0}, new byte[]{82, 85, 65, 78, 0, 0}, new byte[]{82, 85, 73, 0, 0, 0}, new byte[]{82, 85, 78, 0, 0, 0}, new byte[]{82, 85, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{83, 65, 0, 0, 0, 0}, new byte[]{83, 65, 73, 0, 0, 0}, new byte[]{83, 65, 78, 0, 0, 0}, new byte[]{83, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{83, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{83, 69, 0, 0, 0, 0}, new byte[]{83, 69, 78, 0, 0, 0}, new byte[]{83, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 65, 0, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 65, 73, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 65, 78, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 65, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 69, 0, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 69, 78, 0, 0}, new byte[]{88, 73, 78, 0, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 69, 78, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 69, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 73, 0, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, ASN1.TAG_ApplIdentifier, 85, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 85, 0, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 85, 65, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 85, 65, 73, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 85, 65, 78, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 85, 65, 78, InterfaceC3877j.a.f7836i0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 85, 73, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 85, 78, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 85, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{83, 73, 0, 0, 0, 0}, new byte[]{83, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{83, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{83, 85, 0, 0, 0, 0}, new byte[]{83, 85, 65, 78, 0, 0}, new byte[]{83, 85, 73, 0, 0, 0}, new byte[]{83, 85, 78, 0, 0, 0}, new byte[]{83, 85, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{84, 65, 0, 0, 0, 0}, new byte[]{84, 65, 73, 0, 0, 0}, new byte[]{84, 65, 78, 0, 0, 0}, new byte[]{84, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{84, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{84, 69, 0, 0, 0, 0}, new byte[]{84, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{84, 73, 0, 0, 0, 0}, new byte[]{84, 73, 65, 78, 0, 0}, new byte[]{84, 73, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{84, 73, 69, 0, 0, 0}, new byte[]{84, 73, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{84, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{84, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{84, 85, 0, 0, 0, 0}, new byte[]{84, 85, 65, 78, 0, 0}, new byte[]{84, 85, 73, 0, 0, 0}, new byte[]{84, 85, 78, 0, 0, 0}, new byte[]{84, 85, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{87, 65, 0, 0, 0, 0}, new byte[]{87, 65, 73, 0, 0, 0}, new byte[]{87, 65, 78, 0, 0, 0}, new byte[]{87, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{87, 69, 73, 0, 0, 0}, new byte[]{87, 69, 78, 0, 0, 0}, new byte[]{87, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{87, ASN1.TAG_ApplIdentifier, 0, 0, 0, 0}, new byte[]{87, 85, 0, 0, 0, 0}, new byte[]{88, 73, 0, 0, 0, 0}, new byte[]{88, 73, 65, 0, 0, 0}, new byte[]{88, 73, 65, 78, 0, 0}, new byte[]{88, 73, 65, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{88, 73, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{88, 73, 69, 0, 0, 0}, new byte[]{88, 73, 78, 0, 0, 0}, new byte[]{88, 73, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{88, 73, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{88, 73, 85, 0, 0, 0}, new byte[]{88, 85, 0, 0, 0, 0}, new byte[]{88, 85, 65, 78, 0, 0}, new byte[]{88, 85, 69, 0, 0, 0}, new byte[]{88, 85, 78, 0, 0, 0}, new byte[]{89, 65, 0, 0, 0, 0}, new byte[]{89, 65, 78, 0, 0, 0}, new byte[]{89, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{89, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{89, 69, 0, 0, 0, 0}, new byte[]{89, 73, 0, 0, 0, 0}, new byte[]{89, 73, 78, 0, 0, 0}, new byte[]{89, 73, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{89, ASN1.TAG_ApplIdentifier, 0, 0, 0, 0}, new byte[]{89, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{89, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{89, 85, 0, 0, 0, 0}, new byte[]{89, 85, 65, 78, 0, 0}, new byte[]{89, 85, 69, 0, 0, 0}, new byte[]{89, 85, 78, 0, 0, 0}, new byte[]{InterfaceC3877j.a.f7850p0, 85, 78, 0, 0, 0}, new byte[]{89, 85, 78, 0, 0, 0}, new byte[]{90, 65, 0, 0, 0, 0}, new byte[]{90, 65, 73, 0, 0, 0}, new byte[]{90, 65, 78, 0, 0, 0}, new byte[]{90, 65, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{90, 65, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{90, 69, 0, 0, 0, 0}, new byte[]{90, 69, 73, 0, 0, 0}, new byte[]{90, 69, 78, 0, 0, 0}, new byte[]{90, 69, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 65, 0, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 65, 73, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 65, 78, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 65, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{67, InterfaceC3877j.a.f7838j0, 65, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 65, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 65, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 69, 0, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 69, 78, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 69, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 73, 0, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 73, 0, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 73, 0, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, ASN1.TAG_ApplIdentifier, 85, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 85, 0, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 85, 65, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 85, 65, 73, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 85, 65, 78, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 85, 65, 78, InterfaceC3877j.a.f7836i0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 85, 73, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 85, 78, 0, 0}, new byte[]{90, InterfaceC3877j.a.f7838j0, 85, ASN1.TAG_ApplIdentifier, 0, 0}, new byte[]{90, 73, 0, 0, 0, 0}, new byte[]{90, ASN1.TAG_ApplIdentifier, 78, InterfaceC3877j.a.f7836i0, 0, 0}, new byte[]{90, ASN1.TAG_ApplIdentifier, 85, 0, 0, 0}, new byte[]{90, 85, 0, 0, 0, 0}, new byte[]{90, 85, 65, 78, 0, 0}, new byte[]{90, 85, 73, 0, 0, 0}, new byte[]{90, 85, 78, 0, 0, 0}, new byte[]{90, 85, ASN1.TAG_ApplIdentifier, 0, 0, 0}, new byte[]{0, 0, 0, 0, 0, 0}, new byte[]{83, InterfaceC3877j.a.f7838j0, 65, 78, 0, 0}, new byte[]{0, 0, 0, 0, 0, 0}};

    /* renamed from: h */
    public static final Collator f93446h = Collator.getInstance(Locale.CHINA);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.q$a */
    public static class a {

        /* renamed from: d */
        public static final String f93449d = " ";

        /* renamed from: e */
        public static final int f93450e = 1;

        /* renamed from: f */
        public static final int f93451f = 2;

        /* renamed from: g */
        public static final int f93452g = 3;

        /* renamed from: a */
        public int f93453a;

        /* renamed from: b */
        public String f93454b;

        /* renamed from: c */
        public String f93455c;

        public a() {
        }

        public a(int var1, String var2, String var3) {
            this.f93453a = var1;
            this.f93454b = var2;
            this.f93455c = var3;
        }
    }

    /* renamed from: b */
    public static boolean m100375b() {
        char[] cArr = f93442d;
        char c11 = cArr[0];
        String string = Character.toString(c11);
        for (char c12 : cArr) {
            if (c11 != c12) {
                String string2 = Character.toString(c12);
                if (f93446h.compare(string, string2) >= 0) {
                    return false;
                }
                string = string2;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static C24545q m100376d() {
        int i11;
        synchronized (C24545q.class) {
            try {
                C24545q c24545q = f93447i;
                if (c24545q != null) {
                    return c24545q;
                }
                Locale[] availableLocales = Collator.getAvailableLocales();
                int length = availableLocales.length;
                while (i11 < length) {
                    Locale locale = availableLocales[i11];
                    i11 = (locale.equals(Locale.CHINA) || (locale.getLanguage().equals("zh") && locale.getCountry().equals("HANS"))) ? 0 : i11 + 1;
                    C24545q c24545q2 = new C24545q(true);
                    f93447i = c24545q2;
                    return c24545q2;
                }
                C24545q c24545q3 = new C24545q(true);
                f93447i = c24545q3;
                return c24545q3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public ArrayList<a> m100378c(String var1) {
        ArrayList<a> arrayList = new ArrayList<>();
        if (this.f93448a && !TextUtils.isEmpty(var1)) {
            int length = var1.length();
            StringBuilder sb2 = new StringBuilder();
            int i11 = 1;
            for (int i12 = 0; i12 < length; i12++) {
                char cCharAt = var1.charAt(i12);
                if (cCharAt == ' ') {
                    if (sb2.length() > 0) {
                        m100377a(sb2, arrayList, i11);
                    }
                } else if (cCharAt < 256) {
                    if (i11 != 1 && sb2.length() > 0) {
                        m100377a(sb2, arrayList, i11);
                    }
                    sb2.append(cCharAt);
                    i11 = 1;
                } else {
                    a aVarM100379e = m100379e(cCharAt);
                    int i13 = aVarM100379e.f93453a;
                    if (i13 == 2) {
                        if (sb2.length() > 0) {
                            m100377a(sb2, arrayList, i11);
                        }
                        arrayList.add(aVarM100379e);
                        i11 = 2;
                    } else {
                        if (i11 != i13 && sb2.length() > 0) {
                            m100377a(sb2, arrayList, i11);
                        }
                        i11 = aVarM100379e.f93453a;
                        sb2.append(cCharAt);
                    }
                }
            }
            if (sb2.length() > 0) {
                m100377a(sb2, arrayList, i11);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public final a m100379e(char var1) {
        int length;
        byte b11;
        a aVar = new a();
        String string = Character.toString(var1);
        aVar.f93454b = string;
        if (var1 < 256) {
            aVar.f93453a = 1;
            aVar.f93455c = string;
            return aVar;
        }
        Collator collator = f93446h;
        int iCompare = collator.compare(string, f93444f);
        if (iCompare < 0) {
            aVar.f93453a = 3;
            aVar.f93455c = string;
            return aVar;
        }
        int i11 = 0;
        if (iCompare == 0) {
            aVar.f93453a = 2;
            length = 0;
        } else {
            iCompare = collator.compare(string, f93445g);
            if (iCompare > 0) {
                aVar.f93453a = 3;
                aVar.f93455c = string;
                return aVar;
            }
            if (iCompare == 0) {
                aVar.f93453a = 2;
                length = f93442d.length - 1;
            } else {
                length = -1;
            }
        }
        aVar.f93453a = 2;
        if (length < 0) {
            int length2 = f93442d.length - 1;
            int i12 = 0;
            while (i12 <= length2) {
                length = (i12 + length2) / 2;
                iCompare = f93446h.compare(string, Character.toString(f93442d[length]));
                if (iCompare == 0) {
                    break;
                }
                if (iCompare > 0) {
                    i12 = length + 1;
                } else {
                    length2 = length - 1;
                }
            }
        }
        if (iCompare < 0) {
            length--;
        }
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            byte[] bArr = f93443e[length];
            if (i11 >= bArr.length || (b11 = bArr[i11]) == 0) {
                break;
            }
            sb2.append((char) b11);
            i11++;
        }
        String string2 = sb2.toString();
        aVar.f93455c = string2;
        if (TextUtils.isEmpty(string2)) {
            aVar.f93453a = 3;
            aVar.f93455c = aVar.f93454b;
        }
        return aVar;
    }

    public C24545q(boolean var1) {
        this.f93448a = var1;
    }

    /* renamed from: a */
    public final void m100377a(StringBuilder var1, ArrayList<a> var2, int var3) {
        String string = var1.toString();
        var2.add(new a(var3, string, string));
        var1.setLength(0);
    }
}
