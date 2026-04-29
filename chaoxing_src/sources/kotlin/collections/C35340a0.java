package kotlin.collections;

import androidx.activity.C0264s;
import c50.C3132g;
import j50.InterfaceC35063f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import junit.framework.C35212b;
import kotlin.C35487h2;
import kotlin.C35632j1;
import kotlin.C36649t1;
import kotlin.C36760x1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36586s0;
import kotlin.InterfaceC36765z0;
import kotlin.Pair;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35648h;
import kotlin.jvm.internal.C35650i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.random.Random;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.C36699v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001a0.AbstractC0000a;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import r50.InterfaceC39452a;
import y50.C41568l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\n_Arrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,25267:1\n12687#1,2:25268\n12697#1,2:25270\n1310#1,2:25272\n1318#1,2:25274\n1326#1,2:25276\n1334#1,2:25278\n1342#1,2:25280\n1350#1,2:25282\n1358#1,2:25284\n1366#1,2:25286\n1374#1,2:25288\n2353#1,5:25290\n2366#1,5:25295\n2379#1,5:25300\n2392#1,5:25305\n2405#1,5:25310\n2418#1,5:25315\n2431#1,5:25320\n2444#1,5:25325\n2457#1,5:25330\n4344#1,2:25336\n4354#1,2:25338\n4364#1,2:25340\n4374#1,2:25342\n4384#1,2:25344\n4394#1,2:25346\n4404#1,2:25348\n4414#1,2:25350\n4424#1,2:25352\n4011#1:25354\n13537#1,2:25355\n4012#1,2:25357\n13539#1:25359\n4014#1:25360\n4025#1:25361\n13547#1,2:25362\n4026#1,2:25364\n13549#1:25366\n4028#1:25367\n4039#1:25368\n13557#1,2:25369\n4040#1,2:25371\n13559#1:25373\n4042#1:25374\n4053#1:25375\n13567#1,2:25376\n4054#1,2:25378\n13569#1:25380\n4056#1:25381\n4067#1:25382\n13577#1,2:25383\n4068#1,2:25385\n13579#1:25387\n4070#1:25388\n4081#1:25389\n13587#1,2:25390\n4082#1,2:25392\n13589#1:25394\n4084#1:25395\n4095#1:25396\n13597#1,2:25397\n4096#1,2:25399\n13599#1:25401\n4098#1:25402\n4109#1:25403\n13607#1,2:25404\n4110#1,2:25406\n13609#1:25408\n4112#1:25409\n4123#1:25410\n13617#1,2:25411\n4124#1,2:25413\n13619#1:25415\n4126#1:25416\n13537#1,3:25417\n13547#1,3:25420\n13557#1,3:25423\n13567#1,3:25426\n13577#1,3:25429\n13587#1,3:25432\n13597#1,3:25435\n13607#1,3:25438\n13617#1,3:25441\n4144#1,2:25444\n4254#1,2:25446\n4264#1,2:25448\n4274#1,2:25450\n4284#1,2:25452\n4294#1,2:25454\n4304#1,2:25456\n4314#1,2:25458\n4324#1,2:25460\n4334#1,2:25462\n9251#1,4:25464\n9266#1,4:25468\n9281#1,4:25472\n9296#1,4:25476\n9311#1,4:25480\n9326#1,4:25484\n9341#1,4:25488\n9356#1,4:25492\n9371#1,4:25496\n8964#1,4:25500\n8980#1,4:25504\n8996#1,4:25508\n9012#1,4:25512\n9028#1,4:25516\n9044#1,4:25520\n9060#1,4:25524\n9076#1,4:25528\n9092#1,4:25532\n9108#1,4:25536\n9124#1,4:25540\n9140#1,4:25544\n9156#1,4:25548\n9172#1,4:25552\n9188#1,4:25556\n9204#1,4:25560\n9220#1,4:25564\n9236#1,4:25568\n9539#1,4:25572\n10557#1,5:25576\n10568#1,5:25581\n10579#1,5:25586\n10590#1,5:25591\n10601#1,5:25596\n10612#1,5:25601\n10623#1,5:25606\n10634#1,5:25611\n10645#1,5:25616\n10660#1,5:25621\n10901#1,3:25626\n10904#1,3:25636\n10918#1,3:25639\n10921#1,3:25649\n10935#1,3:25652\n10938#1,3:25662\n10952#1,3:25665\n10955#1,3:25675\n10969#1,3:25678\n10972#1,3:25688\n10986#1,3:25691\n10989#1,3:25701\n11003#1,3:25704\n11006#1,3:25714\n11020#1,3:25717\n11023#1,3:25727\n11037#1,3:25730\n11040#1,3:25740\n11055#1,3:25743\n11058#1,3:25753\n11073#1,3:25756\n11076#1,3:25766\n11091#1,3:25769\n11094#1,3:25779\n11109#1,3:25782\n11112#1,3:25792\n11127#1,3:25795\n11130#1,3:25805\n11145#1,3:25808\n11148#1,3:25818\n11163#1,3:25821\n11166#1,3:25831\n11181#1,3:25834\n11184#1,3:25844\n11199#1,3:25847\n11202#1,3:25857\n11563#1,3:25986\n11573#1,3:25989\n11583#1,3:25992\n11593#1,3:25995\n11603#1,3:25998\n11613#1,3:26001\n11623#1,3:26004\n11633#1,3:26007\n11643#1,3:26010\n11429#1,4:26013\n11442#1,4:26017\n11455#1,4:26021\n11468#1,4:26025\n11481#1,4:26029\n11494#1,4:26033\n11507#1,4:26037\n11520#1,4:26041\n11533#1,4:26045\n11418#1:26049\n13537#1,2:26050\n13539#1:26053\n11419#1:26054\n13537#1,3:26055\n11554#1:26058\n13472#1:26059\n13473#1:26061\n11555#1:26062\n13472#1,2:26063\n13537#1,3:26065\n13547#1,3:26068\n13557#1,3:26071\n13567#1,3:26074\n13577#1,3:26077\n13587#1,3:26080\n13597#1,3:26083\n13607#1,3:26086\n13617#1,3:26089\n21540#1,2:26092\n21542#1,6:26095\n21756#1,2:26101\n21758#1,6:26104\n23879#1,6:26110\n23895#1,6:26116\n23911#1,6:26122\n23927#1,6:26128\n23943#1,6:26134\n23959#1,6:26140\n23975#1,6:26146\n23991#1,6:26152\n24007#1,6:26158\n24113#1,8:26164\n24131#1,8:26172\n24149#1,8:26180\n24167#1,8:26188\n24185#1,8:26196\n24203#1,8:26204\n24221#1,8:26212\n24239#1,8:26220\n24257#1,8:26228\n24355#1,6:26236\n24371#1,6:26242\n24387#1,6:26248\n24403#1,6:26254\n24419#1,6:26260\n24435#1,6:26266\n24451#1,6:26272\n24467#1,6:26278\n1#2:25335\n1#2:26052\n1#2:26060\n1#2:26094\n1#2:26103\n382#3,7:25629\n382#3,7:25642\n382#3,7:25655\n382#3,7:25668\n382#3,7:25681\n382#3,7:25694\n382#3,7:25707\n382#3,7:25720\n382#3,7:25733\n382#3,7:25746\n382#3,7:25759\n382#3,7:25772\n382#3,7:25785\n382#3,7:25798\n382#3,7:25811\n382#3,7:25824\n382#3,7:25837\n382#3,7:25850\n382#3,7:25860\n382#3,7:25867\n382#3,7:25874\n382#3,7:25881\n382#3,7:25888\n382#3,7:25895\n382#3,7:25902\n382#3,7:25909\n382#3,7:25916\n382#3,7:25923\n382#3,7:25930\n382#3,7:25937\n382#3,7:25944\n382#3,7:25951\n382#3,7:25958\n382#3,7:25965\n382#3,7:25972\n382#3,7:25979\n*S KotlinDebug\n*F\n+ 1 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n557#1:25268,2\n566#1:25270,2\n860#1:25272,2\n870#1:25274,2\n880#1:25276,2\n890#1:25278,2\n900#1:25280,2\n910#1:25282,2\n920#1:25284,2\n930#1:25286,2\n940#1:25288,2\n950#1:25290,5\n960#1:25295,5\n970#1:25300,5\n980#1:25305,5\n990#1:25310,5\n1000#1:25315,5\n1010#1:25320,5\n1020#1:25325,5\n1030#1:25330,5\n3829#1:25336,2\n3838#1:25338,2\n3847#1:25340,2\n3856#1:25342,2\n3865#1:25344,2\n3874#1:25346,2\n3883#1:25348,2\n3892#1:25350,2\n3901#1:25352,2\n3912#1:25354\n3912#1:25355,2\n3912#1:25357,2\n3912#1:25359\n3912#1:25360\n3923#1:25361\n3923#1:25362,2\n3923#1:25364,2\n3923#1:25366\n3923#1:25367\n3934#1:25368\n3934#1:25369,2\n3934#1:25371,2\n3934#1:25373\n3934#1:25374\n3945#1:25375\n3945#1:25376,2\n3945#1:25378,2\n3945#1:25380\n3945#1:25381\n3956#1:25382\n3956#1:25383,2\n3956#1:25385,2\n3956#1:25387\n3956#1:25388\n3967#1:25389\n3967#1:25390,2\n3967#1:25392,2\n3967#1:25394\n3967#1:25395\n3978#1:25396\n3978#1:25397,2\n3978#1:25399,2\n3978#1:25401\n3978#1:25402\n3989#1:25403\n3989#1:25404,2\n3989#1:25406,2\n3989#1:25408\n3989#1:25409\n4000#1:25410\n4000#1:25411,2\n4000#1:25413,2\n4000#1:25415\n4000#1:25416\n4011#1:25417,3\n4025#1:25420,3\n4039#1:25423,3\n4053#1:25426,3\n4067#1:25429,3\n4081#1:25432,3\n4095#1:25435,3\n4109#1:25438,3\n4123#1:25441,3\n4135#1:25444,2\n4154#1:25446,2\n4163#1:25448,2\n4172#1:25450,2\n4181#1:25452,2\n4190#1:25454,2\n4199#1:25456,2\n4208#1:25458,2\n4217#1:25460,2\n4226#1:25462,2\n8570#1:25464,4\n8585#1:25468,4\n8600#1:25472,4\n8615#1:25476,4\n8630#1:25480,4\n8645#1:25484,4\n8660#1:25488,4\n8675#1:25492,4\n8690#1:25496,4\n8705#1:25500,4\n8720#1:25504,4\n8735#1:25508,4\n8750#1:25512,4\n8765#1:25516,4\n8780#1:25520,4\n8795#1:25524,4\n8810#1:25528,4\n8825#1:25532,4\n8839#1:25536,4\n8853#1:25540,4\n8867#1:25544,4\n8881#1:25548,4\n8895#1:25552,4\n8909#1:25556,4\n8923#1:25560,4\n8937#1:25564,4\n8951#1:25568,4\n9390#1:25572,4\n10135#1:25576,5\n10144#1:25581,5\n10153#1:25586,5\n10162#1:25591,5\n10171#1:25596,5\n10180#1:25601,5\n10189#1:25606,5\n10198#1:25611,5\n10207#1:25616,5\n10220#1:25621,5\n10676#1:25626,3\n10676#1:25636,3\n10688#1:25639,3\n10688#1:25649,3\n10700#1:25652,3\n10700#1:25662,3\n10712#1:25665,3\n10712#1:25675,3\n10724#1:25678,3\n10724#1:25688,3\n10736#1:25691,3\n10736#1:25701,3\n10748#1:25704,3\n10748#1:25714,3\n10760#1:25717,3\n10760#1:25727,3\n10772#1:25730,3\n10772#1:25740,3\n10785#1:25743,3\n10785#1:25753,3\n10798#1:25756,3\n10798#1:25766,3\n10811#1:25769,3\n10811#1:25779,3\n10824#1:25782,3\n10824#1:25792,3\n10837#1:25795,3\n10837#1:25805,3\n10850#1:25808,3\n10850#1:25818,3\n10863#1:25821,3\n10863#1:25831,3\n10876#1:25834,3\n10876#1:25844,3\n10889#1:25847,3\n10889#1:25857,3\n11228#1:25986,3\n11238#1:25989,3\n11248#1:25992,3\n11258#1:25995,3\n11268#1:25998,3\n11278#1:26001,3\n11288#1:26004,3\n11298#1:26007,3\n11308#1:26010,3\n11318#1:26013,4\n11328#1:26017,4\n11338#1:26021,4\n11348#1:26025,4\n11358#1:26029,4\n11368#1:26033,4\n11378#1:26037,4\n11388#1:26041,4\n11398#1:26045,4\n11408#1:26049\n11408#1:26050,2\n11408#1:26053\n11408#1:26054\n11418#1:26055,3\n11546#1:26058\n11546#1:26059\n11546#1:26061\n11546#1:26062\n11554#1:26063,2\n19826#1:26065,3\n19838#1:26068,3\n19850#1:26071,3\n19862#1:26074,3\n19874#1:26077,3\n19886#1:26080,3\n19898#1:26083,3\n19910#1:26086,3\n19922#1:26089,3\n22370#1:26092,2\n22370#1:26095,6\n22523#1:26101,2\n22523#1:26104,6\n23788#1:26110,6\n23798#1:26116,6\n23808#1:26122,6\n23818#1:26128,6\n23828#1:26134,6\n23838#1:26140,6\n23848#1:26146,6\n23858#1:26152,6\n23868#1:26158,6\n24022#1:26164,8\n24032#1:26172,8\n24042#1:26180,8\n24052#1:26188,8\n24062#1:26196,8\n24072#1:26204,8\n24082#1:26212,8\n24092#1:26220,8\n24102#1:26228,8\n24274#1:26236,6\n24284#1:26242,6\n24294#1:26248,6\n24304#1:26254,6\n24314#1:26260,6\n24324#1:26266,6\n24334#1:26272,6\n24344#1:26278,6\n11408#1:26052\n11546#1:26060\n22370#1:26094\n22523#1:26103\n10676#1:25629,7\n10688#1:25642,7\n10700#1:25655,7\n10712#1:25668,7\n10724#1:25681,7\n10736#1:25694,7\n10748#1:25707,7\n10760#1:25720,7\n10772#1:25733,7\n10785#1:25746,7\n10798#1:25759,7\n10811#1:25772,7\n10824#1:25785,7\n10837#1:25798,7\n10850#1:25811,7\n10863#1:25824,7\n10876#1:25837,7\n10889#1:25850,7\n10903#1:25860,7\n10920#1:25867,7\n10937#1:25874,7\n10954#1:25881,7\n10971#1:25888,7\n10988#1:25895,7\n11005#1:25902,7\n11022#1:25909,7\n11039#1:25916,7\n11057#1:25923,7\n11075#1:25930,7\n11093#1:25937,7\n11111#1:25944,7\n11129#1:25951,7\n11147#1:25958,7\n11165#1:25965,7\n11183#1:25972,7\n11201#1:25979,7\n*E\n"})
/* renamed from: kotlin.collections.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35340a0 extends C35407q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n24810#2:71\n*E\n"})
    /* renamed from: kotlin.collections.a0$a */
    public static final class a<T> implements Iterable<T>, InterfaceC39452a {

        /* renamed from: a */
        public final /* synthetic */ Object[] f133371a;

        public a(Object[] objArr) {
            this.f133371a = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C35648h.m144289a(this.f133371a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n24818#2:71\n*E\n"})
    /* renamed from: kotlin.collections.a0$b */
    public static final class b implements Iterable<Byte>, InterfaceC39452a {

        /* renamed from: a */
        public final /* synthetic */ byte[] f133372a;

        public b(byte[] bArr) {
            this.f133372a = bArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Byte> iterator() {
            return C35650i.m144293b(this.f133372a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n24826#2:71\n*E\n"})
    /* renamed from: kotlin.collections.a0$c */
    public static final class c implements Iterable<Short>, InterfaceC39452a {

        /* renamed from: a */
        public final /* synthetic */ short[] f133373a;

        public c(short[] sArr) {
            this.f133373a = sArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Short> iterator() {
            return C35650i.m144299h(this.f133373a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n24834#2:71\n*E\n"})
    /* renamed from: kotlin.collections.a0$d */
    public static final class d implements Iterable<Integer>, InterfaceC39452a {

        /* renamed from: a */
        public final /* synthetic */ int[] f133374a;

        public d(int[] iArr) {
            this.f133374a = iArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Integer> iterator() {
            return C35650i.m144297f(this.f133374a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n24842#2:71\n*E\n"})
    /* renamed from: kotlin.collections.a0$e */
    public static final class e implements Iterable<Long>, InterfaceC39452a {

        /* renamed from: a */
        public final /* synthetic */ long[] f133375a;

        public e(long[] jArr) {
            this.f133375a = jArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Long> iterator() {
            return C35650i.m144298g(this.f133375a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n24850#2:71\n*E\n"})
    /* renamed from: kotlin.collections.a0$f */
    public static final class f implements Iterable<Float>, InterfaceC39452a {

        /* renamed from: a */
        public final /* synthetic */ float[] f133376a;

        public f(float[] fArr) {
            this.f133376a = fArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Float> iterator() {
            return C35650i.m144296e(this.f133376a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n24858#2:71\n*E\n"})
    /* renamed from: kotlin.collections.a0$g */
    public static final class g implements Iterable<Double>, InterfaceC39452a {

        /* renamed from: a */
        public final /* synthetic */ double[] f133377a;

        public g(double[] dArr) {
            this.f133377a = dArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Double> iterator() {
            return C35650i.m144295d(this.f133377a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n24866#2:71\n*E\n"})
    /* renamed from: kotlin.collections.a0$h */
    public static final class h implements Iterable<Boolean>, InterfaceC39452a {

        /* renamed from: a */
        public final /* synthetic */ boolean[] f133378a;

        public h(boolean[] zArr) {
            this.f133378a = zArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Boolean> iterator() {
            return C35650i.m144292a(this.f133378a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n24874#2:71\n*E\n"})
    /* renamed from: kotlin.collections.a0$i */
    public static final class i implements Iterable<Character>, InterfaceC39452a {

        /* renamed from: a */
        public final /* synthetic */ char[] f133379a;

        public i(char[] cArr) {
            this.f133379a = cArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Character> iterator() {
            return C35650i.m144294c(this.f133379a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,731:1\n24884#2:732\n*E\n"})
    /* renamed from: kotlin.collections.a0$j */
    public static final class j<T> implements InterfaceC36625m<T> {

        /* renamed from: a */
        public final /* synthetic */ Object[] f133380a;

        public j(Object[] objArr) {
            this.f133380a = objArr;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<T> iterator() {
            return C35648h.m144289a(this.f133380a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,731:1\n24894#2:732\n*E\n"})
    /* renamed from: kotlin.collections.a0$k */
    public static final class k implements InterfaceC36625m<Byte> {

        /* renamed from: a */
        public final /* synthetic */ byte[] f133381a;

        public k(byte[] bArr) {
            this.f133381a = bArr;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<Byte> iterator() {
            return C35650i.m144293b(this.f133381a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,731:1\n24904#2:732\n*E\n"})
    /* renamed from: kotlin.collections.a0$l */
    public static final class l implements InterfaceC36625m<Short> {

        /* renamed from: a */
        public final /* synthetic */ short[] f133382a;

        public l(short[] sArr) {
            this.f133382a = sArr;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<Short> iterator() {
            return C35650i.m144299h(this.f133382a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,731:1\n24914#2:732\n*E\n"})
    /* renamed from: kotlin.collections.a0$m */
    public static final class m implements InterfaceC36625m<Integer> {

        /* renamed from: a */
        public final /* synthetic */ int[] f133383a;

        public m(int[] iArr) {
            this.f133383a = iArr;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<Integer> iterator() {
            return C35650i.m144297f(this.f133383a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,731:1\n24924#2:732\n*E\n"})
    /* renamed from: kotlin.collections.a0$n */
    public static final class n implements InterfaceC36625m<Long> {

        /* renamed from: a */
        public final /* synthetic */ long[] f133384a;

        public n(long[] jArr) {
            this.f133384a = jArr;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<Long> iterator() {
            return C35650i.m144298g(this.f133384a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,731:1\n24934#2:732\n*E\n"})
    /* renamed from: kotlin.collections.a0$o */
    public static final class o implements InterfaceC36625m<Float> {

        /* renamed from: a */
        public final /* synthetic */ float[] f133385a;

        public o(float[] fArr) {
            this.f133385a = fArr;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<Float> iterator() {
            return C35650i.m144296e(this.f133385a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,731:1\n24944#2:732\n*E\n"})
    /* renamed from: kotlin.collections.a0$p */
    public static final class p implements InterfaceC36625m<Double> {

        /* renamed from: a */
        public final /* synthetic */ double[] f133386a;

        public p(double[] dArr) {
            this.f133386a = dArr;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<Double> iterator() {
            return C35650i.m144295d(this.f133386a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,731:1\n24954#2:732\n*E\n"})
    /* renamed from: kotlin.collections.a0$q */
    public static final class q implements InterfaceC36625m<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean[] f133387a;

        public q(boolean[] zArr) {
            this.f133387a = zArr;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<Boolean> iterator() {
            return C35650i.m144292a(this.f133387a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,731:1\n24964#2:732\n*E\n"})
    /* renamed from: kotlin.collections.a0$r */
    public static final class r implements InterfaceC36625m<Character> {

        /* renamed from: a */
        public final /* synthetic */ char[] f133388a;

        public r(char[] cArr) {
            this.f133388a = cArr;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<Character> iterator() {
            return C35650i.m144294c(this.f133388a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, K] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\n_Arrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt$groupingBy$1\n*L\n1#1,25267:1\n*E\n"})
    /* renamed from: kotlin.collections.a0$s */
    public static final class s<K, T> implements InterfaceC35423v0<T, K> {

        /* renamed from: a */
        public final /* synthetic */ T[] f133389a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39210l<T, K> f133390b;

        /* JADX WARN: Multi-variable type inference failed */
        public s(T[] tArr, InterfaceC39210l<? super T, ? extends K> interfaceC39210l) {
            this.f133389a = tArr;
            this.f133390b = interfaceC39210l;
        }

        @Override // kotlin.collections.InterfaceC35423v0
        /* renamed from: a */
        public K mo142410a(T t11) {
            return this.f133390b.invoke(t11);
        }

        @Override // kotlin.collections.InterfaceC35423v0
        /* renamed from: b */
        public Iterator<T> mo142411b() {
            return C35648h.m144289a(this.f133389a);
        }
    }

    /* renamed from: A5 */
    public static boolean m140743A5(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return !(sArr.length == 0);
    }

    @NotNull
    /* renamed from: A6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m140744A6(@NotNull char[] cArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Character, ? extends V> valueTransform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (char c11 : cArr) {
            destination.put(keySelector.invoke(Character.valueOf(c11)), valueTransform.invoke(Character.valueOf(c11)));
        }
        return destination;
    }

    @InterfaceC38925j(name = "averageOfLong")
    /* renamed from: A7 */
    public static final double m140745A7(@NotNull Long[] lArr) {
        C35645f0.m144276p(lArr, "<this>");
        double dLongValue = 0.0d;
        int i11 = 0;
        for (Long l11 : lArr) {
            dLongValue += l11.longValue();
            i11++;
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dLongValue / i11;
    }

    /* renamed from: A8 */
    public static boolean m140746A8(@NotNull long[] jArr, long j11) {
        C35645f0.m144276p(jArr, "<this>");
        return m141298Rf(jArr, j11) >= 0;
    }

    @NotNull
    /* renamed from: A9 */
    public static final List<Float> m140747A9(@NotNull float[] fArr, int i11) {
        C35645f0.m144276p(fArr, "<this>");
        if (i11 >= 0) {
            return m141028Ix(fArr, C41577u.m168385u(fArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: AA */
    public static final <R, V> List<V> m140748AA(@NotNull int[] iArr, @NotNull Iterable<? extends R> other, @NotNull InterfaceC39214p<? super Integer, ? super R, ? extends V> transform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int length = iArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(transform.invoke(Integer.valueOf(iArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Aa */
    public static final List<Character> m140749Aa(@NotNull char[] cArr, @NotNull InterfaceC39214p<? super Integer, ? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = cArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            char c11 = cArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Character.valueOf(c11)).booleanValue()) {
                arrayList.add(Character.valueOf(c11));
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: Ab */
    public static final Float m140750Ab(float[] fArr, InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (float f11 : fArr) {
            if (predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                return Float.valueOf(f11);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: Ac */
    public static final <R> List<R> m140751Ac(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (byte b11 : bArr) {
            C35396m0.m142729s0(arrayList, transform.invoke(Byte.valueOf(b11)));
        }
        return arrayList;
    }

    /* renamed from: Ad */
    public static final <R> R m140752Ad(@NotNull float[] fArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super Float, ? extends R> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int length = fArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, Float.valueOf(fArr[i11]));
            i11++;
            i12++;
        }
        return r11;
    }

    /* renamed from: Ae */
    public static final int m140753Ae(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return cArr.length - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: Af */
    public static final <K, V, M extends Map<? super K, List<V>>> M m140754Af(@NotNull float[] fArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Float, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Float, ? extends V> valueTransform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (float f11 : fArr) {
            K kInvoke = keySelector.invoke(Float.valueOf(f11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(Float.valueOf(f11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Ag */
    public static final boolean m140755Ag(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return iArr.length == 0;
    }

    /* renamed from: Ah */
    public static final char m140756Ah(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length != 0) {
            return cArr[m140753Ae(cArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @NotNull
    /* renamed from: Ai */
    public static final <R> List<R> m140757Ai(@NotNull byte[] bArr, @NotNull InterfaceC39214p<? super Integer, ? super Byte, ? extends R> transform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(bArr.length);
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), Byte.valueOf(bArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Aj */
    public static final double m140758Aj(float[] fArr, InterfaceC39210l<? super Float, Double> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Float.valueOf(fArr[0])).doubleValue();
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Float.valueOf(fArr[i11])).doubleValue());
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Ak */
    public static final <R> R m140759Ak(char[] cArr, Comparator<? super R> comparator, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Character.valueOf(cArr[0]));
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                Object obj2 = (R) selector.invoke(Character.valueOf(cArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow")
    /* renamed from: Al */
    public static final <T> T m140760Al(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t11 = tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                T t12 = tArr[i11];
                if (comparator.compare(t11, t12) < 0) {
                    t11 = t12;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Am */
    public static final <R extends Comparable<? super R>> R m140761Am(int[] iArr, InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Integer.valueOf(iArr[0]));
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                R rInvoke2 = selector.invoke(Integer.valueOf(iArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: An */
    public static final char m140762An(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        char c11 = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                char c12 = cArr[i11];
                if (C35645f0.m144280t(c11, c12) > 0) {
                    c11 = c12;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return c11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Ao */
    public static final <T> T[] m140763Ao(T[] tArr, InterfaceC39210l<? super T, C35487h2> action) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (T t11 : tArr) {
            action.invoke(t11);
        }
        return tArr;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Ap */
    public static final Long m140764Ap(@NotNull long[] jArr, @NotNull Random random) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (jArr.length == 0) {
            return null;
        }
        return Long.valueOf(jArr[random.nextInt(jArr.length)]);
    }

    /* renamed from: Aq */
    public static final double m140765Aq(@NotNull double[] dArr, @NotNull InterfaceC39215q<? super Integer, ? super Double, ? super Double, Double> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140785Be = m140785Be(dArr);
        if (iM140785Be < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        double dDoubleValue = dArr[iM140785Be];
        for (int i11 = iM140785Be - 1; i11 >= 0; i11--) {
            dDoubleValue = operation.invoke(Integer.valueOf(i11), Double.valueOf(dArr[i11]), Double.valueOf(dDoubleValue)).doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: Ar */
    public static final List<Boolean> m140766Ar(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        if (zArr.length == 0) {
            return C35381h0.m142535J();
        }
        List<Boolean> listM141803gz = m141803gz(zArr);
        C35402o0.m142811t1(listM141803gz);
        return listM141803gz;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: As */
    public static final <T, R> List<R> m140767As(@NotNull T[] tArr, R r11, @NotNull InterfaceC39214p<? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (tArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r11);
        for (AbstractC0000a.a aVar : tArr) {
            r11 = operation.invoke(r11, aVar);
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: At */
    public static final Byte m140768At(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Byte bValueOf = null;
        boolean z11 = false;
        for (byte b11 : bArr) {
            if (predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                if (z11) {
                    return null;
                }
                bValueOf = Byte.valueOf(b11);
                z11 = true;
            }
        }
        if (z11) {
            return bValueOf;
        }
        return null;
    }

    /* renamed from: Au */
    public static final <T, R extends Comparable<? super R>> void m140769Au(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length > 1) {
            C35407q.m143016h4(tArr, new C3132g.c(selector));
        }
    }

    @NotNull
    /* renamed from: Av */
    public static final <R extends Comparable<? super R>> List<Character> m140770Av(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141314Rv(cArr, new C3132g.c(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: Aw */
    public static final double m140771Aw(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Double> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (float f11 : fArr) {
            dDoubleValue += selector.invoke(Float.valueOf(f11)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: Ax */
    public static final long m140772Ax(int[] iArr, InterfaceC39210l<? super Integer, C36760x1> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        for (int i11 : iArr) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(Integer.valueOf(i11)).m150980q0());
        }
        return jM150955j;
    }

    @NotNull
    /* renamed from: Ay */
    public static final <C extends Collection<? super Short>> C m140773Ay(@NotNull short[] sArr, @NotNull C destination) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (short s11 : sArr) {
            destination.add(Short.valueOf(s11));
        }
        return destination;
    }

    @NotNull
    /* renamed from: Az */
    public static final Set<Byte> m140774Az(@NotNull byte[] bArr, @NotNull Iterable<Byte> other) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Byte> setM141835hz = m141835hz(bArr);
        C35396m0.m142729s0(setM141835hz, other);
        return setM141835hz;
    }

    /* renamed from: B5 */
    public static final boolean m140775B5(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (short s11 : sArr) {
            if (predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: B6 */
    public static final <K, M extends Map<? super K, ? super Double>> M m140776B6(@NotNull double[] dArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Double, ? extends K> keySelector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (double d11 : dArr) {
            destination.put(keySelector.invoke(Double.valueOf(d11)), Double.valueOf(d11));
        }
        return destination;
    }

    @InterfaceC38925j(name = "averageOfShort")
    /* renamed from: B7 */
    public static final double m140777B7(@NotNull Short[] shArr) {
        C35645f0.m144276p(shArr, "<this>");
        double dShortValue = 0.0d;
        int i11 = 0;
        for (Short sh2 : shArr) {
            dShortValue += sh2.shortValue();
            i11++;
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dShortValue / i11;
    }

    /* renamed from: B8 */
    public static <T> boolean m140778B8(@NotNull T[] tArr, T t11) {
        C35645f0.m144276p(tArr, "<this>");
        return m141330Sf(tArr, t11) >= 0;
    }

    @NotNull
    /* renamed from: B9 */
    public static final List<Integer> m140779B9(@NotNull int[] iArr, int i11) {
        C35645f0.m144276p(iArr, "<this>");
        if (i11 >= 0) {
            return m141060Jx(iArr, C41577u.m168385u(iArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: BA */
    public static final List<Pair<Integer, Integer>> m140780BA(@NotNull int[] iArr, @NotNull int[] other) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(iArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(Integer.valueOf(iArr[i11]), Integer.valueOf(other[i11])));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ba */
    public static final List<Double> m140781Ba(@NotNull double[] dArr, @NotNull InterfaceC39214p<? super Integer, ? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = dArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            double d11 = dArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Double.valueOf(d11)).booleanValue()) {
                arrayList.add(Double.valueOf(d11));
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: Bb */
    public static final Integer m140782Bb(int[] iArr, InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 : iArr) {
            if (predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                return Integer.valueOf(i11);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: Bc */
    public static final <R> List<R> m140783Bc(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (char c11 : cArr) {
            C35396m0.m142729s0(arrayList, transform.invoke(Character.valueOf(c11)));
        }
        return arrayList;
    }

    /* renamed from: Bd */
    public static final <R> R m140784Bd(@NotNull int[] iArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super Integer, ? extends R> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, Integer.valueOf(iArr[i11]));
            i11++;
            i12++;
        }
        return r11;
    }

    /* renamed from: Be */
    public static final int m140785Be(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return dArr.length - 1;
    }

    @NotNull
    /* renamed from: Bf */
    public static final <K, M extends Map<? super K, List<Integer>>> M m140786Bf(@NotNull int[] iArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Integer, ? extends K> keySelector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (int i11 : iArr) {
            K kInvoke = keySelector.invoke(Integer.valueOf(i11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Integer.valueOf(i11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Bg */
    public static final boolean m140787Bg(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return jArr.length == 0;
    }

    /* renamed from: Bh */
    public static final char m140788Bh(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                char c11 = cArr[length];
                if (!predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    length = i11;
                } else {
                    return c11;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: Bi */
    public static final <R> List<R> m140789Bi(@NotNull char[] cArr, @NotNull InterfaceC39214p<? super Integer, ? super Character, ? extends R> transform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(cArr.length);
        int length = cArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), Character.valueOf(cArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Bj */
    public static final double m140790Bj(int[] iArr, InterfaceC39210l<? super Integer, Double> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Integer.valueOf(iArr[0])).doubleValue();
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Integer.valueOf(iArr[i11])).doubleValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Bk */
    public static final <R> R m140791Bk(double[] dArr, Comparator<? super R> comparator, InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Double.valueOf(dArr[0]));
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                Object obj2 = (R) selector.invoke(Double.valueOf(dArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow")
    /* renamed from: Bl */
    public static final short m140792Bl(@NotNull short[] sArr, @NotNull Comparator<? super Short> comparator) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        short s11 = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short s12 = sArr[i11];
                if (comparator.compare(Short.valueOf(s11), Short.valueOf(s12)) < 0) {
                    s11 = s12;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Bm */
    public static final <R extends Comparable<? super R>> R m140793Bm(long[] jArr, InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Long.valueOf(jArr[0]));
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                R rInvoke2 = selector.invoke(Long.valueOf(jArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: Bn */
    public static final double m140794Bn(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dMin = dArr[0];
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                dMin = Math.min(dMin, dArr[i11]);
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return dMin;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Bo */
    public static final short[] m140795Bo(short[] sArr, InterfaceC39210l<? super Short, C35487h2> action) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (short s11 : sArr) {
            action.invoke(Short.valueOf(s11));
        }
        return sArr;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Bp */
    public static final <T> T m140796Bp(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return (T) m140828Cp(tArr, Random.Default);
    }

    /* renamed from: Bq */
    public static final float m140797Bq(@NotNull float[] fArr, @NotNull InterfaceC39215q<? super Integer, ? super Float, ? super Float, Float> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140817Ce = m140817Ce(fArr);
        if (iM140817Ce < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        float fFloatValue = fArr[iM140817Ce];
        for (int i11 = iM140817Ce - 1; i11 >= 0; i11--) {
            fFloatValue = operation.invoke(Integer.valueOf(i11), Float.valueOf(fArr[i11]), Float.valueOf(fFloatValue)).floatValue();
        }
        return fFloatValue;
    }

    @NotNull
    /* renamed from: Br */
    public static byte[] m140798Br(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length];
        int iM142388ze = m142388ze(bArr);
        if (iM142388ze >= 0) {
            int i11 = 0;
            while (true) {
                bArr2[iM142388ze - i11] = bArr[i11];
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return bArr2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Bs */
    public static final <R> List<R> m140799Bs(short[] sArr, R r11, InterfaceC39214p<? super R, ? super Short, ? extends R> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (sArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(sArr.length + 1);
        arrayList.add(r11);
        for (short s11 : sArr) {
            r11 = operation.invoke(r11, Short.valueOf(s11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: Bt */
    public static final Character m140800Bt(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length == 1) {
            return Character.valueOf(cArr[0]);
        }
        return null;
    }

    /* renamed from: Bu */
    public static final void m140801Bu(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length > 1) {
            C35407q.m142867G3(bArr);
            m141605ar(bArr);
        }
    }

    @NotNull
    /* renamed from: Bv */
    public static final <R extends Comparable<? super R>> List<Double> m140802Bv(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141346Sv(dArr, new C3132g.c(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: Bw */
    public static final double m140803Bw(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Double> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (int i11 : iArr) {
            dDoubleValue += selector.invoke(Integer.valueOf(i11)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: Bx */
    public static final long m140804Bx(long[] jArr, InterfaceC39210l<? super Long, C36760x1> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        for (long j11 : jArr) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(Long.valueOf(j11)).m150980q0());
        }
        return jM150955j;
    }

    @NotNull
    /* renamed from: By */
    public static final <C extends Collection<? super Boolean>> C m140805By(@NotNull boolean[] zArr, @NotNull C destination) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (boolean z11 : zArr) {
            destination.add(Boolean.valueOf(z11));
        }
        return destination;
    }

    @NotNull
    /* renamed from: Bz */
    public static final Set<Character> m140806Bz(@NotNull char[] cArr, @NotNull Iterable<Character> other) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Character> setM141865iz = m141865iz(cArr);
        C35396m0.m142729s0(setM141865iz, other);
        return setM141865iz;
    }

    /* renamed from: C5 */
    public static final boolean m140807C5(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return !(zArr.length == 0);
    }

    @NotNull
    /* renamed from: C6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m140808C6(@NotNull double[] dArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Double, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Double, ? extends V> valueTransform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (double d11 : dArr) {
            destination.put(keySelector.invoke(Double.valueOf(d11)), valueTransform.invoke(Double.valueOf(d11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: C7 */
    public static final byte m140809C7(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return bArr[0];
    }

    /* renamed from: C8 */
    public static boolean m140810C8(@NotNull short[] sArr, short s11) {
        C35645f0.m144276p(sArr, "<this>");
        return m141362Tf(sArr, s11) >= 0;
    }

    @NotNull
    /* renamed from: C9 */
    public static final List<Long> m140811C9(@NotNull long[] jArr, int i11) {
        C35645f0.m144276p(jArr, "<this>");
        if (i11 >= 0) {
            return m141092Kx(jArr, C41577u.m168385u(jArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: CA */
    public static final <V> List<V> m140812CA(@NotNull int[] iArr, @NotNull int[] other, @NotNull InterfaceC39214p<? super Integer, ? super Integer, ? extends V> transform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(iArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Integer.valueOf(iArr[i11]), Integer.valueOf(other[i11])));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ca */
    public static final List<Float> m140813Ca(@NotNull float[] fArr, @NotNull InterfaceC39214p<? super Integer, ? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = fArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            float f11 = fArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Float.valueOf(f11)).booleanValue()) {
                arrayList.add(Float.valueOf(f11));
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: Cb */
    public static final Long m140814Cb(long[] jArr, InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (long j11 : jArr) {
            if (predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                return Long.valueOf(j11);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: Cc */
    public static final <R> List<R> m140815Cc(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (double d11 : dArr) {
            C35396m0.m142729s0(arrayList, transform.invoke(Double.valueOf(d11)));
        }
        return arrayList;
    }

    /* renamed from: Cd */
    public static final <R> R m140816Cd(@NotNull long[] jArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super Long, ? extends R> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int length = jArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, Long.valueOf(jArr[i11]));
            i11++;
            i12++;
        }
        return r11;
    }

    /* renamed from: Ce */
    public static final int m140817Ce(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return fArr.length - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: Cf */
    public static final <K, V, M extends Map<? super K, List<V>>> M m140818Cf(@NotNull int[] iArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Integer, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Integer, ? extends V> valueTransform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (int i11 : iArr) {
            K kInvoke = keySelector.invoke(Integer.valueOf(i11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(Integer.valueOf(i11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Cg */
    public static final <T> boolean m140819Cg(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return tArr.length == 0;
    }

    /* renamed from: Ch */
    public static final double m140820Ch(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length != 0) {
            return dArr[m140785Be(dArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @NotNull
    /* renamed from: Ci */
    public static final <R> List<R> m140821Ci(@NotNull double[] dArr, @NotNull InterfaceC39214p<? super Integer, ? super Double, ? extends R> transform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(dArr.length);
        int length = dArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), Double.valueOf(dArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Cj */
    public static final double m140822Cj(long[] jArr, InterfaceC39210l<? super Long, Double> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Long.valueOf(jArr[0])).doubleValue();
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Long.valueOf(jArr[i11])).doubleValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Ck */
    public static final <R> R m140823Ck(float[] fArr, Comparator<? super R> comparator, InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Float.valueOf(fArr[0]));
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                Object obj2 = (R) selector.invoke(Float.valueOf(fArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow")
    /* renamed from: Cl */
    public static final boolean m140824Cl(@NotNull boolean[] zArr, @NotNull Comparator<? super Boolean> comparator) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        boolean z11 = zArr[0];
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                boolean z12 = zArr[i11];
                if (comparator.compare(Boolean.valueOf(z11), Boolean.valueOf(z12)) < 0) {
                    z11 = z12;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return z11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Cm */
    public static final <T, R extends Comparable<? super R>> R m140825Cm(T[] tArr, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(tArr[0]);
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                R rInvoke2 = selector.invoke(tArr[i11]);
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: Cn */
    public static final double m140826Cn(@NotNull Double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = dArr[0].doubleValue();
        int iM140913Fe = m140913Fe(dArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, dArr[i11].doubleValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Co */
    public static final boolean[] m140827Co(boolean[] zArr, InterfaceC39210l<? super Boolean, C35487h2> action) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (boolean z11 : zArr) {
            action.invoke(Boolean.valueOf(z11));
        }
        return zArr;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Cp */
    public static final <T> T m140828Cp(@NotNull T[] tArr, @NotNull Random random) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[random.nextInt(tArr.length)];
    }

    /* renamed from: Cq */
    public static final int m140829Cq(@NotNull int[] iArr, @NotNull InterfaceC39215q<? super Integer, ? super Integer, ? super Integer, Integer> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140849De = m140849De(iArr);
        if (iM140849De < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iIntValue = iArr[iM140849De];
        for (int i11 = iM140849De - 1; i11 >= 0; i11--) {
            iIntValue = operation.invoke(Integer.valueOf(i11), Integer.valueOf(iArr[i11]), Integer.valueOf(iIntValue)).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: Cr */
    public static final char[] m140830Cr(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length == 0) {
            return cArr;
        }
        char[] cArr2 = new char[cArr.length];
        int iM140753Ae = m140753Ae(cArr);
        if (iM140753Ae >= 0) {
            int i11 = 0;
            while (true) {
                cArr2[iM140753Ae - i11] = cArr[i11];
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return cArr2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Cs */
    public static final <R> List<R> m140831Cs(boolean[] zArr, R r11, InterfaceC39214p<? super R, ? super Boolean, ? extends R> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (zArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(zArr.length + 1);
        arrayList.add(r11);
        for (boolean z11 : zArr) {
            r11 = operation.invoke(r11, Boolean.valueOf(z11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: Ct */
    public static final Character m140832Ct(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Character chValueOf = null;
        boolean z11 = false;
        for (char c11 : cArr) {
            if (predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                if (z11) {
                    return null;
                }
                chValueOf = Character.valueOf(c11);
                z11 = true;
            }
        }
        if (z11) {
            return chValueOf;
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Cu */
    public static final void m140833Cu(@NotNull byte[] bArr, int i11, int i12) {
        C35645f0.m144276p(bArr, "<this>");
        C35407q.m142873H3(bArr, i11, i12);
        m141637br(bArr, i11, i12);
    }

    @NotNull
    /* renamed from: Cv */
    public static final <R extends Comparable<? super R>> List<Float> m140834Cv(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141378Tv(fArr, new C3132g.c(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: Cw */
    public static final double m140835Cw(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Double> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (long j11 : jArr) {
            dDoubleValue += selector.invoke(Long.valueOf(j11)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: Cx */
    public static final <T> long m140836Cx(T[] tArr, InterfaceC39210l<? super T, C36760x1> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        for (T t11 : tArr) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(t11).m150980q0());
        }
        return jM150955j;
    }

    @NotNull
    /* renamed from: Cy */
    public static final double[] m140837Cy(@NotNull Double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        int length = dArr.length;
        double[] dArr2 = new double[length];
        for (int i11 = 0; i11 < length; i11++) {
            dArr2[i11] = dArr[i11].doubleValue();
        }
        return dArr2;
    }

    @NotNull
    /* renamed from: Cz */
    public static final Set<Double> m140838Cz(@NotNull double[] dArr, @NotNull Iterable<Double> other) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Double> setM141897jz = m141897jz(dArr);
        C35396m0.m142729s0(setM141897jz, other);
        return setM141897jz;
    }

    /* renamed from: D5 */
    public static final boolean m140839D5(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (boolean z11 : zArr) {
            if (predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: D6 */
    public static final <K, M extends Map<? super K, ? super Float>> M m140840D6(@NotNull float[] fArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Float, ? extends K> keySelector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (float f11 : fArr) {
            destination.put(keySelector.invoke(Float.valueOf(f11)), Float.valueOf(f11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: D7 */
    public static final char m140841D7(char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return cArr[0];
    }

    /* renamed from: D8 */
    public static final boolean m140842D8(@NotNull boolean[] zArr, boolean z11) {
        C35645f0.m144276p(zArr, "<this>");
        return m141395Uf(zArr, z11) >= 0;
    }

    @NotNull
    /* renamed from: D9 */
    public static final <T> List<T> m140843D9(@NotNull T[] tArr, int i11) {
        C35645f0.m144276p(tArr, "<this>");
        if (i11 >= 0) {
            return m141124Lx(tArr, C41577u.m168385u(tArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: DA */
    public static final <R> List<Pair<Integer, R>> m140844DA(@NotNull int[] iArr, @NotNull R[] other) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(iArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            int i12 = iArr[i11];
            arrayList.add(C35632j1.m144207a(Integer.valueOf(i12), other[i11]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Da */
    public static final List<Integer> m140845Da(@NotNull int[] iArr, @NotNull InterfaceC39214p<? super Integer, ? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = iArr[i11];
            int i14 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Integer.valueOf(i13)).booleanValue()) {
                arrayList.add(Integer.valueOf(i13));
            }
            i11++;
            i12 = i14;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: Db */
    public static final <T> T m140846Db(T[] tArr, InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : tArr) {
            if (predicate.invoke(t11).booleanValue()) {
                return t11;
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: Dc */
    public static final <R> List<R> m140847Dc(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (float f11 : fArr) {
            C35396m0.m142729s0(arrayList, transform.invoke(Float.valueOf(f11)));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Dd */
    public static final <T, R> R m140848Dd(@NotNull T[] tArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int length = tArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            r11 = operation.invoke(Integer.valueOf(i12), r11, tArr[i11]);
            i11++;
            i12++;
        }
        return r11;
    }

    /* renamed from: De */
    public static int m140849De(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return iArr.length - 1;
    }

    @NotNull
    /* renamed from: Df */
    public static final <K, M extends Map<? super K, List<Long>>> M m140850Df(@NotNull long[] jArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Long, ? extends K> keySelector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (long j11 : jArr) {
            K kInvoke = keySelector.invoke(Long.valueOf(j11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Long.valueOf(j11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Dg */
    public static final boolean m140851Dg(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return sArr.length == 0;
    }

    /* renamed from: Dh */
    public static final double m140852Dh(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = dArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                double d11 = dArr[length];
                if (!predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    length = i11;
                } else {
                    return d11;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: Di */
    public static final <R> List<R> m140853Di(@NotNull float[] fArr, @NotNull InterfaceC39214p<? super Integer, ? super Float, ? extends R> transform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(fArr.length);
        int length = fArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), Float.valueOf(fArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Dj */
    public static final <T> double m140854Dj(T[] tArr, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(tArr[0]).doubleValue();
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(tArr[i11]).doubleValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Dk */
    public static final <R> R m140855Dk(int[] iArr, Comparator<? super R> comparator, InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Integer.valueOf(iArr[0]));
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                Object obj2 = (R) selector.invoke(Integer.valueOf(iArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Dl */
    public static final <R extends Comparable<? super R>> Boolean m140856Dl(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            return null;
        }
        boolean z11 = zArr[0];
        int iM140977He = m140977He(zArr);
        if (iM140977He == 0) {
            return Boolean.valueOf(z11);
        }
        R rInvoke = selector.invoke(Boolean.valueOf(z11));
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                boolean z12 = zArr[i11];
                R rInvoke2 = selector.invoke(Boolean.valueOf(z12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    z11 = z12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return Boolean.valueOf(z11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Dm */
    public static final <R extends Comparable<? super R>> R m140857Dm(short[] sArr, InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Short.valueOf(sArr[0]));
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                R rInvoke2 = selector.invoke(Short.valueOf(sArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: Dn */
    public static final float m140858Dn(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fMin = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                fMin = Math.min(fMin, fArr[i11]);
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return fMin;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Do */
    public static final byte[] m140859Do(byte[] bArr, InterfaceC39214p<? super Integer, ? super Byte, C35487h2> action) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Byte.valueOf(bArr[i11]));
            i11++;
            i12++;
        }
        return bArr;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Dp */
    public static final Short m140860Dp(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return m140892Ep(sArr, Random.Default);
    }

    /* renamed from: Dq */
    public static final long m140861Dq(@NotNull long[] jArr, @NotNull InterfaceC39215q<? super Integer, ? super Long, ? super Long, Long> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140881Ee = m140881Ee(jArr);
        if (iM140881Ee < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jLongValue = jArr[iM140881Ee];
        for (int i11 = iM140881Ee - 1; i11 >= 0; i11--) {
            jLongValue = operation.invoke(Integer.valueOf(i11), Long.valueOf(jArr[i11]), Long.valueOf(jLongValue)).longValue();
        }
        return jLongValue;
    }

    @NotNull
    /* renamed from: Dr */
    public static final double[] m140862Dr(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            return dArr;
        }
        double[] dArr2 = new double[dArr.length];
        int iM140785Be = m140785Be(dArr);
        if (iM140785Be >= 0) {
            int i11 = 0;
            while (true) {
                dArr2[iM140785Be - i11] = dArr[i11];
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return dArr2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Ds */
    public static final <R> List<R> m140863Ds(byte[] bArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Byte, ? extends R> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (bArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(bArr.length + 1);
        arrayList.add(r11);
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Byte.valueOf(bArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: Dt */
    public static final Double m140864Dt(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 1) {
            return Double.valueOf(dArr[0]);
        }
        return null;
    }

    /* renamed from: Du */
    public static final void m140865Du(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length > 1) {
            C35407q.m142879I3(cArr);
            m141668cr(cArr);
        }
    }

    @NotNull
    /* renamed from: Dv */
    public static final <R extends Comparable<? super R>> List<Integer> m140866Dv(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141411Uv(iArr, new C3132g.c(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: Dw */
    public static final <T> double m140867Dw(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (T t11 : tArr) {
            dDoubleValue += selector.invoke(t11).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: Dx */
    public static final long m140868Dx(short[] sArr, InterfaceC39210l<? super Short, C36760x1> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        for (short s11 : sArr) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(Short.valueOf(s11)).m150980q0());
        }
        return jM150955j;
    }

    @NotNull
    /* renamed from: Dy */
    public static final float[] m140869Dy(@NotNull Float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i11 = 0; i11 < length; i11++) {
            fArr2[i11] = fArr[i11].floatValue();
        }
        return fArr2;
    }

    @NotNull
    /* renamed from: Dz */
    public static final Set<Float> m140870Dz(@NotNull float[] fArr, @NotNull Iterable<Float> other) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Float> setM141929kz = m141929kz(fArr);
        C35396m0.m142729s0(setM141929kz, other);
        return setM141929kz;
    }

    @NotNull
    /* renamed from: E5 */
    public static final Iterable<Byte> m140871E5(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return bArr.length == 0 ? C35381h0.m142535J() : new b(bArr);
    }

    @NotNull
    /* renamed from: E6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m140872E6(@NotNull float[] fArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Float, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Float, ? extends V> valueTransform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (float f11 : fArr) {
            destination.put(keySelector.invoke(Float.valueOf(f11)), valueTransform.invoke(Float.valueOf(f11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: E7 */
    public static final double m140873E7(double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return dArr[0];
    }

    @InterfaceC35063f
    /* renamed from: E8 */
    public static final int m140874E8(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return bArr.length;
    }

    @NotNull
    /* renamed from: E9 */
    public static final List<Short> m140875E9(@NotNull short[] sArr, int i11) {
        C35645f0.m144276p(sArr, "<this>");
        if (i11 >= 0) {
            return m141156Mx(sArr, C41577u.m168385u(sArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: EA */
    public static final <R, V> List<V> m140876EA(@NotNull int[] iArr, @NotNull R[] other, @NotNull InterfaceC39214p<? super Integer, ? super R, ? extends V> transform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(iArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Integer.valueOf(iArr[i11]), other[i11]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ea */
    public static final List<Long> m140877Ea(@NotNull long[] jArr, @NotNull InterfaceC39214p<? super Integer, ? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = jArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            long j11 = jArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Long.valueOf(j11)).booleanValue()) {
                arrayList.add(Long.valueOf(j11));
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: Eb */
    public static final Short m140878Eb(short[] sArr, InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (short s11 : sArr) {
            if (predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                return Short.valueOf(s11);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: Ec */
    public static final <R> List<R> m140879Ec(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (int i11 : iArr) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i11)));
        }
        return arrayList;
    }

    /* renamed from: Ed */
    public static final <R> R m140880Ed(@NotNull short[] sArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super Short, ? extends R> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int length = sArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, Short.valueOf(sArr[i11]));
            i11++;
            i12++;
        }
        return r11;
    }

    /* renamed from: Ee */
    public static int m140881Ee(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return jArr.length - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: Ef */
    public static final <K, V, M extends Map<? super K, List<V>>> M m140882Ef(@NotNull long[] jArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Long, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Long, ? extends V> valueTransform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (long j11 : jArr) {
            K kInvoke = keySelector.invoke(Long.valueOf(j11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(Long.valueOf(j11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Eg */
    public static final boolean m140883Eg(boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return zArr.length == 0;
    }

    /* renamed from: Eh */
    public static final float m140884Eh(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length != 0) {
            return fArr[m140817Ce(fArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @NotNull
    /* renamed from: Ei */
    public static final <R> List<R> m140885Ei(@NotNull int[] iArr, @NotNull InterfaceC39214p<? super Integer, ? super Integer, ? extends R> transform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(iArr.length);
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), Integer.valueOf(iArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Ej */
    public static final double m140886Ej(short[] sArr, InterfaceC39210l<? super Short, Double> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Short.valueOf(sArr[0])).doubleValue();
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Short.valueOf(sArr[i11])).doubleValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Ek */
    public static final <R> R m140887Ek(long[] jArr, Comparator<? super R> comparator, InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Long.valueOf(jArr[0]));
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                Object obj2 = (R) selector.invoke(Long.valueOf(jArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: El */
    public static final <R extends Comparable<? super R>> Byte m140888El(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b11 = bArr[0];
        int iM142388ze = m142388ze(bArr);
        if (iM142388ze == 0) {
            return Byte.valueOf(b11);
        }
        R rInvoke = selector.invoke(Byte.valueOf(b11));
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte b12 = bArr[i11];
                R rInvoke2 = selector.invoke(Byte.valueOf(b12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    b11 = b12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Byte.valueOf(b11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Em */
    public static final <R extends Comparable<? super R>> R m140889Em(boolean[] zArr, InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Boolean.valueOf(zArr[0]));
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                R rInvoke2 = selector.invoke(Boolean.valueOf(zArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: En */
    public static final float m140890En(@NotNull Float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = fArr[0].floatValue();
        int iM140913Fe = m140913Fe(fArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, fArr[i11].floatValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Eo */
    public static final char[] m140891Eo(char[] cArr, InterfaceC39214p<? super Integer, ? super Character, C35487h2> action) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = cArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Character.valueOf(cArr[i11]));
            i11++;
            i12++;
        }
        return cArr;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Ep */
    public static final Short m140892Ep(@NotNull short[] sArr, @NotNull Random random) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (sArr.length == 0) {
            return null;
        }
        return Short.valueOf(sArr[random.nextInt(sArr.length)]);
    }

    /* renamed from: Eq */
    public static final <S, T extends S> S m140893Eq(@NotNull T[] tArr, @NotNull InterfaceC39215q<? super Integer, ? super T, ? super S, ? extends S> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140913Fe = m140913Fe(tArr);
        if (iM140913Fe < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        S sInvoke = (S) tArr[iM140913Fe];
        for (int i11 = iM140913Fe - 1; i11 >= 0; i11--) {
            sInvoke = operation.invoke(Integer.valueOf(i11), (Object) tArr[i11], sInvoke);
        }
        return sInvoke;
    }

    @NotNull
    /* renamed from: Er */
    public static final float[] m140894Er(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            return fArr;
        }
        float[] fArr2 = new float[fArr.length];
        int iM140817Ce = m140817Ce(fArr);
        if (iM140817Ce >= 0) {
            int i11 = 0;
            while (true) {
                fArr2[iM140817Ce - i11] = fArr[i11];
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return fArr2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Es */
    public static final <R> List<R> m140895Es(char[] cArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Character, ? extends R> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (cArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(cArr.length + 1);
        arrayList.add(r11);
        int length = cArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Character.valueOf(cArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: Et */
    public static final Double m140896Et(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Double dValueOf = null;
        boolean z11 = false;
        for (double d11 : dArr) {
            if (predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                if (z11) {
                    return null;
                }
                dValueOf = Double.valueOf(d11);
                z11 = true;
            }
        }
        if (z11) {
            return dValueOf;
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Eu */
    public static final void m140897Eu(@NotNull char[] cArr, int i11, int i12) {
        C35645f0.m144276p(cArr, "<this>");
        C35407q.m142885J3(cArr, i11, i12);
        m141699dr(cArr, i11, i12);
    }

    @NotNull
    /* renamed from: Ev */
    public static final <R extends Comparable<? super R>> List<Long> m140898Ev(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141444Vv(jArr, new C3132g.c(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: Ew */
    public static final double m140899Ew(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Double> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (short s11 : sArr) {
            dDoubleValue += selector.invoke(Short.valueOf(s11)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: Ex */
    public static final long m140900Ex(boolean[] zArr, InterfaceC39210l<? super Boolean, C36760x1> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        for (boolean z11 : zArr) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(Boolean.valueOf(z11)).m150980q0());
        }
        return jM150955j;
    }

    @NotNull
    /* renamed from: Ey */
    public static final HashSet<Byte> m140901Ey(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return (HashSet) m142216ty(bArr, new HashSet(C35388j1.m142584j(bArr.length)));
    }

    @NotNull
    /* renamed from: Ez */
    public static final Set<Integer> m140902Ez(@NotNull int[] iArr, @NotNull Iterable<Integer> other) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Integer> setM141961lz = m141961lz(iArr);
        C35396m0.m142729s0(setM141961lz, other);
        return setM141961lz;
    }

    @NotNull
    /* renamed from: F5 */
    public static final Iterable<Character> m140903F5(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return cArr.length == 0 ? C35381h0.m142535J() : new i(cArr);
    }

    @NotNull
    /* renamed from: F6 */
    public static final <K, M extends Map<? super K, ? super Integer>> M m140904F6(@NotNull int[] iArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Integer, ? extends K> keySelector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (int i11 : iArr) {
            destination.put(keySelector.invoke(Integer.valueOf(i11)), Integer.valueOf(i11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: F7 */
    public static final float m140905F7(float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return fArr[0];
    }

    /* renamed from: F8 */
    public static final int m140906F8(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (byte b11 : bArr) {
            if (predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @NotNull
    /* renamed from: F9 */
    public static final List<Boolean> m140907F9(@NotNull boolean[] zArr, int i11) {
        C35645f0.m144276p(zArr, "<this>");
        if (i11 >= 0) {
            return m141188Nx(zArr, C41577u.m168385u(zArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: FA */
    public static final <R> List<Pair<Long, R>> m140908FA(@NotNull long[] jArr, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(other, "other");
        int length = jArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(C35632j1.m144207a(Long.valueOf(jArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Fa */
    public static final <T> List<T> m140909Fa(@NotNull T[] tArr, @NotNull InterfaceC39214p<? super Integer, ? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            T t11 = tArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), t11).booleanValue()) {
                arrayList.add(t11);
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: Fb */
    public static final Boolean m140910Fb(boolean[] zArr, InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = zArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            boolean z11 = zArr[length];
            if (predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                return Boolean.valueOf(z11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @NotNull
    /* renamed from: Fc */
    public static final <R> List<R> m140911Fc(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (long j11 : jArr) {
            C35396m0.m142729s0(arrayList, transform.invoke(Long.valueOf(j11)));
        }
        return arrayList;
    }

    /* renamed from: Fd */
    public static final <R> R m140912Fd(@NotNull boolean[] zArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super Boolean, ? extends R> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int length = zArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, Boolean.valueOf(zArr[i11]));
            i11++;
            i12++;
        }
        return r11;
    }

    /* renamed from: Fe */
    public static <T> int m140913Fe(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return tArr.length - 1;
    }

    @NotNull
    /* renamed from: Ff */
    public static final <T, K, M extends Map<? super K, List<T>>> M m140914Ff(@NotNull T[] tArr, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (T t11 : tArr) {
            K kInvoke = keySelector.invoke(t11);
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(t11);
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Fg */
    public static final boolean m140915Fg(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return !(bArr.length == 0);
    }

    /* renamed from: Fh */
    public static final float m140916Fh(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = fArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                float f11 = fArr[length];
                if (!predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    length = i11;
                } else {
                    return f11;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: Fi */
    public static final <R> List<R> m140917Fi(@NotNull long[] jArr, @NotNull InterfaceC39214p<? super Integer, ? super Long, ? extends R> transform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(jArr.length);
        int length = jArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), Long.valueOf(jArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Fj */
    public static final double m140918Fj(boolean[] zArr, InterfaceC39210l<? super Boolean, Double> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Boolean.valueOf(zArr[0])).doubleValue();
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Boolean.valueOf(zArr[i11])).doubleValue());
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Fk */
    public static final <T, R> R m140919Fk(T[] tArr, Comparator<? super R> comparator, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(tArr[0]);
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                Object obj2 = (R) selector.invoke(tArr[i11]);
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Fl */
    public static final <R extends Comparable<? super R>> Character m140920Fl(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            return null;
        }
        char c11 = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        if (iM140753Ae == 0) {
            return Character.valueOf(c11);
        }
        R rInvoke = selector.invoke(Character.valueOf(c11));
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                char c12 = cArr[i11];
                R rInvoke2 = selector.invoke(Character.valueOf(c12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    c11 = c12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(c11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Fm */
    public static final Double m140921Fm(byte[] bArr, InterfaceC39210l<? super Byte, Double> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Byte.valueOf(bArr[0])).doubleValue();
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Byte.valueOf(bArr[i11])).doubleValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: Fn */
    public static final int m140922Fn(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i11 = iArr[0];
        int iM140849De = m140849De(iArr);
        int i12 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int i13 = iArr[i12];
                if (i11 > i13) {
                    i11 = i13;
                }
                if (i12 == iM140849De) {
                    break;
                }
                i12++;
            }
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Fo */
    public static final double[] m140923Fo(double[] dArr, InterfaceC39214p<? super Integer, ? super Double, C35487h2> action) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = dArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Double.valueOf(dArr[i11]));
            i11++;
            i12++;
        }
        return dArr;
    }

    /* renamed from: Fp */
    public static final byte m140924Fp(@NotNull byte[] bArr, @NotNull InterfaceC39214p<? super Byte, ? super Byte, Byte> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (bArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bByteValue = bArr[0];
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                bByteValue = operation.invoke(Byte.valueOf(bByteValue), Byte.valueOf(bArr[i11])).byteValue();
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return bByteValue;
    }

    /* renamed from: Fq */
    public static final short m140925Fq(@NotNull short[] sArr, @NotNull InterfaceC39215q<? super Integer, ? super Short, ? super Short, Short> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140945Ge = m140945Ge(sArr);
        if (iM140945Ge < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sShortValue = sArr[iM140945Ge];
        for (int i11 = iM140945Ge - 1; i11 >= 0; i11--) {
            sShortValue = operation.invoke(Integer.valueOf(i11), Short.valueOf(sArr[i11]), Short.valueOf(sShortValue)).shortValue();
        }
        return sShortValue;
    }

    @NotNull
    /* renamed from: Fr */
    public static int[] m140926Fr(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length == 0) {
            return iArr;
        }
        int[] iArr2 = new int[iArr.length];
        int iM140849De = m140849De(iArr);
        if (iM140849De >= 0) {
            int i11 = 0;
            while (true) {
                iArr2[iM140849De - i11] = iArr[i11];
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return iArr2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Fs */
    public static final <R> List<R> m140927Fs(double[] dArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Double, ? extends R> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (dArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(dArr.length + 1);
        arrayList.add(r11);
        int length = dArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Double.valueOf(dArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: Ft */
    public static final Float m140928Ft(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 1) {
            return Float.valueOf(fArr[0]);
        }
        return null;
    }

    /* renamed from: Fu */
    public static final void m140929Fu(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length > 1) {
            C35407q.m142891K3(dArr);
            m141731er(dArr);
        }
    }

    @NotNull
    /* renamed from: Fv */
    public static final <T, R extends Comparable<? super R>> List<T> m140930Fv(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141477Wv(tArr, new C3132g.c(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: Fw */
    public static final double m140931Fw(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Double> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (boolean z11 : zArr) {
            dDoubleValue += selector.invoke(Boolean.valueOf(z11)).doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: Fx */
    public static final List<Byte> m140932Fx(@NotNull byte[] bArr, int i11) {
        C35645f0.m144276p(bArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (i11 >= bArr.length) {
            return m141221Oy(bArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = 0;
        for (byte b11 : bArr) {
            arrayList.add(Byte.valueOf(b11));
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Fy */
    public static final HashSet<Character> m140933Fy(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return (HashSet) m142248uy(cArr, new HashSet(C35388j1.m142584j(C41577u.m168251B(cArr.length, 128))));
    }

    @NotNull
    /* renamed from: Fz */
    public static final Set<Long> m140934Fz(@NotNull long[] jArr, @NotNull Iterable<Long> other) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Long> setM141993mz = m141993mz(jArr);
        C35396m0.m142729s0(setM141993mz, other);
        return setM141993mz;
    }

    @NotNull
    /* renamed from: G5 */
    public static final Iterable<Double> m140935G5(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return dArr.length == 0 ? C35381h0.m142535J() : new g(dArr);
    }

    @NotNull
    /* renamed from: G6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m140936G6(@NotNull int[] iArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Integer, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Integer, ? extends V> valueTransform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (int i11 : iArr) {
            destination.put(keySelector.invoke(Integer.valueOf(i11)), valueTransform.invoke(Integer.valueOf(i11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: G7 */
    public static final int m140937G7(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return iArr[0];
    }

    @InterfaceC35063f
    /* renamed from: G8 */
    public static final int m140938G8(char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return cArr.length;
    }

    @NotNull
    /* renamed from: G9 */
    public static final List<Byte> m140939G9(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM142388ze = m142388ze(bArr); -1 < iM142388ze; iM142388ze--) {
            if (!predicate.invoke(Byte.valueOf(bArr[iM142388ze])).booleanValue()) {
                return m140932Fx(bArr, iM142388ze + 1);
            }
        }
        return C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: GA */
    public static final <R, V> List<V> m140940GA(@NotNull long[] jArr, @NotNull Iterable<? extends R> other, @NotNull InterfaceC39214p<? super Long, ? super R, ? extends V> transform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int length = jArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(transform.invoke(Long.valueOf(jArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ga */
    public static final List<Short> m140941Ga(@NotNull short[] sArr, @NotNull InterfaceC39214p<? super Integer, ? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = sArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            short s11 = sArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Short.valueOf(s11)).booleanValue()) {
                arrayList.add(Short.valueOf(s11));
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: Gb */
    public static final Byte m140942Gb(byte[] bArr, InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = bArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            byte b11 = bArr[length];
            if (predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                return Byte.valueOf(b11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @NotNull
    /* renamed from: Gc */
    public static final <T, R> List<R> m140943Gc(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (T t11 : tArr) {
            C35396m0.m142729s0(arrayList, transform.invoke(t11));
        }
        return arrayList;
    }

    /* renamed from: Gd */
    public static final <R> R m140944Gd(@NotNull byte[] bArr, R r11, @NotNull InterfaceC39214p<? super Byte, ? super R, ? extends R> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM142388ze = m142388ze(bArr); iM142388ze >= 0; iM142388ze--) {
            r11 = operation.invoke(Byte.valueOf(bArr[iM142388ze]), r11);
        }
        return r11;
    }

    /* renamed from: Ge */
    public static int m140945Ge(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return sArr.length - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: Gf */
    public static final <T, K, V, M extends Map<? super K, List<V>>> M m140946Gf(@NotNull T[] tArr, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector, @NotNull InterfaceC39210l<? super T, ? extends V> valueTransform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (T t11 : tArr) {
            K kInvoke = keySelector.invoke(t11);
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(t11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Gg */
    public static final boolean m140947Gg(char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return !(cArr.length == 0);
    }

    /* renamed from: Gh */
    public static int m140948Gh(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length != 0) {
            return iArr[m140849De(iArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @NotNull
    /* renamed from: Gi */
    public static final <T, R> List<R> m140949Gi(@NotNull T[] tArr, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends R> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(tArr.length);
        int length = tArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), tArr[i11]));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Gj */
    public static final float m140950Gj(byte[] bArr, InterfaceC39210l<? super Byte, Float> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Byte.valueOf(bArr[0])).floatValue();
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Byte.valueOf(bArr[i11])).floatValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Gk */
    public static final <R> R m140951Gk(short[] sArr, Comparator<? super R> comparator, InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Short.valueOf(sArr[0]));
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                Object obj2 = (R) selector.invoke(Short.valueOf(sArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Gl */
    public static final <R extends Comparable<? super R>> Double m140952Gl(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double d11 = dArr[0];
        int iM140785Be = m140785Be(dArr);
        if (iM140785Be == 0) {
            return Double.valueOf(d11);
        }
        R rInvoke = selector.invoke(Double.valueOf(d11));
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                double d12 = dArr[i11];
                R rInvoke2 = selector.invoke(Double.valueOf(d12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    d11 = d12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(d11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Gm */
    public static final Double m140953Gm(char[] cArr, InterfaceC39210l<? super Character, Double> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Character.valueOf(cArr[0])).doubleValue();
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Character.valueOf(cArr[i11])).doubleValue());
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: Gn */
    public static final long m140954Gn(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        long j11 = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long j12 = jArr[i11];
                if (j11 > j12) {
                    j11 = j12;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return j11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Go */
    public static final float[] m140955Go(float[] fArr, InterfaceC39214p<? super Integer, ? super Float, C35487h2> action) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = fArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Float.valueOf(fArr[i11]));
            i11++;
            i12++;
        }
        return fArr;
    }

    /* renamed from: Gp */
    public static final char m140956Gp(@NotNull char[] cArr, @NotNull InterfaceC39214p<? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (cArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        char cCharValue = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                cCharValue = operation.invoke(Character.valueOf(cCharValue), Character.valueOf(cArr[i11])).charValue();
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return cCharValue;
    }

    /* renamed from: Gq */
    public static final boolean m140957Gq(@NotNull boolean[] zArr, @NotNull InterfaceC39215q<? super Integer, ? super Boolean, ? super Boolean, Boolean> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140977He = m140977He(zArr);
        if (iM140977He < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        boolean zBooleanValue = zArr[iM140977He];
        for (int i11 = iM140977He - 1; i11 >= 0; i11--) {
            zBooleanValue = operation.invoke(Integer.valueOf(i11), Boolean.valueOf(zArr[i11]), Boolean.valueOf(zBooleanValue)).booleanValue();
        }
        return zBooleanValue;
    }

    @NotNull
    /* renamed from: Gr */
    public static long[] m140958Gr(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length == 0) {
            return jArr;
        }
        long[] jArr2 = new long[jArr.length];
        int iM140881Ee = m140881Ee(jArr);
        if (iM140881Ee >= 0) {
            int i11 = 0;
            while (true) {
                jArr2[iM140881Ee - i11] = jArr[i11];
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return jArr2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Gs */
    public static final <R> List<R> m140959Gs(float[] fArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Float, ? extends R> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (fArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(fArr.length + 1);
        arrayList.add(r11);
        int length = fArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Float.valueOf(fArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: Gt */
    public static final Float m140960Gt(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Float fValueOf = null;
        boolean z11 = false;
        for (float f11 : fArr) {
            if (predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                if (z11) {
                    return null;
                }
                fValueOf = Float.valueOf(f11);
                z11 = true;
            }
        }
        if (z11) {
            return fValueOf;
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Gu */
    public static final void m140961Gu(@NotNull double[] dArr, int i11, int i12) {
        C35645f0.m144276p(dArr, "<this>");
        C35407q.m142897L3(dArr, i11, i12);
        m141763fr(dArr, i11, i12);
    }

    @NotNull
    /* renamed from: Gv */
    public static final <R extends Comparable<? super R>> List<Short> m140962Gv(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141510Xv(sArr, new C3132g.c(selector));
    }

    @InterfaceC38925j(name = "sumOfByte")
    /* renamed from: Gw */
    public static final int m140963Gw(@NotNull Byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        int iByteValue = 0;
        for (Byte b11 : bArr) {
            iByteValue += b11.byteValue();
        }
        return iByteValue;
    }

    @NotNull
    /* renamed from: Gx */
    public static final List<Character> m140964Gx(@NotNull char[] cArr, int i11) {
        C35645f0.m144276p(cArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (i11 >= cArr.length) {
            return m141253Py(cArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Character.valueOf(cArr[0]));
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = 0;
        for (char c11 : cArr) {
            arrayList.add(Character.valueOf(c11));
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Gy */
    public static final HashSet<Double> m140965Gy(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return (HashSet) m142280vy(dArr, new HashSet(C35388j1.m142584j(dArr.length)));
    }

    @NotNull
    /* renamed from: Gz */
    public static final <T> Set<T> m140966Gz(@NotNull T[] tArr, @NotNull Iterable<? extends T> other) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<T> setM142025nz = m142025nz(tArr);
        C35396m0.m142729s0(setM142025nz, other);
        return setM142025nz;
    }

    @NotNull
    /* renamed from: H5 */
    public static final Iterable<Float> m140967H5(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return fArr.length == 0 ? C35381h0.m142535J() : new f(fArr);
    }

    @NotNull
    /* renamed from: H6 */
    public static final <K, M extends Map<? super K, ? super Long>> M m140968H6(@NotNull long[] jArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Long, ? extends K> keySelector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (long j11 : jArr) {
            destination.put(keySelector.invoke(Long.valueOf(j11)), Long.valueOf(j11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: H7 */
    public static final long m140969H7(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return jArr[0];
    }

    /* renamed from: H8 */
    public static final int m140970H8(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (char c11 : cArr) {
            if (predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @NotNull
    /* renamed from: H9 */
    public static final List<Character> m140971H9(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140753Ae = m140753Ae(cArr); -1 < iM140753Ae; iM140753Ae--) {
            if (!predicate.invoke(Character.valueOf(cArr[iM140753Ae])).booleanValue()) {
                return m140964Gx(cArr, iM140753Ae + 1);
            }
        }
        return C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: HA */
    public static final List<Pair<Long, Long>> m140972HA(@NotNull long[] jArr, @NotNull long[] other) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(jArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(Long.valueOf(jArr[i11]), Long.valueOf(other[i11])));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ha */
    public static final List<Boolean> m140973Ha(@NotNull boolean[] zArr, @NotNull InterfaceC39214p<? super Integer, ? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = zArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            boolean z11 = zArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Boolean.valueOf(z11)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z11));
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: Hb */
    public static final Character m140974Hb(char[] cArr, InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = cArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            char c11 = cArr[length];
            if (predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                return Character.valueOf(c11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @NotNull
    /* renamed from: Hc */
    public static final <R> List<R> m140975Hc(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (short s11 : sArr) {
            C35396m0.m142729s0(arrayList, transform.invoke(Short.valueOf(s11)));
        }
        return arrayList;
    }

    /* renamed from: Hd */
    public static final <R> R m140976Hd(@NotNull char[] cArr, R r11, @NotNull InterfaceC39214p<? super Character, ? super R, ? extends R> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140753Ae = m140753Ae(cArr); iM140753Ae >= 0; iM140753Ae--) {
            r11 = operation.invoke(Character.valueOf(cArr[iM140753Ae]), r11);
        }
        return r11;
    }

    /* renamed from: He */
    public static final int m140977He(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return zArr.length - 1;
    }

    @NotNull
    /* renamed from: Hf */
    public static final <K, M extends Map<? super K, List<Short>>> M m140978Hf(@NotNull short[] sArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Short, ? extends K> keySelector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (short s11 : sArr) {
            K kInvoke = keySelector.invoke(Short.valueOf(s11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Short.valueOf(s11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Hg */
    public static final boolean m140979Hg(double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return !(dArr.length == 0);
    }

    /* renamed from: Hh */
    public static final int m140980Hh(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                int i12 = iArr[length];
                if (!predicate.invoke(Integer.valueOf(i12)).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    length = i11;
                } else {
                    return i12;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: Hi */
    public static final <R> List<R> m140981Hi(@NotNull short[] sArr, @NotNull InterfaceC39214p<? super Integer, ? super Short, ? extends R> transform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(sArr.length);
        int length = sArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), Short.valueOf(sArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Hj */
    public static final float m140982Hj(char[] cArr, InterfaceC39210l<? super Character, Float> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Character.valueOf(cArr[0])).floatValue();
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Character.valueOf(cArr[i11])).floatValue());
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Hk */
    public static final <R> R m140983Hk(boolean[] zArr, Comparator<? super R> comparator, InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Boolean.valueOf(zArr[0]));
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                Object obj2 = (R) selector.invoke(Boolean.valueOf(zArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Hl */
    public static final <R extends Comparable<? super R>> Float m140984Hl(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float f11 = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        if (iM140817Ce == 0) {
            return Float.valueOf(f11);
        }
        R rInvoke = selector.invoke(Float.valueOf(f11));
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                float f12 = fArr[i11];
                R rInvoke2 = selector.invoke(Float.valueOf(f12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    f11 = f12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(f11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Hm */
    public static final Double m140985Hm(double[] dArr, InterfaceC39210l<? super Double, Double> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Double.valueOf(dArr[0])).doubleValue();
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Double.valueOf(dArr[i11])).doubleValue());
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    @NotNull
    /* renamed from: Hn */
    public static final <T extends Comparable<? super T>> T m140986Hn(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t11 = tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                T t12 = tArr[i11];
                if (t11.compareTo(t12) > 0) {
                    t11 = t12;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Ho */
    public static final int[] m140987Ho(int[] iArr, InterfaceC39214p<? super Integer, ? super Integer, C35487h2> action) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Integer.valueOf(iArr[i11]));
            i11++;
            i12++;
        }
        return iArr;
    }

    /* renamed from: Hp */
    public static final double m140988Hp(@NotNull double[] dArr, @NotNull InterfaceC39214p<? super Double, ? super Double, Double> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (dArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        double dDoubleValue = dArr[0];
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                dDoubleValue = operation.invoke(Double.valueOf(dDoubleValue), Double.valueOf(dArr[i11])).doubleValue();
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Hq */
    public static final Boolean m140989Hq(@NotNull boolean[] zArr, @NotNull InterfaceC39215q<? super Integer, ? super Boolean, ? super Boolean, Boolean> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140977He = m140977He(zArr);
        if (iM140977He < 0) {
            return null;
        }
        boolean zBooleanValue = zArr[iM140977He];
        for (int i11 = iM140977He - 1; i11 >= 0; i11--) {
            zBooleanValue = operation.invoke(Integer.valueOf(i11), Boolean.valueOf(zArr[i11]), Boolean.valueOf(zBooleanValue)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @NotNull
    /* renamed from: Hr */
    public static final <T> T[] m140990Hr(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) C35401o.m142793a(tArr, tArr.length);
        int iM140913Fe = m140913Fe(tArr);
        if (iM140913Fe >= 0) {
            int i11 = 0;
            while (true) {
                tArr2[iM140913Fe - i11] = tArr[i11];
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return tArr2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Hs */
    public static final <R> List<R> m140991Hs(int[] iArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Integer, ? extends R> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (iArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(iArr.length + 1);
        arrayList.add(r11);
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Integer.valueOf(iArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: Ht */
    public static final Integer m140992Ht(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length == 1) {
            return Integer.valueOf(iArr[0]);
        }
        return null;
    }

    /* renamed from: Hu */
    public static final void m140993Hu(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length > 1) {
            C35407q.m142903M3(fArr);
            m141795gr(fArr);
        }
    }

    @NotNull
    /* renamed from: Hv */
    public static final <R extends Comparable<? super R>> List<Boolean> m140994Hv(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141543Yv(zArr, new C3132g.c(selector));
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Hw */
    public static final double m140995Hw(byte[] bArr, InterfaceC39210l<? super Byte, Double> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (byte b11 : bArr) {
            dDoubleValue += selector.invoke(Byte.valueOf(b11)).doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: Hx */
    public static final List<Double> m140996Hx(@NotNull double[] dArr, int i11) {
        C35645f0.m144276p(dArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (i11 >= dArr.length) {
            return m141285Qy(dArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Double.valueOf(dArr[0]));
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = 0;
        for (double d11 : dArr) {
            arrayList.add(Double.valueOf(d11));
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Hy */
    public static final HashSet<Float> m140997Hy(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return (HashSet) m142312wy(fArr, new HashSet(C35388j1.m142584j(fArr.length)));
    }

    @NotNull
    /* renamed from: Hz */
    public static final Set<Short> m140998Hz(@NotNull short[] sArr, @NotNull Iterable<Short> other) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Short> setM142057oz = m142057oz(sArr);
        C35396m0.m142729s0(setM142057oz, other);
        return setM142057oz;
    }

    @NotNull
    /* renamed from: I5 */
    public static final Iterable<Integer> m140999I5(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return iArr.length == 0 ? C35381h0.m142535J() : new d(iArr);
    }

    @NotNull
    /* renamed from: I6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m141000I6(@NotNull long[] jArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Long, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Long, ? extends V> valueTransform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (long j11 : jArr) {
            destination.put(keySelector.invoke(Long.valueOf(j11)), valueTransform.invoke(Long.valueOf(j11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: I7 */
    public static final <T> T m141001I7(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return tArr[0];
    }

    @InterfaceC35063f
    /* renamed from: I8 */
    public static final int m141002I8(double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return dArr.length;
    }

    @NotNull
    /* renamed from: I9 */
    public static final List<Double> m141003I9(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140785Be = m140785Be(dArr); -1 < iM140785Be; iM140785Be--) {
            if (!predicate.invoke(Double.valueOf(dArr[iM140785Be])).booleanValue()) {
                return m140996Hx(dArr, iM140785Be + 1);
            }
        }
        return C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: IA */
    public static final <V> List<V> m141004IA(@NotNull long[] jArr, @NotNull long[] other, @NotNull InterfaceC39214p<? super Long, ? super Long, ? extends V> transform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(jArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Long.valueOf(jArr[i11]), Long.valueOf(other[i11])));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ia */
    public static final <C extends Collection<? super Byte>> C m141005Ia(@NotNull byte[] bArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            byte b11 = bArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Byte.valueOf(b11)).booleanValue()) {
                destination.add(Byte.valueOf(b11));
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Ib */
    public static final Double m141006Ib(double[] dArr, InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = dArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            double d11 = dArr[length];
            if (predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                return Double.valueOf(d11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @NotNull
    /* renamed from: Ic */
    public static final <R> List<R> m141007Ic(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (boolean z11 : zArr) {
            C35396m0.m142729s0(arrayList, transform.invoke(Boolean.valueOf(z11)));
        }
        return arrayList;
    }

    /* renamed from: Id */
    public static final <R> R m141008Id(@NotNull double[] dArr, R r11, @NotNull InterfaceC39214p<? super Double, ? super R, ? extends R> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140785Be = m140785Be(dArr); iM140785Be >= 0; iM140785Be--) {
            r11 = operation.invoke(Double.valueOf(dArr[iM140785Be]), r11);
        }
        return r11;
    }

    @InterfaceC35063f
    /* renamed from: Ie */
    public static final byte m141009Ie(byte[] bArr, int i11, InterfaceC39210l<? super Integer, Byte> defaultValue) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= bArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).byteValue() : bArr[i11];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: If */
    public static final <K, V, M extends Map<? super K, List<V>>> M m141010If(@NotNull short[] sArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Short, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Short, ? extends V> valueTransform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (short s11 : sArr) {
            K kInvoke = keySelector.invoke(Short.valueOf(s11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(Short.valueOf(s11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Ig */
    public static final boolean m141011Ig(float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return !(fArr.length == 0);
    }

    /* renamed from: Ih */
    public static long m141012Ih(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length != 0) {
            return jArr[m140881Ee(jArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @NotNull
    /* renamed from: Ii */
    public static final <R> List<R> m141013Ii(@NotNull boolean[] zArr, @NotNull InterfaceC39214p<? super Integer, ? super Boolean, ? extends R> transform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(zArr.length);
        int length = zArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), Boolean.valueOf(zArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Ij */
    public static final float m141014Ij(double[] dArr, InterfaceC39210l<? super Double, Float> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Double.valueOf(dArr[0])).floatValue();
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Double.valueOf(dArr[i11])).floatValue());
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Ik */
    public static final <R> R m141015Ik(byte[] bArr, Comparator<? super R> comparator, InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Byte.valueOf(bArr[0]));
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                Object obj2 = (R) selector.invoke(Byte.valueOf(bArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Il */
    public static final <R extends Comparable<? super R>> Integer m141016Il(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i11 = iArr[0];
        int iM140849De = m140849De(iArr);
        if (iM140849De == 0) {
            return Integer.valueOf(i11);
        }
        R rInvoke = selector.invoke(Integer.valueOf(i11));
        int i12 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int i13 = iArr[i12];
                R rInvoke2 = selector.invoke(Integer.valueOf(i13));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    i11 = i13;
                    rInvoke = rInvoke2;
                }
                if (i12 == iM140849De) {
                    break;
                }
                i12++;
            }
        }
        return Integer.valueOf(i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Im */
    public static final Double m141017Im(float[] fArr, InterfaceC39210l<? super Float, Double> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Float.valueOf(fArr[0])).doubleValue();
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Float.valueOf(fArr[i11])).doubleValue());
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: In */
    public static final short m141018In(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        short s11 = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short s12 = sArr[i11];
                if (s11 > s12) {
                    s11 = s12;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Io */
    public static final long[] m141019Io(long[] jArr, InterfaceC39214p<? super Integer, ? super Long, C35487h2> action) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = jArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Long.valueOf(jArr[i11]));
            i11++;
            i12++;
        }
        return jArr;
    }

    /* renamed from: Ip */
    public static final float m141020Ip(@NotNull float[] fArr, @NotNull InterfaceC39214p<? super Float, ? super Float, Float> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (fArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        float fFloatValue = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                fFloatValue = operation.invoke(Float.valueOf(fFloatValue), Float.valueOf(fArr[i11])).floatValue();
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Iq */
    public static final Byte m141021Iq(@NotNull byte[] bArr, @NotNull InterfaceC39215q<? super Integer, ? super Byte, ? super Byte, Byte> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM142388ze = m142388ze(bArr);
        if (iM142388ze < 0) {
            return null;
        }
        byte bByteValue = bArr[iM142388ze];
        for (int i11 = iM142388ze - 1; i11 >= 0; i11--) {
            bByteValue = operation.invoke(Integer.valueOf(i11), Byte.valueOf(bArr[i11]), Byte.valueOf(bByteValue)).byteValue();
        }
        return Byte.valueOf(bByteValue);
    }

    @NotNull
    /* renamed from: Ir */
    public static short[] m141022Ir(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length == 0) {
            return sArr;
        }
        short[] sArr2 = new short[sArr.length];
        int iM140945Ge = m140945Ge(sArr);
        if (iM140945Ge >= 0) {
            int i11 = 0;
            while (true) {
                sArr2[iM140945Ge - i11] = sArr[i11];
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return sArr2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Is */
    public static final <R> List<R> m141023Is(long[] jArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Long, ? extends R> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (jArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(jArr.length + 1);
        arrayList.add(r11);
        int length = jArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Long.valueOf(jArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: It */
    public static final Integer m141024It(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Integer numValueOf = null;
        boolean z11 = false;
        for (int i11 : iArr) {
            if (predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                if (z11) {
                    return null;
                }
                numValueOf = Integer.valueOf(i11);
                z11 = true;
            }
        }
        if (z11) {
            return numValueOf;
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Iu */
    public static void m141025Iu(@NotNull float[] fArr, int i11, int i12) {
        C35645f0.m144276p(fArr, "<this>");
        C35407q.m142909N3(fArr, i11, i12);
        m141827hr(fArr, i11, i12);
    }

    @NotNull
    /* renamed from: Iv */
    public static final List<Byte> m141026Iv(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        C35407q.m142867G3(bArrCopyOf);
        return m142177sr(bArrCopyOf);
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Iw */
    public static final double m141027Iw(char[] cArr, InterfaceC39210l<? super Character, Double> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (char c11 : cArr) {
            dDoubleValue += selector.invoke(Character.valueOf(c11)).doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: Ix */
    public static final List<Float> m141028Ix(@NotNull float[] fArr, int i11) {
        C35645f0.m144276p(fArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (i11 >= fArr.length) {
            return m141317Ry(fArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = 0;
        for (float f11 : fArr) {
            arrayList.add(Float.valueOf(f11));
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Iy */
    public static final HashSet<Integer> m141029Iy(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return (HashSet) m142344xy(iArr, new HashSet(C35388j1.m142584j(iArr.length)));
    }

    @NotNull
    /* renamed from: Iz */
    public static final Set<Boolean> m141030Iz(@NotNull boolean[] zArr, @NotNull Iterable<Boolean> other) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Boolean> setM142089pz = m142089pz(zArr);
        C35396m0.m142729s0(setM142089pz, other);
        return setM142089pz;
    }

    @NotNull
    /* renamed from: J5 */
    public static final Iterable<Long> m141031J5(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return jArr.length == 0 ? C35381h0.m142535J() : new e(jArr);
    }

    @NotNull
    /* renamed from: J6 */
    public static final <T, K, M extends Map<? super K, ? super T>> M m141032J6(@NotNull T[] tArr, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (T t11 : tArr) {
            destination.put(keySelector.invoke(t11), t11);
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: J7 */
    public static final short m141033J7(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return sArr[0];
    }

    /* renamed from: J8 */
    public static final int m141034J8(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (double d11 : dArr) {
            if (predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @NotNull
    /* renamed from: J9 */
    public static final List<Float> m141035J9(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140817Ce = m140817Ce(fArr); -1 < iM140817Ce; iM140817Ce--) {
            if (!predicate.invoke(Float.valueOf(fArr[iM140817Ce])).booleanValue()) {
                return m141028Ix(fArr, iM140817Ce + 1);
            }
        }
        return C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: JA */
    public static final <R> List<Pair<Long, R>> m141036JA(@NotNull long[] jArr, @NotNull R[] other) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(jArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            long j11 = jArr[i11];
            arrayList.add(C35632j1.m144207a(Long.valueOf(j11), other[i11]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ja */
    public static final <C extends Collection<? super Character>> C m141037Ja(@NotNull char[] cArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int length = cArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            char c11 = cArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Character.valueOf(c11)).booleanValue()) {
                destination.add(Character.valueOf(c11));
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Jb */
    public static final Float m141038Jb(float[] fArr, InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = fArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            float f11 = fArr[length];
            if (predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                return Float.valueOf(f11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @InterfaceC38925j(name = "flatMapIndexedIterable")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Jc */
    public static final <R> List<R> m141039Jc(byte[] bArr, InterfaceC39214p<? super Integer, ? super Byte, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), Byte.valueOf(bArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    /* renamed from: Jd */
    public static final <R> R m141040Jd(@NotNull float[] fArr, R r11, @NotNull InterfaceC39214p<? super Float, ? super R, ? extends R> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140817Ce = m140817Ce(fArr); iM140817Ce >= 0; iM140817Ce--) {
            r11 = operation.invoke(Float.valueOf(fArr[iM140817Ce]), r11);
        }
        return r11;
    }

    @InterfaceC35063f
    /* renamed from: Je */
    public static final char m141041Je(char[] cArr, int i11, InterfaceC39210l<? super Integer, Character> defaultValue) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= cArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).charValue() : cArr[i11];
    }

    @NotNull
    /* renamed from: Jf */
    public static final <K, M extends Map<? super K, List<Boolean>>> M m141042Jf(@NotNull boolean[] zArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Boolean, ? extends K> keySelector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (boolean z11 : zArr) {
            K kInvoke = keySelector.invoke(Boolean.valueOf(z11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Boolean.valueOf(z11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Jg */
    public static final boolean m141043Jg(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return !(iArr.length == 0);
    }

    /* renamed from: Jh */
    public static final long m141044Jh(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                long j11 = jArr[length];
                if (!predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    length = i11;
                } else {
                    return j11;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: Ji */
    public static final <T, R> List<R> m141045Ji(@NotNull T[] tArr, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends R> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = i12 + 1;
            R rInvoke = transform.invoke(Integer.valueOf(i12), tArr[i11]);
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Jj */
    public static final float m141046Jj(float[] fArr, InterfaceC39210l<? super Float, Float> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Float.valueOf(fArr[0])).floatValue();
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Float.valueOf(fArr[i11])).floatValue());
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Jk */
    public static final <R> R m141047Jk(char[] cArr, Comparator<? super R> comparator, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Character.valueOf(cArr[0]));
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                Object obj2 = (R) selector.invoke(Character.valueOf(cArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Jl */
    public static final <R extends Comparable<? super R>> Long m141048Jl(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j11 = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        if (iM140881Ee == 0) {
            return Long.valueOf(j11);
        }
        R rInvoke = selector.invoke(Long.valueOf(j11));
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long j12 = jArr[i11];
                R rInvoke2 = selector.invoke(Long.valueOf(j12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    j11 = j12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Long.valueOf(j11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Jm */
    public static final Double m141049Jm(int[] iArr, InterfaceC39210l<? super Integer, Double> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Integer.valueOf(iArr[0])).doubleValue();
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Integer.valueOf(iArr[i11])).doubleValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Jn */
    public static final Boolean m141050Jn(@NotNull boolean[] zArr, @NotNull Comparator<? super Boolean> comparator) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (zArr.length == 0) {
            return null;
        }
        boolean z11 = zArr[0];
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                boolean z12 = zArr[i11];
                if (comparator.compare(Boolean.valueOf(z11), Boolean.valueOf(z12)) > 0) {
                    z11 = z12;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return Boolean.valueOf(z11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Jo */
    public static final <T> T[] m141051Jo(T[] tArr, InterfaceC39214p<? super Integer, ? super T, C35487h2> action) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = tArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), tArr[i11]);
            i11++;
            i12++;
        }
        return tArr;
    }

    /* renamed from: Jp */
    public static final int m141052Jp(@NotNull int[] iArr, @NotNull InterfaceC39214p<? super Integer, ? super Integer, Integer> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (iArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iIntValue = iArr[0];
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                iIntValue = operation.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iArr[i11])).intValue();
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Jq */
    public static final Character m141053Jq(@NotNull char[] cArr, @NotNull InterfaceC39215q<? super Integer, ? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140753Ae = m140753Ae(cArr);
        if (iM140753Ae < 0) {
            return null;
        }
        char cCharValue = cArr[iM140753Ae];
        for (int i11 = iM140753Ae - 1; i11 >= 0; i11--) {
            cCharValue = operation.invoke(Integer.valueOf(i11), Character.valueOf(cArr[i11]), Character.valueOf(cCharValue)).charValue();
        }
        return Character.valueOf(cCharValue);
    }

    @NotNull
    /* renamed from: Jr */
    public static final boolean[] m141054Jr(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        if (zArr.length == 0) {
            return zArr;
        }
        boolean[] zArr2 = new boolean[zArr.length];
        int iM140977He = m140977He(zArr);
        if (iM140977He >= 0) {
            int i11 = 0;
            while (true) {
                zArr2[iM140977He - i11] = zArr[i11];
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return zArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: Js */
    public static final <T, R> List<R> m141055Js(@NotNull T[] tArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (tArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r11);
        int length = tArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, tArr[i11]);
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: Jt */
    public static final Long m141056Jt(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length == 1) {
            return Long.valueOf(jArr[0]);
        }
        return null;
    }

    /* renamed from: Ju */
    public static final void m141057Ju(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length > 1) {
            C35407q.m142915O3(iArr);
            m141858ir(iArr);
        }
    }

    @NotNull
    /* renamed from: Jv */
    public static final List<Character> m141058Jv(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        C35645f0.m144275o(cArrCopyOf, "copyOf(...)");
        C35407q.m142879I3(cArrCopyOf);
        return m142209tr(cArrCopyOf);
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Jw */
    public static final double m141059Jw(double[] dArr, InterfaceC39210l<? super Double, Double> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (double d11 : dArr) {
            dDoubleValue += selector.invoke(Double.valueOf(d11)).doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: Jx */
    public static final List<Integer> m141060Jx(@NotNull int[] iArr, int i11) {
        C35645f0.m144276p(iArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (i11 >= iArr.length) {
            return m141349Sy(iArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = 0;
        for (int i13 : iArr) {
            arrayList.add(Integer.valueOf(i13));
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Jy */
    public static final HashSet<Long> m141061Jy(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return (HashSet) m142376yy(jArr, new HashSet(C35388j1.m142584j(jArr.length)));
    }

    @NotNull
    /* renamed from: Jz */
    public static final Iterable<C35435z0<Byte>> m141062Jz(@NotNull final byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return new C35341a1(new InterfaceC39199a() { // from class: kotlin.collections.w
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C35340a0.m141382Tz(bArr);
            }
        });
    }

    @NotNull
    /* renamed from: K5 */
    public static <T> Iterable<T> m141063K5(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return tArr.length == 0 ? C35381h0.m142535J() : new a(tArr);
    }

    @NotNull
    /* renamed from: K6 */
    public static final <T, K, V, M extends Map<? super K, ? super V>> M m141064K6(@NotNull T[] tArr, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector, @NotNull InterfaceC39210l<? super T, ? extends V> valueTransform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (T t11 : tArr) {
            destination.put(keySelector.invoke(t11), valueTransform.invoke(t11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: K7 */
    public static final boolean m141065K7(boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return zArr[0];
    }

    @InterfaceC35063f
    /* renamed from: K8 */
    public static final int m141066K8(float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return fArr.length;
    }

    @NotNull
    /* renamed from: K9 */
    public static final List<Integer> m141067K9(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140849De = m140849De(iArr); -1 < iM140849De; iM140849De--) {
            if (!predicate.invoke(Integer.valueOf(iArr[iM140849De])).booleanValue()) {
                return m141060Jx(iArr, iM140849De + 1);
            }
        }
        return C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: KA */
    public static final <R, V> List<V> m141068KA(@NotNull long[] jArr, @NotNull R[] other, @NotNull InterfaceC39214p<? super Long, ? super R, ? extends V> transform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(jArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Long.valueOf(jArr[i11]), other[i11]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ka */
    public static final <C extends Collection<? super Double>> C m141069Ka(@NotNull double[] dArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int length = dArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            double d11 = dArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Double.valueOf(d11)).booleanValue()) {
                destination.add(Double.valueOf(d11));
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Kb */
    public static final Integer m141070Kb(int[] iArr, InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = iArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            int i12 = iArr[length];
            if (predicate.invoke(Integer.valueOf(i12)).booleanValue()) {
                return Integer.valueOf(i12);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @InterfaceC38925j(name = "flatMapIndexedIterable")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Kc */
    public static final <R> List<R> m141071Kc(char[] cArr, InterfaceC39214p<? super Integer, ? super Character, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int length = cArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), Character.valueOf(cArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    /* renamed from: Kd */
    public static final <R> R m141072Kd(@NotNull int[] iArr, R r11, @NotNull InterfaceC39214p<? super Integer, ? super R, ? extends R> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140849De = m140849De(iArr); iM140849De >= 0; iM140849De--) {
            r11 = operation.invoke(Integer.valueOf(iArr[iM140849De]), r11);
        }
        return r11;
    }

    @InterfaceC35063f
    /* renamed from: Ke */
    public static final double m141073Ke(double[] dArr, int i11, InterfaceC39210l<? super Integer, Double> defaultValue) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= dArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).doubleValue() : dArr[i11];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: Kf */
    public static final <K, V, M extends Map<? super K, List<V>>> M m141074Kf(@NotNull boolean[] zArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Boolean, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Boolean, ? extends V> valueTransform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (boolean z11 : zArr) {
            K kInvoke = keySelector.invoke(Boolean.valueOf(z11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(Boolean.valueOf(z11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Kg */
    public static final boolean m141075Kg(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return !(jArr.length == 0);
    }

    /* renamed from: Kh */
    public static <T> T m141076Kh(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[m140913Fe(tArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @NotNull
    /* renamed from: Ki */
    public static final <T, R, C extends Collection<? super R>> C m141077Ki(@NotNull T[] tArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends R> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = tArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = i12 + 1;
            R rInvoke = transform.invoke(Integer.valueOf(i12), tArr[i11]);
            if (rInvoke != null) {
                destination.add(rInvoke);
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Kj */
    public static final float m141078Kj(int[] iArr, InterfaceC39210l<? super Integer, Float> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Integer.valueOf(iArr[0])).floatValue();
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Integer.valueOf(iArr[i11])).floatValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Kk */
    public static final <R> R m141079Kk(double[] dArr, Comparator<? super R> comparator, InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Double.valueOf(dArr[0]));
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                Object obj2 = (R) selector.invoke(Double.valueOf(dArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Kl */
    public static final <T, R extends Comparable<? super R>> T m141080Kl(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            return null;
        }
        T t11 = tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        if (iM140913Fe != 0) {
            R rInvoke = selector.invoke(t11);
            int i11 = 1;
            if (1 <= iM140913Fe) {
                while (true) {
                    T t12 = tArr[i11];
                    R rInvoke2 = selector.invoke(t12);
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        t11 = t12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140913Fe) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Km */
    public static final Double m141081Km(long[] jArr, InterfaceC39210l<? super Long, Double> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Long.valueOf(jArr[0])).doubleValue();
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Long.valueOf(jArr[i11])).doubleValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Kn */
    public static final Byte m141082Kn(@NotNull byte[] bArr, @NotNull Comparator<? super Byte> comparator) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (bArr.length == 0) {
            return null;
        }
        byte b11 = bArr[0];
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte b12 = bArr[i11];
                if (comparator.compare(Byte.valueOf(b11), Byte.valueOf(b12)) > 0) {
                    b11 = b12;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Byte.valueOf(b11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Ko */
    public static final short[] m141083Ko(short[] sArr, InterfaceC39214p<? super Integer, ? super Short, C35487h2> action) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = sArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Short.valueOf(sArr[i11]));
            i11++;
            i12++;
        }
        return sArr;
    }

    /* renamed from: Kp */
    public static final long m141084Kp(@NotNull long[] jArr, @NotNull InterfaceC39214p<? super Long, ? super Long, Long> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (jArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jLongValue = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                jLongValue = operation.invoke(Long.valueOf(jLongValue), Long.valueOf(jArr[i11])).longValue();
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return jLongValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Kq */
    public static final Double m141085Kq(@NotNull double[] dArr, @NotNull InterfaceC39215q<? super Integer, ? super Double, ? super Double, Double> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140785Be = m140785Be(dArr);
        if (iM140785Be < 0) {
            return null;
        }
        double dDoubleValue = dArr[iM140785Be];
        for (int i11 = iM140785Be - 1; i11 >= 0; i11--) {
            dDoubleValue = operation.invoke(Integer.valueOf(i11), Double.valueOf(dArr[i11]), Double.valueOf(dDoubleValue)).doubleValue();
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Kr */
    public static final <R> List<R> m141086Kr(byte[] bArr, R r11, InterfaceC39214p<? super R, ? super Byte, ? extends R> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (bArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(bArr.length + 1);
        arrayList.add(r11);
        for (byte b11 : bArr) {
            r11 = operation.invoke(r11, Byte.valueOf(b11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Ks */
    public static final <R> List<R> m141087Ks(short[] sArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Short, ? extends R> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (sArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(sArr.length + 1);
        arrayList.add(r11);
        int length = sArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Short.valueOf(sArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: Kt */
    public static final Long m141088Kt(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Long lValueOf = null;
        boolean z11 = false;
        for (long j11 : jArr) {
            if (predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                if (z11) {
                    return null;
                }
                lValueOf = Long.valueOf(j11);
                z11 = true;
            }
        }
        if (z11) {
            return lValueOf;
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Ku */
    public static void m141089Ku(@NotNull int[] iArr, int i11, int i12) {
        C35645f0.m144276p(iArr, "<this>");
        C35407q.m142921P3(iArr, i11, i12);
        m141889jr(iArr, i11, i12);
    }

    @NotNull
    /* renamed from: Kv */
    public static final List<Double> m141090Kv(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        C35645f0.m144275o(dArrCopyOf, "copyOf(...)");
        C35407q.m142891K3(dArrCopyOf);
        return m142241ur(dArrCopyOf);
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Kw */
    public static final double m141091Kw(float[] fArr, InterfaceC39210l<? super Float, Double> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (float f11 : fArr) {
            dDoubleValue += selector.invoke(Float.valueOf(f11)).doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: Kx */
    public static final List<Long> m141092Kx(@NotNull long[] jArr, int i11) {
        C35645f0.m144276p(jArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (i11 >= jArr.length) {
            return m141381Ty(jArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = 0;
        for (long j11 : jArr) {
            arrayList.add(Long.valueOf(j11));
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ky */
    public static final <T> HashSet<T> m141093Ky(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return (HashSet) m142408zy(tArr, new HashSet(C35388j1.m142584j(tArr.length)));
    }

    @NotNull
    /* renamed from: Kz */
    public static final Iterable<C35435z0<Character>> m141094Kz(@NotNull final char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return new C35341a1(new InterfaceC39199a() { // from class: kotlin.collections.r
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C35340a0.m141586aA(cArr);
            }
        });
    }

    @NotNull
    /* renamed from: L5 */
    public static final Iterable<Short> m141095L5(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return sArr.length == 0 ? C35381h0.m142535J() : new c(sArr);
    }

    @NotNull
    /* renamed from: L6 */
    public static final <K, M extends Map<? super K, ? super Short>> M m141096L6(@NotNull short[] sArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Short, ? extends K> keySelector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (short s11 : sArr) {
            destination.put(keySelector.invoke(Short.valueOf(s11)), Short.valueOf(s11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: L7 */
    public static final byte m141097L7(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return bArr[1];
    }

    /* renamed from: L8 */
    public static final int m141098L8(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (float f11 : fArr) {
            if (predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @NotNull
    /* renamed from: L9 */
    public static final List<Long> m141099L9(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140881Ee = m140881Ee(jArr); -1 < iM140881Ee; iM140881Ee--) {
            if (!predicate.invoke(Long.valueOf(jArr[iM140881Ee])).booleanValue()) {
                return m141092Kx(jArr, iM140881Ee + 1);
            }
        }
        return C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: LA */
    public static final <T, R> List<Pair<T, R>> m141100LA(@NotNull T[] tArr, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(other, "other");
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(C35632j1.m144207a(tArr[i11], r11));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: La */
    public static final <C extends Collection<? super Float>> C m141101La(@NotNull float[] fArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int length = fArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            float f11 = fArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Float.valueOf(f11)).booleanValue()) {
                destination.add(Float.valueOf(f11));
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Lb */
    public static final Long m141102Lb(long[] jArr, InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = jArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            long j11 = jArr[length];
            if (predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                return Long.valueOf(j11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @InterfaceC38925j(name = "flatMapIndexedIterable")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Lc */
    public static final <R> List<R> m141103Lc(double[] dArr, InterfaceC39214p<? super Integer, ? super Double, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int length = dArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), Double.valueOf(dArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    /* renamed from: Ld */
    public static final <R> R m141104Ld(@NotNull long[] jArr, R r11, @NotNull InterfaceC39214p<? super Long, ? super R, ? extends R> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140881Ee = m140881Ee(jArr); iM140881Ee >= 0; iM140881Ee--) {
            r11 = operation.invoke(Long.valueOf(jArr[iM140881Ee]), r11);
        }
        return r11;
    }

    @InterfaceC35063f
    /* renamed from: Le */
    public static final float m141105Le(float[] fArr, int i11, InterfaceC39210l<? super Integer, Float> defaultValue) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= fArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).floatValue() : fArr[i11];
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: Lf */
    public static final <T, K> InterfaceC35423v0<T, K> m141106Lf(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        return new s(tArr, keySelector);
    }

    @InterfaceC35063f
    /* renamed from: Lg */
    public static final <T> boolean m141107Lg(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return !(tArr.length == 0);
    }

    /* renamed from: Lh */
    public static final <T> T m141108Lh(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = tArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                T t11 = tArr[length];
                if (!predicate.invoke(t11).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    length = i11;
                } else {
                    return t11;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: Li */
    public static final <R, C extends Collection<? super R>> C m141109Li(@NotNull byte[] bArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Byte, ? extends R> transform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            destination.add(transform.invoke(Integer.valueOf(i12), Byte.valueOf(bArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Lj */
    public static final float m141110Lj(long[] jArr, InterfaceC39210l<? super Long, Float> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Long.valueOf(jArr[0])).floatValue();
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Long.valueOf(jArr[i11])).floatValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Lk */
    public static final <R> R m141111Lk(float[] fArr, Comparator<? super R> comparator, InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Float.valueOf(fArr[0]));
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                Object obj2 = (R) selector.invoke(Float.valueOf(fArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Ll */
    public static final <R extends Comparable<? super R>> Short m141112Ll(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s11 = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        if (iM140945Ge == 0) {
            return Short.valueOf(s11);
        }
        R rInvoke = selector.invoke(Short.valueOf(s11));
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short s12 = sArr[i11];
                R rInvoke2 = selector.invoke(Short.valueOf(s12));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    s11 = s12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Short.valueOf(s11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Lm */
    public static final <T> Double m141113Lm(T[] tArr, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(tArr[0]).doubleValue();
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(tArr[i11]).doubleValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Ln */
    public static final Character m141114Ln(@NotNull char[] cArr, @NotNull Comparator<? super Character> comparator) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (cArr.length == 0) {
            return null;
        }
        char c11 = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                char c12 = cArr[i11];
                if (comparator.compare(Character.valueOf(c11), Character.valueOf(c12)) > 0) {
                    c11 = c12;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(c11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Lo */
    public static final boolean[] m141115Lo(boolean[] zArr, InterfaceC39214p<? super Integer, ? super Boolean, C35487h2> action) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = zArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Boolean.valueOf(zArr[i11]));
            i11++;
            i12++;
        }
        return zArr;
    }

    /* renamed from: Lp */
    public static final <S, T extends S> S m141116Lp(@NotNull T[] tArr, @NotNull InterfaceC39214p<? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (tArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        S sInvoke = (Object) tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                sInvoke = operation.invoke(sInvoke, (Object) tArr[i11]);
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return sInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Lq */
    public static final Float m141117Lq(@NotNull float[] fArr, @NotNull InterfaceC39215q<? super Integer, ? super Float, ? super Float, Float> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140817Ce = m140817Ce(fArr);
        if (iM140817Ce < 0) {
            return null;
        }
        float fFloatValue = fArr[iM140817Ce];
        for (int i11 = iM140817Ce - 1; i11 >= 0; i11--) {
            fFloatValue = operation.invoke(Integer.valueOf(i11), Float.valueOf(fArr[i11]), Float.valueOf(fFloatValue)).floatValue();
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Lr */
    public static final <R> List<R> m141118Lr(char[] cArr, R r11, InterfaceC39214p<? super R, ? super Character, ? extends R> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (cArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(cArr.length + 1);
        arrayList.add(r11);
        for (char c11 : cArr) {
            r11 = operation.invoke(r11, Character.valueOf(c11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Ls */
    public static final <R> List<R> m141119Ls(boolean[] zArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Boolean, ? extends R> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (zArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(zArr.length + 1);
        arrayList.add(r11);
        int length = zArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Boolean.valueOf(zArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: Lt */
    public static <T> T m141120Lt(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    /* renamed from: Lu */
    public static final void m141121Lu(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length > 1) {
            C35407q.m142927Q3(jArr);
            m141921kr(jArr);
        }
    }

    @NotNull
    /* renamed from: Lv */
    public static final List<Float> m141122Lv(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        C35645f0.m144275o(fArrCopyOf, "copyOf(...)");
        C35407q.m142903M3(fArrCopyOf);
        return m142273vr(fArrCopyOf);
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Lw */
    public static final double m141123Lw(int[] iArr, InterfaceC39210l<? super Integer, Double> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (int i11 : iArr) {
            dDoubleValue += selector.invoke(Integer.valueOf(i11)).doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: Lx */
    public static final <T> List<T> m141124Lx(@NotNull T[] tArr, int i11) {
        C35645f0.m144276p(tArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (i11 >= tArr.length) {
            return m141414Uy(tArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(tArr[0]);
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = 0;
        for (T t11 : tArr) {
            arrayList.add(t11);
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ly */
    public static final HashSet<Short> m141125Ly(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return (HashSet) m140773Ay(sArr, new HashSet(C35388j1.m142584j(sArr.length)));
    }

    @NotNull
    /* renamed from: Lz */
    public static final Iterable<C35435z0<Double>> m141126Lz(@NotNull final double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return new C35341a1(new InterfaceC39199a() { // from class: kotlin.collections.z
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C35340a0.m141547Yz(dArr);
            }
        });
    }

    @NotNull
    /* renamed from: M5 */
    public static final Iterable<Boolean> m141127M5(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return zArr.length == 0 ? C35381h0.m142535J() : new h(zArr);
    }

    @NotNull
    /* renamed from: M6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m141128M6(@NotNull short[] sArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Short, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Short, ? extends V> valueTransform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (short s11 : sArr) {
            destination.put(keySelector.invoke(Short.valueOf(s11)), valueTransform.invoke(Short.valueOf(s11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: M7 */
    public static final char m141129M7(char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return cArr[1];
    }

    @InterfaceC35063f
    /* renamed from: M8 */
    public static final int m141130M8(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return iArr.length;
    }

    @NotNull
    /* renamed from: M9 */
    public static final <T> List<T> m141131M9(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140913Fe = m140913Fe(tArr); -1 < iM140913Fe; iM140913Fe--) {
            if (!predicate.invoke(tArr[iM140913Fe]).booleanValue()) {
                return m141124Lx(tArr, iM140913Fe + 1);
            }
        }
        return C35381h0.m142535J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: MA */
    public static final <T, R, V> List<V> m141132MA(@NotNull T[] tArr, @NotNull Iterable<? extends R> other, @NotNull InterfaceC39214p<? super T, ? super R, ? extends V> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(transform.invoke(tArr[i11], r11));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ma */
    public static final <C extends Collection<? super Integer>> C m141133Ma(@NotNull int[] iArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = iArr[i11];
            int i14 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Integer.valueOf(i13)).booleanValue()) {
                destination.add(Integer.valueOf(i13));
            }
            i11++;
            i12 = i14;
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Mb */
    public static final <T> T m141134Mb(T[] tArr, InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = tArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            T t11 = tArr[length];
            if (predicate.invoke(t11).booleanValue()) {
                return t11;
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @InterfaceC38925j(name = "flatMapIndexedIterable")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Mc */
    public static final <R> List<R> m141135Mc(float[] fArr, InterfaceC39214p<? super Integer, ? super Float, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int length = fArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), Float.valueOf(fArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Md */
    public static final <T, R> R m141136Md(@NotNull T[] tArr, R r11, @NotNull InterfaceC39214p<? super T, ? super R, ? extends R> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140913Fe = m140913Fe(tArr); iM140913Fe >= 0; iM140913Fe--) {
            r11 = operation.invoke(tArr[iM140913Fe], r11);
        }
        return r11;
    }

    @InterfaceC35063f
    /* renamed from: Me */
    public static final int m141137Me(int[] iArr, int i11, InterfaceC39210l<? super Integer, Integer> defaultValue) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= iArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).intValue() : iArr[i11];
    }

    /* renamed from: Mf */
    public static int m141138Mf(@NotNull byte[] bArr, byte b11) {
        C35645f0.m144276p(bArr, "<this>");
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (b11 == bArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    @InterfaceC35063f
    /* renamed from: Mg */
    public static final boolean m141139Mg(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return !(sArr.length == 0);
    }

    /* renamed from: Mh */
    public static short m141140Mh(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length != 0) {
            return sArr[m140945Ge(sArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @NotNull
    /* renamed from: Mi */
    public static final <R, C extends Collection<? super R>> C m141141Mi(@NotNull char[] cArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Character, ? extends R> transform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = cArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            destination.add(transform.invoke(Integer.valueOf(i12), Character.valueOf(cArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Mj */
    public static final <T> float m141142Mj(T[] tArr, InterfaceC39210l<? super T, Float> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(tArr[0]).floatValue();
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(tArr[i11]).floatValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Mk */
    public static final <R> R m141143Mk(int[] iArr, Comparator<? super R> comparator, InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Integer.valueOf(iArr[0]));
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                Object obj2 = (R) selector.invoke(Integer.valueOf(iArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minByOrThrow")
    /* renamed from: Ml */
    public static final <R extends Comparable<? super R>> byte m141144Ml(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        byte b11 = bArr[0];
        int iM142388ze = m142388ze(bArr);
        if (iM142388ze != 0) {
            R rInvoke = selector.invoke(Byte.valueOf(b11));
            int i11 = 1;
            if (1 <= iM142388ze) {
                while (true) {
                    byte b12 = bArr[i11];
                    R rInvoke2 = selector.invoke(Byte.valueOf(b12));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        b11 = b12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM142388ze) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return b11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Mm */
    public static final Double m141145Mm(short[] sArr, InterfaceC39210l<? super Short, Double> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Short.valueOf(sArr[0])).doubleValue();
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Short.valueOf(sArr[i11])).doubleValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Mn */
    public static final Double m141146Mn(@NotNull double[] dArr, @NotNull Comparator<? super Double> comparator) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (dArr.length == 0) {
            return null;
        }
        double d11 = dArr[0];
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                double d12 = dArr[i11];
                if (comparator.compare(Double.valueOf(d11), Double.valueOf(d12)) > 0) {
                    d11 = d12;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(d11);
    }

    @NotNull
    /* renamed from: Mo */
    public static final Pair<List<Byte>, List<Byte>> m141147Mo(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (byte b11 : bArr) {
            if (predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                arrayList.add(Byte.valueOf(b11));
            } else {
                arrayList2.add(Byte.valueOf(b11));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    /* renamed from: Mp */
    public static final short m141148Mp(@NotNull short[] sArr, @NotNull InterfaceC39214p<? super Short, ? super Short, Short> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (sArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sShortValue = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                sShortValue = operation.invoke(Short.valueOf(sShortValue), Short.valueOf(sArr[i11])).shortValue();
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return sShortValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Mq */
    public static final Integer m141149Mq(@NotNull int[] iArr, @NotNull InterfaceC39215q<? super Integer, ? super Integer, ? super Integer, Integer> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140849De = m140849De(iArr);
        if (iM140849De < 0) {
            return null;
        }
        int iIntValue = iArr[iM140849De];
        for (int i11 = iM140849De - 1; i11 >= 0; i11--) {
            iIntValue = operation.invoke(Integer.valueOf(i11), Integer.valueOf(iArr[i11]), Integer.valueOf(iIntValue)).intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Mr */
    public static final <R> List<R> m141150Mr(double[] dArr, R r11, InterfaceC39214p<? super R, ? super Double, ? extends R> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (dArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(dArr.length + 1);
        arrayList.add(r11);
        for (double d11 : dArr) {
            r11 = operation.invoke(r11, Double.valueOf(d11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Ms */
    public static final void m141151Ms(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        m141183Ns(bArr, Random.Default);
    }

    @Nullable
    /* renamed from: Mt */
    public static final <T> T m141152Mt(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        T t11 = null;
        boolean z11 = false;
        for (T t12 : tArr) {
            if (predicate.invoke(t12).booleanValue()) {
                if (z11) {
                    return null;
                }
                z11 = true;
                t11 = t12;
            }
        }
        if (z11) {
            return t11;
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Mu */
    public static void m141153Mu(@NotNull long[] jArr, int i11, int i12) {
        C35645f0.m144276p(jArr, "<this>");
        C35407q.m142933R3(jArr, i11, i12);
        m141953lr(jArr, i11, i12);
    }

    @NotNull
    /* renamed from: Mv */
    public static final List<Integer> m141154Mv(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        C35407q.m142915O3(iArrCopyOf);
        return m142305wr(iArrCopyOf);
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Mw */
    public static final double m141155Mw(long[] jArr, InterfaceC39210l<? super Long, Double> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (long j11 : jArr) {
            dDoubleValue += selector.invoke(Long.valueOf(j11)).doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: Mx */
    public static final List<Short> m141156Mx(@NotNull short[] sArr, int i11) {
        C35645f0.m144276p(sArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (i11 >= sArr.length) {
            return m141447Vy(sArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Short.valueOf(sArr[0]));
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = 0;
        for (short s11 : sArr) {
            arrayList.add(Short.valueOf(s11));
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: My */
    public static final HashSet<Boolean> m141157My(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return (HashSet) m140805By(zArr, new HashSet(C35388j1.m142584j(zArr.length)));
    }

    @NotNull
    /* renamed from: Mz */
    public static final Iterable<C35435z0<Float>> m141158Mz(@NotNull final float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return new C35341a1(new InterfaceC39199a() { // from class: kotlin.collections.t
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C35340a0.m141514Xz(fArr);
            }
        });
    }

    @NotNull
    /* renamed from: N5 */
    public static final InterfaceC36625m<Byte> m141159N5(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return bArr.length == 0 ? SequencesKt__SequencesKt.m149285l() : new k(bArr);
    }

    @NotNull
    /* renamed from: N6 */
    public static final <K, M extends Map<? super K, ? super Boolean>> M m141160N6(@NotNull boolean[] zArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Boolean, ? extends K> keySelector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (boolean z11 : zArr) {
            destination.put(keySelector.invoke(Boolean.valueOf(z11)), Boolean.valueOf(z11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: N7 */
    public static final double m141161N7(double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return dArr[1];
    }

    /* renamed from: N8 */
    public static final int m141162N8(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (int i12 : iArr) {
            if (predicate.invoke(Integer.valueOf(i12)).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @NotNull
    /* renamed from: N9 */
    public static final List<Short> m141163N9(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140945Ge = m140945Ge(sArr); -1 < iM140945Ge; iM140945Ge--) {
            if (!predicate.invoke(Short.valueOf(sArr[iM140945Ge])).booleanValue()) {
                return m141156Mx(sArr, iM140945Ge + 1);
            }
        }
        return C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: NA */
    public static <T, R> List<Pair<T, R>> m141164NA(@NotNull T[] tArr, @NotNull R[] other) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(tArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(tArr[i11], other[i11]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Na */
    public static final <C extends Collection<? super Long>> C m141165Na(@NotNull long[] jArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int length = jArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            long j11 = jArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Long.valueOf(j11)).booleanValue()) {
                destination.add(Long.valueOf(j11));
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Nb */
    public static final Short m141166Nb(short[] sArr, InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = sArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            short s11 = sArr[length];
            if (predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                return Short.valueOf(s11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @InterfaceC38925j(name = "flatMapIndexedIterable")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Nc */
    public static final <R> List<R> m141167Nc(int[] iArr, InterfaceC39214p<? super Integer, ? super Integer, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), Integer.valueOf(iArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    /* renamed from: Nd */
    public static final <R> R m141168Nd(@NotNull short[] sArr, R r11, @NotNull InterfaceC39214p<? super Short, ? super R, ? extends R> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140945Ge = m140945Ge(sArr); iM140945Ge >= 0; iM140945Ge--) {
            r11 = operation.invoke(Short.valueOf(sArr[iM140945Ge]), r11);
        }
        return r11;
    }

    @InterfaceC35063f
    /* renamed from: Ne */
    public static final long m141169Ne(long[] jArr, int i11, InterfaceC39210l<? super Integer, Long> defaultValue) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= jArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).longValue() : jArr[i11];
    }

    /* renamed from: Nf */
    public static final int m141170Nf(@NotNull char[] cArr, char c11) {
        C35645f0.m144276p(cArr, "<this>");
        int length = cArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (c11 == cArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    @InterfaceC35063f
    /* renamed from: Ng */
    public static final boolean m141171Ng(boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return !(zArr.length == 0);
    }

    /* renamed from: Nh */
    public static final short m141172Nh(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                short s11 = sArr[length];
                if (!predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    length = i11;
                } else {
                    return s11;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: Ni */
    public static final <R, C extends Collection<? super R>> C m141173Ni(@NotNull double[] dArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Double, ? extends R> transform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = dArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            destination.add(transform.invoke(Integer.valueOf(i12), Double.valueOf(dArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Nj */
    public static final float m141174Nj(short[] sArr, InterfaceC39210l<? super Short, Float> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Short.valueOf(sArr[0])).floatValue();
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Short.valueOf(sArr[i11])).floatValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Nk */
    public static final <R> R m141175Nk(long[] jArr, Comparator<? super R> comparator, InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Long.valueOf(jArr[0]));
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                Object obj2 = (R) selector.invoke(Long.valueOf(jArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minByOrThrow")
    /* renamed from: Nl */
    public static final <R extends Comparable<? super R>> char m141176Nl(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        char c11 = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        if (iM140753Ae != 0) {
            R rInvoke = selector.invoke(Character.valueOf(c11));
            int i11 = 1;
            if (1 <= iM140753Ae) {
                while (true) {
                    char c12 = cArr[i11];
                    R rInvoke2 = selector.invoke(Character.valueOf(c12));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        c11 = c12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140753Ae) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return c11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Nm */
    public static final Double m141177Nm(boolean[] zArr, InterfaceC39210l<? super Boolean, Double> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Boolean.valueOf(zArr[0])).doubleValue();
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Boolean.valueOf(zArr[i11])).doubleValue());
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Nn */
    public static final Float m141178Nn(@NotNull float[] fArr, @NotNull Comparator<? super Float> comparator) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (fArr.length == 0) {
            return null;
        }
        float f11 = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                float f12 = fArr[i11];
                if (comparator.compare(Float.valueOf(f11), Float.valueOf(f12)) > 0) {
                    f11 = f12;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(f11);
    }

    @NotNull
    /* renamed from: No */
    public static final Pair<List<Character>, List<Character>> m141179No(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (char c11 : cArr) {
            if (predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                arrayList.add(Character.valueOf(c11));
            } else {
                arrayList2.add(Character.valueOf(c11));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    /* renamed from: Np */
    public static final boolean m141180Np(@NotNull boolean[] zArr, @NotNull InterfaceC39214p<? super Boolean, ? super Boolean, Boolean> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (zArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        boolean zBooleanValue = zArr[0];
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                zBooleanValue = operation.invoke(Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[i11])).booleanValue();
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return zBooleanValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Nq */
    public static final Long m141181Nq(@NotNull long[] jArr, @NotNull InterfaceC39215q<? super Integer, ? super Long, ? super Long, Long> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140881Ee = m140881Ee(jArr);
        if (iM140881Ee < 0) {
            return null;
        }
        long jLongValue = jArr[iM140881Ee];
        for (int i11 = iM140881Ee - 1; i11 >= 0; i11--) {
            jLongValue = operation.invoke(Integer.valueOf(i11), Long.valueOf(jArr[i11]), Long.valueOf(jLongValue)).longValue();
        }
        return Long.valueOf(jLongValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Nr */
    public static final <R> List<R> m141182Nr(float[] fArr, R r11, InterfaceC39214p<? super R, ? super Float, ? extends R> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (fArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(fArr.length + 1);
        arrayList.add(r11);
        for (float f11 : fArr) {
            r11 = operation.invoke(r11, Float.valueOf(f11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Ns */
    public static final void m141183Ns(@NotNull byte[] bArr, @NotNull Random random) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(random, "random");
        for (int iM142388ze = m142388ze(bArr); iM142388ze > 0; iM142388ze--) {
            int iNextInt = random.nextInt(iM142388ze + 1);
            byte b11 = bArr[iM142388ze];
            bArr[iM142388ze] = bArr[iNextInt];
            bArr[iNextInt] = b11;
        }
    }

    @Nullable
    /* renamed from: Nt */
    public static final Short m141184Nt(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length == 1) {
            return Short.valueOf(sArr[0]);
        }
        return null;
    }

    /* renamed from: Nu */
    public static final <T extends Comparable<? super T>> void m141185Nu(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        C35407q.m143016h4(tArr, C3132g.m5196x());
    }

    @NotNull
    /* renamed from: Nv */
    public static final List<Long> m141186Nv(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        C35407q.m142927Q3(jArrCopyOf);
        return m142337xr(jArrCopyOf);
    }

    @InterfaceC38925j(name = "sumOfDouble")
    /* renamed from: Nw */
    public static final double m141187Nw(@NotNull Double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        double dDoubleValue = 0.0d;
        for (Double d11 : dArr) {
            dDoubleValue += d11.doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: Nx */
    public static final List<Boolean> m141188Nx(@NotNull boolean[] zArr, int i11) {
        C35645f0.m144276p(zArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        if (i11 >= zArr.length) {
            return m141480Wy(zArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Boolean.valueOf(zArr[0]));
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = 0;
        for (boolean z11 : zArr) {
            arrayList.add(Boolean.valueOf(z11));
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ny */
    public static final int[] m141189Ny(@NotNull Integer[] numArr) {
        C35645f0.m144276p(numArr, "<this>");
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = numArr[i11].intValue();
        }
        return iArr;
    }

    @NotNull
    /* renamed from: Nz */
    public static final Iterable<C35435z0<Integer>> m141190Nz(@NotNull final int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return new C35341a1(new InterfaceC39199a() { // from class: kotlin.collections.y
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C35340a0.m141448Vz(iArr);
            }
        });
    }

    @NotNull
    /* renamed from: O5 */
    public static final InterfaceC36625m<Character> m141191O5(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return cArr.length == 0 ? SequencesKt__SequencesKt.m149285l() : new r(cArr);
    }

    @NotNull
    /* renamed from: O6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m141192O6(@NotNull boolean[] zArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Boolean, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Boolean, ? extends V> valueTransform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (boolean z11 : zArr) {
            destination.put(keySelector.invoke(Boolean.valueOf(z11)), valueTransform.invoke(Boolean.valueOf(z11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: O7 */
    public static final float m141193O7(float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return fArr[1];
    }

    @InterfaceC35063f
    /* renamed from: O8 */
    public static final int m141194O8(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return jArr.length;
    }

    @NotNull
    /* renamed from: O9 */
    public static final List<Boolean> m141195O9(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140977He = m140977He(zArr); -1 < iM140977He; iM140977He--) {
            if (!predicate.invoke(Boolean.valueOf(zArr[iM140977He])).booleanValue()) {
                return m141188Nx(zArr, iM140977He + 1);
            }
        }
        return C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: OA */
    public static final <T, R, V> List<V> m141196OA(@NotNull T[] tArr, @NotNull R[] other, @NotNull InterfaceC39214p<? super T, ? super R, ? extends V> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(tArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(tArr[i11], other[i11]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Oa */
    public static final <T, C extends Collection<? super T>> C m141197Oa(@NotNull T[] tArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int length = tArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            T t11 = tArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), t11).booleanValue()) {
                destination.add(t11);
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    /* renamed from: Ob */
    public static byte m141198Ob(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length != 0) {
            return bArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC38925j(name = "flatMapIndexedIterable")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Oc */
    public static final <R> List<R> m141199Oc(long[] jArr, InterfaceC39214p<? super Integer, ? super Long, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int length = jArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), Long.valueOf(jArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    /* renamed from: Od */
    public static final <R> R m141200Od(@NotNull boolean[] zArr, R r11, @NotNull InterfaceC39214p<? super Boolean, ? super R, ? extends R> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140977He = m140977He(zArr); iM140977He >= 0; iM140977He--) {
            r11 = operation.invoke(Boolean.valueOf(zArr[iM140977He]), r11);
        }
        return r11;
    }

    @InterfaceC35063f
    /* renamed from: Oe */
    public static final <T> T m141201Oe(T[] tArr, int i11, InterfaceC39210l<? super Integer, ? extends T> defaultValue) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= tArr.length) ? defaultValue.invoke(Integer.valueOf(i11)) : tArr[i11];
    }

    @InterfaceC35700o(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'indexOfFirst { it == element }' instead to continue using this behavior, or '.asList().indexOf(element: T)' to get the same search behavior as in a list.", replaceWith = @InterfaceC36765z0(expression = "indexOfFirst { it == element }", imports = {}))
    @InterfaceC35703p(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    /* renamed from: Of */
    public static final /* synthetic */ int m141202Of(double[] dArr, double d11) {
        C35645f0.m144276p(dArr, "<this>");
        int length = dArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (d11 == dArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Og */
    public static final <A extends Appendable> A m141203Og(@NotNull byte[] bArr, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Byte, ? extends CharSequence> interfaceC39210l) throws IOException {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(buffer, "buffer");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (byte b11 : bArr) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            if (interfaceC39210l != null) {
                buffer.append(interfaceC39210l.invoke(Byte.valueOf(b11)));
            } else {
                buffer.append(String.valueOf((int) b11));
            }
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* renamed from: Oh */
    public static final boolean m141204Oh(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        if (zArr.length != 0) {
            return zArr[m140977He(zArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @NotNull
    /* renamed from: Oi */
    public static final <R, C extends Collection<? super R>> C m141205Oi(@NotNull float[] fArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Float, ? extends R> transform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = fArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            destination.add(transform.invoke(Integer.valueOf(i12), Float.valueOf(fArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Oj */
    public static final float m141206Oj(boolean[] zArr, InterfaceC39210l<? super Boolean, Float> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Boolean.valueOf(zArr[0])).floatValue();
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Boolean.valueOf(zArr[i11])).floatValue());
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Ok */
    public static final <T, R> R m141207Ok(T[] tArr, Comparator<? super R> comparator, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(tArr[0]);
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                Object obj2 = (R) selector.invoke(tArr[i11]);
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minByOrThrow")
    /* renamed from: Ol */
    public static final <R extends Comparable<? super R>> double m141208Ol(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double d11 = dArr[0];
        int iM140785Be = m140785Be(dArr);
        if (iM140785Be != 0) {
            R rInvoke = selector.invoke(Double.valueOf(d11));
            int i11 = 1;
            if (1 <= iM140785Be) {
                while (true) {
                    double d12 = dArr[i11];
                    R rInvoke2 = selector.invoke(Double.valueOf(d12));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        d11 = d12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140785Be) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return d11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Om */
    public static final Float m141209Om(byte[] bArr, InterfaceC39210l<? super Byte, Float> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Byte.valueOf(bArr[0])).floatValue();
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Byte.valueOf(bArr[i11])).floatValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: On */
    public static final Integer m141210On(@NotNull int[] iArr, @NotNull Comparator<? super Integer> comparator) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (iArr.length == 0) {
            return null;
        }
        int i11 = iArr[0];
        int iM140849De = m140849De(iArr);
        int i12 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int i13 = iArr[i12];
                if (comparator.compare(Integer.valueOf(i11), Integer.valueOf(i13)) > 0) {
                    i11 = i13;
                }
                if (i12 == iM140849De) {
                    break;
                }
                i12++;
            }
        }
        return Integer.valueOf(i11);
    }

    @NotNull
    /* renamed from: Oo */
    public static final Pair<List<Double>, List<Double>> m141211Oo(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (double d11 : dArr) {
            if (predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                arrayList.add(Double.valueOf(d11));
            } else {
                arrayList2.add(Double.valueOf(d11));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    /* renamed from: Op */
    public static final byte m141212Op(@NotNull byte[] bArr, @NotNull InterfaceC39215q<? super Integer, ? super Byte, ? super Byte, Byte> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (bArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bByteValue = bArr[0];
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                bByteValue = operation.invoke(Integer.valueOf(i11), Byte.valueOf(bByteValue), Byte.valueOf(bArr[i11])).byteValue();
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return bByteValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Oq */
    public static final <S, T extends S> S m141213Oq(@NotNull T[] tArr, @NotNull InterfaceC39215q<? super Integer, ? super T, ? super S, ? extends S> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140913Fe = m140913Fe(tArr);
        if (iM140913Fe < 0) {
            return null;
        }
        S sInvoke = (S) tArr[iM140913Fe];
        for (int i11 = iM140913Fe - 1; i11 >= 0; i11--) {
            sInvoke = operation.invoke(Integer.valueOf(i11), (Object) tArr[i11], sInvoke);
        }
        return sInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Or */
    public static final <R> List<R> m141214Or(int[] iArr, R r11, InterfaceC39214p<? super R, ? super Integer, ? extends R> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (iArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(iArr.length + 1);
        arrayList.add(r11);
        for (int i11 : iArr) {
            r11 = operation.invoke(r11, Integer.valueOf(i11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Os */
    public static final void m141215Os(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        m141247Ps(cArr, Random.Default);
    }

    @Nullable
    /* renamed from: Ot */
    public static final Short m141216Ot(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Short shValueOf = null;
        boolean z11 = false;
        for (short s11 : sArr) {
            if (predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                if (z11) {
                    return null;
                }
                shValueOf = Short.valueOf(s11);
                z11 = true;
            }
        }
        if (z11) {
            return shValueOf;
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Ou */
    public static final <T extends Comparable<? super T>> void m141217Ou(@NotNull T[] tArr, int i11, int i12) {
        C35645f0.m144276p(tArr, "<this>");
        C35407q.m143021i4(tArr, C3132g.m5196x(), i11, i12);
    }

    @NotNull
    /* renamed from: Ov */
    public static final <T extends Comparable<? super T>> List<T> m141218Ov(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return m141477Wv(tArr, C3132g.m5196x());
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Ow */
    public static final <T> double m141219Ow(T[] tArr, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (T t11 : tArr) {
            dDoubleValue += selector.invoke(t11).doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: Ox */
    public static final List<Byte> m141220Ox(@NotNull byte[] bArr, int i11) {
        C35645f0.m144276p(bArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int length = bArr.length;
        if (i11 >= length) {
            return m141221Oy(bArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Byte.valueOf(bArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = length - i11; i12 < length; i12++) {
            arrayList.add(Byte.valueOf(bArr[i12]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Oy */
    public static List<Byte> m141221Oy(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        int length = bArr.length;
        return length != 0 ? length != 1 ? m141546Yy(bArr) : C35378g0.m142517l(Byte.valueOf(bArr[0])) : C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: Oz */
    public static final Iterable<C35435z0<Long>> m141222Oz(@NotNull final long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return new C35341a1(new InterfaceC39199a() { // from class: kotlin.collections.v
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C35340a0.m141481Wz(jArr);
            }
        });
    }

    @NotNull
    /* renamed from: P5 */
    public static final InterfaceC36625m<Double> m141223P5(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return dArr.length == 0 ? SequencesKt__SequencesKt.m149285l() : new p(dArr);
    }

    @NotNull
    /* renamed from: P6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m141224P6(@NotNull byte[] bArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Byte, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (byte b11 : bArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Byte.valueOf(b11));
            destination.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: P7 */
    public static final int m141225P7(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return iArr[1];
    }

    /* renamed from: P8 */
    public static final int m141226P8(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (long j11 : jArr) {
            if (predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @NotNull
    /* renamed from: P9 */
    public static final List<Byte> m141227P9(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (byte b11 : bArr) {
            if (z11) {
                arrayList.add(Byte.valueOf(b11));
            } else if (!predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                arrayList.add(Byte.valueOf(b11));
                z11 = true;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: PA */
    public static final <R> List<Pair<Short, R>> m141228PA(@NotNull short[] sArr, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(other, "other");
        int length = sArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(C35632j1.m144207a(Short.valueOf(sArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Pa */
    public static final <C extends Collection<? super Short>> C m141229Pa(@NotNull short[] sArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int length = sArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            short s11 = sArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Short.valueOf(s11)).booleanValue()) {
                destination.add(Short.valueOf(s11));
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    /* renamed from: Pb */
    public static final byte m141230Pb(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (byte b11 : bArr) {
            if (predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                return b11;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC38925j(name = "flatMapIndexedIterable")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Pc */
    public static final <T, R> List<R> m141231Pc(T[] tArr, InterfaceC39214p<? super Integer, ? super T, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), tArr[i11]));
            i11++;
            i12++;
        }
        return arrayList;
    }

    /* renamed from: Pd */
    public static final <R> R m141232Pd(@NotNull byte[] bArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super Byte, ? super R, ? extends R> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM142388ze = m142388ze(bArr); iM142388ze >= 0; iM142388ze--) {
            r11 = operation.invoke(Integer.valueOf(iM142388ze), Byte.valueOf(bArr[iM142388ze]), r11);
        }
        return r11;
    }

    @InterfaceC35063f
    /* renamed from: Pe */
    public static final short m141233Pe(short[] sArr, int i11, InterfaceC39210l<? super Integer, Short> defaultValue) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= sArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).shortValue() : sArr[i11];
    }

    @InterfaceC35700o(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'indexOfFirst { it == element }' instead to continue using this behavior, or '.asList().indexOf(element: T)' to get the same search behavior as in a list.", replaceWith = @InterfaceC36765z0(expression = "indexOfFirst { it == element }", imports = {}))
    @InterfaceC35703p(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    /* renamed from: Pf */
    public static final /* synthetic */ int m141234Pf(float[] fArr, float f11) {
        C35645f0.m144276p(fArr, "<this>");
        int length = fArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (f11 == fArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Pg */
    public static final <A extends Appendable> A m141235Pg(@NotNull char[] cArr, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Character, ? extends CharSequence> interfaceC39210l) throws IOException {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(buffer, "buffer");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (char c11 : cArr) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            if (interfaceC39210l != null) {
                buffer.append(interfaceC39210l.invoke(Character.valueOf(c11)));
            } else {
                buffer.append(c11);
            }
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* renamed from: Ph */
    public static final boolean m141236Ph(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                boolean z11 = zArr[length];
                if (!predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    length = i11;
                } else {
                    return z11;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: Pi */
    public static final <R, C extends Collection<? super R>> C m141237Pi(@NotNull int[] iArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Integer, ? extends R> transform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            destination.add(transform.invoke(Integer.valueOf(i12), Integer.valueOf(iArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Pj */
    public static final <R extends Comparable<? super R>> R m141238Pj(byte[] bArr, InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Byte.valueOf(bArr[0]));
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                R rInvoke2 = selector.invoke(Byte.valueOf(bArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Pk */
    public static final <R> R m141239Pk(short[] sArr, Comparator<? super R> comparator, InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Short.valueOf(sArr[0]));
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                Object obj2 = (R) selector.invoke(Short.valueOf(sArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minByOrThrow")
    /* renamed from: Pl */
    public static final <R extends Comparable<? super R>> float m141240Pl(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float f11 = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        if (iM140817Ce != 0) {
            R rInvoke = selector.invoke(Float.valueOf(f11));
            int i11 = 1;
            if (1 <= iM140817Ce) {
                while (true) {
                    float f12 = fArr[i11];
                    R rInvoke2 = selector.invoke(Float.valueOf(f12));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        f11 = f12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140817Ce) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return f11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Pm */
    public static final Float m141241Pm(char[] cArr, InterfaceC39210l<? super Character, Float> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Character.valueOf(cArr[0])).floatValue();
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Character.valueOf(cArr[i11])).floatValue());
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Pn */
    public static final Long m141242Pn(@NotNull long[] jArr, @NotNull Comparator<? super Long> comparator) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (jArr.length == 0) {
            return null;
        }
        long j11 = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long j12 = jArr[i11];
                if (comparator.compare(Long.valueOf(j11), Long.valueOf(j12)) > 0) {
                    j11 = j12;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Long.valueOf(j11);
    }

    @NotNull
    /* renamed from: Po */
    public static final Pair<List<Float>, List<Float>> m141243Po(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (float f11 : fArr) {
            if (predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                arrayList.add(Float.valueOf(f11));
            } else {
                arrayList2.add(Float.valueOf(f11));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    /* renamed from: Pp */
    public static final char m141244Pp(@NotNull char[] cArr, @NotNull InterfaceC39215q<? super Integer, ? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (cArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        char cCharValue = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                cCharValue = operation.invoke(Integer.valueOf(i11), Character.valueOf(cCharValue), Character.valueOf(cArr[i11])).charValue();
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return cCharValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Pq */
    public static final Short m141245Pq(@NotNull short[] sArr, @NotNull InterfaceC39215q<? super Integer, ? super Short, ? super Short, Short> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140945Ge = m140945Ge(sArr);
        if (iM140945Ge < 0) {
            return null;
        }
        short sShortValue = sArr[iM140945Ge];
        for (int i11 = iM140945Ge - 1; i11 >= 0; i11--) {
            sShortValue = operation.invoke(Integer.valueOf(i11), Short.valueOf(sArr[i11]), Short.valueOf(sShortValue)).shortValue();
        }
        return Short.valueOf(sShortValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Pr */
    public static final <R> List<R> m141246Pr(long[] jArr, R r11, InterfaceC39214p<? super R, ? super Long, ? extends R> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (jArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(jArr.length + 1);
        arrayList.add(r11);
        for (long j11 : jArr) {
            r11 = operation.invoke(r11, Long.valueOf(j11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Ps */
    public static final void m141247Ps(@NotNull char[] cArr, @NotNull Random random) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(random, "random");
        for (int iM140753Ae = m140753Ae(cArr); iM140753Ae > 0; iM140753Ae--) {
            int iNextInt = random.nextInt(iM140753Ae + 1);
            char c11 = cArr[iM140753Ae];
            cArr[iM140753Ae] = cArr[iNextInt];
            cArr[iNextInt] = c11;
        }
    }

    @NotNull
    /* renamed from: Pt */
    public static final List<Byte> m141248Pt(@NotNull byte[] bArr, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf(bArr[it.next().intValue()]));
        }
        return arrayList;
    }

    /* renamed from: Pu */
    public static final void m141249Pu(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length > 1) {
            C35407q.m142961W3(sArr);
            m142049or(sArr);
        }
    }

    @NotNull
    /* renamed from: Pv */
    public static final List<Short> m141250Pv(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        C35407q.m142961W3(sArrCopyOf);
        return m142401zr(sArrCopyOf);
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Pw */
    public static final double m141251Pw(short[] sArr, InterfaceC39210l<? super Short, Double> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (short s11 : sArr) {
            dDoubleValue += selector.invoke(Short.valueOf(s11)).doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: Px */
    public static final List<Character> m141252Px(@NotNull char[] cArr, int i11) {
        C35645f0.m144276p(cArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int length = cArr.length;
        if (i11 >= length) {
            return m141253Py(cArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Character.valueOf(cArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = length - i11; i12 < length; i12++) {
            arrayList.add(Character.valueOf(cArr[i12]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Py */
    public static List<Character> m141253Py(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        int length = cArr.length;
        return length != 0 ? length != 1 ? m141579Zy(cArr) : C35378g0.m142517l(Character.valueOf(cArr[0])) : C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: Pz */
    public static <T> Iterable<C35435z0<T>> m141254Pz(@NotNull final T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return new C35341a1(new InterfaceC39199a() { // from class: kotlin.collections.x
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C35340a0.m141350Sz(tArr);
            }
        });
    }

    @NotNull
    /* renamed from: Q5 */
    public static final InterfaceC36625m<Float> m141255Q5(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return fArr.length == 0 ? SequencesKt__SequencesKt.m149285l() : new o(fArr);
    }

    @NotNull
    /* renamed from: Q6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m141256Q6(@NotNull char[] cArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Character, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (char c11 : cArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Character.valueOf(c11));
            destination.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: Q7 */
    public static final long m141257Q7(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return jArr[1];
    }

    @InterfaceC35063f
    /* renamed from: Q8 */
    public static final <T> int m141258Q8(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return tArr.length;
    }

    @NotNull
    /* renamed from: Q9 */
    public static final List<Character> m141259Q9(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (char c11 : cArr) {
            if (z11) {
                arrayList.add(Character.valueOf(c11));
            } else if (!predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                arrayList.add(Character.valueOf(c11));
                z11 = true;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: QA */
    public static final <R, V> List<V> m141260QA(@NotNull short[] sArr, @NotNull Iterable<? extends R> other, @NotNull InterfaceC39214p<? super Short, ? super R, ? extends V> transform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int length = sArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(transform.invoke(Short.valueOf(sArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Qa */
    public static final <C extends Collection<? super Boolean>> C m141261Qa(@NotNull boolean[] zArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int length = zArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            boolean z11 = zArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Boolean.valueOf(z11)).booleanValue()) {
                destination.add(Boolean.valueOf(z11));
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    /* renamed from: Qb */
    public static final char m141262Qb(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length != 0) {
            return cArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC38925j(name = "flatMapIndexedIterable")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Qc */
    public static final <R> List<R> m141263Qc(short[] sArr, InterfaceC39214p<? super Integer, ? super Short, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int length = sArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), Short.valueOf(sArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    /* renamed from: Qd */
    public static final <R> R m141264Qd(@NotNull char[] cArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super Character, ? super R, ? extends R> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140753Ae = m140753Ae(cArr); iM140753Ae >= 0; iM140753Ae--) {
            r11 = operation.invoke(Integer.valueOf(iM140753Ae), Character.valueOf(cArr[iM140753Ae]), r11);
        }
        return r11;
    }

    @InterfaceC35063f
    /* renamed from: Qe */
    public static final boolean m141265Qe(boolean[] zArr, int i11, InterfaceC39210l<? super Integer, Boolean> defaultValue) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= zArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).booleanValue() : zArr[i11];
    }

    /* renamed from: Qf */
    public static int m141266Qf(@NotNull int[] iArr, int i11) {
        C35645f0.m144276p(iArr, "<this>");
        int length = iArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (i11 == iArr[i12]) {
                return i12;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Qg */
    public static final <A extends Appendable> A m141267Qg(@NotNull double[] dArr, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Double, ? extends CharSequence> interfaceC39210l) throws IOException {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(buffer, "buffer");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (double d11 : dArr) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            if (interfaceC39210l != null) {
                buffer.append(interfaceC39210l.invoke(Double.valueOf(d11)));
            } else {
                buffer.append(String.valueOf(d11));
            }
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* renamed from: Qh */
    public static int m141268Qh(@NotNull byte[] bArr, byte b11) {
        C35645f0.m144276p(bArr, "<this>");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (b11 == bArr[length]) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Qi */
    public static final <R, C extends Collection<? super R>> C m141269Qi(@NotNull long[] jArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Long, ? extends R> transform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = jArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            destination.add(transform.invoke(Integer.valueOf(i12), Long.valueOf(jArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Qj */
    public static final <R extends Comparable<? super R>> R m141270Qj(char[] cArr, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Character.valueOf(cArr[0]));
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                R rInvoke2 = selector.invoke(Character.valueOf(cArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Qk */
    public static final <R> R m141271Qk(boolean[] zArr, Comparator<? super R> comparator, InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Boolean.valueOf(zArr[0]));
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                Object obj2 = (R) selector.invoke(Boolean.valueOf(zArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minByOrThrow")
    /* renamed from: Ql */
    public static final <R extends Comparable<? super R>> int m141272Ql(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i11 = iArr[0];
        int iM140849De = m140849De(iArr);
        if (iM140849De != 0) {
            R rInvoke = selector.invoke(Integer.valueOf(i11));
            int i12 = 1;
            if (1 <= iM140849De) {
                while (true) {
                    int i13 = iArr[i12];
                    R rInvoke2 = selector.invoke(Integer.valueOf(i13));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        i11 = i13;
                        rInvoke = rInvoke2;
                    }
                    if (i12 == iM140849De) {
                        break;
                    }
                    i12++;
                }
            }
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Qm */
    public static final Float m141273Qm(double[] dArr, InterfaceC39210l<? super Double, Float> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Double.valueOf(dArr[0])).floatValue();
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Double.valueOf(dArr[i11])).floatValue());
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Qn */
    public static final <T> T m141274Qn(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (tArr.length == 0) {
            return null;
        }
        T t11 = tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                T t12 = tArr[i11];
                if (comparator.compare(t11, t12) > 0) {
                    t11 = t12;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return t11;
    }

    @NotNull
    /* renamed from: Qo */
    public static final Pair<List<Integer>, List<Integer>> m141275Qo(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 : iArr) {
            if (predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                arrayList.add(Integer.valueOf(i11));
            } else {
                arrayList2.add(Integer.valueOf(i11));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    /* renamed from: Qp */
    public static final double m141276Qp(@NotNull double[] dArr, @NotNull InterfaceC39215q<? super Integer, ? super Double, ? super Double, Double> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (dArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        double dDoubleValue = dArr[0];
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                dDoubleValue = operation.invoke(Integer.valueOf(i11), Double.valueOf(dDoubleValue), Double.valueOf(dArr[i11])).doubleValue();
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Qq */
    public static final Boolean m141277Qq(@NotNull boolean[] zArr, @NotNull InterfaceC39214p<? super Boolean, ? super Boolean, Boolean> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140977He = m140977He(zArr);
        if (iM140977He < 0) {
            return null;
        }
        boolean zBooleanValue = zArr[iM140977He];
        for (int i11 = iM140977He - 1; i11 >= 0; i11--) {
            zBooleanValue = operation.invoke(Boolean.valueOf(zArr[i11]), Boolean.valueOf(zBooleanValue)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: Qr */
    public static final <T, R> List<R> m141278Qr(@NotNull T[] tArr, R r11, @NotNull InterfaceC39214p<? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (tArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r11);
        for (AbstractC0000a.a aVar : tArr) {
            r11 = operation.invoke(r11, aVar);
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Qs */
    public static final void m141279Qs(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        m141311Rs(dArr, Random.Default);
    }

    @NotNull
    /* renamed from: Qt */
    public static final List<Byte> m141280Qt(@NotNull byte[] bArr, @NotNull C41568l indices) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : C35407q.m143042n(C35407q.m143003f1(bArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1));
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Qu */
    public static final void m141281Qu(@NotNull short[] sArr, int i11, int i12) {
        C35645f0.m144276p(sArr, "<this>");
        C35407q.m142966X3(sArr, i11, i12);
        m142081pr(sArr, i11, i12);
    }

    @NotNull
    /* renamed from: Qv */
    public static final List<Byte> m141282Qv(@NotNull byte[] bArr, @NotNull Comparator<? super Byte> comparator) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Byte[] bArrM142910N4 = C35407q.m142910N4(bArr);
        C35407q.m143016h4(bArrM142910N4, comparator);
        return C35407q.m143078t(bArrM142910N4);
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Qw */
    public static final double m141283Qw(boolean[] zArr, InterfaceC39210l<? super Boolean, Double> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (boolean z11 : zArr) {
            dDoubleValue += selector.invoke(Boolean.valueOf(z11)).doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: Qx */
    public static final List<Double> m141284Qx(@NotNull double[] dArr, int i11) {
        C35645f0.m144276p(dArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int length = dArr.length;
        if (i11 >= length) {
            return m141285Qy(dArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Double.valueOf(dArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = length - i11; i12 < length; i12++) {
            arrayList.add(Double.valueOf(dArr[i12]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Qy */
    public static List<Double> m141285Qy(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        int length = dArr.length;
        return length != 0 ? length != 1 ? m141613az(dArr) : C35378g0.m142517l(Double.valueOf(dArr[0])) : C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: Qz */
    public static final Iterable<C35435z0<Short>> m141286Qz(@NotNull final short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return new C35341a1(new InterfaceC39199a() { // from class: kotlin.collections.s
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C35340a0.m141415Uz(sArr);
            }
        });
    }

    @NotNull
    /* renamed from: R5 */
    public static final InterfaceC36625m<Integer> m141287R5(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return iArr.length == 0 ? SequencesKt__SequencesKt.m149285l() : new m(iArr);
    }

    @NotNull
    /* renamed from: R6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m141288R6(@NotNull double[] dArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Double, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (double d11 : dArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Double.valueOf(d11));
            destination.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: R7 */
    public static final <T> T m141289R7(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return tArr[1];
    }

    /* renamed from: R8 */
    public static final <T> int m141290R8(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (T t11 : tArr) {
            if (predicate.invoke(t11).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @NotNull
    /* renamed from: R9 */
    public static final List<Double> m141291R9(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (double d11 : dArr) {
            if (z11) {
                arrayList.add(Double.valueOf(d11));
            } else if (!predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                arrayList.add(Double.valueOf(d11));
                z11 = true;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: RA */
    public static final <R> List<Pair<Short, R>> m141292RA(@NotNull short[] sArr, @NotNull R[] other) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(sArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            short s11 = sArr[i11];
            arrayList.add(C35632j1.m144207a(Short.valueOf(s11), other[i11]));
        }
        return arrayList;
    }

    /* renamed from: Ra */
    public static final /* synthetic */ <R> List<R> m141293Ra(Object[] objArr) {
        C35645f0.m144276p(objArr, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            C35645f0.m144285y(3, "R");
            if (C0264s.m968a(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: Rb */
    public static final char m141294Rb(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (char c11 : cArr) {
            if (predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                return c11;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC38925j(name = "flatMapIndexedIterable")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Rc */
    public static final <R> List<R> m141295Rc(boolean[] zArr, InterfaceC39214p<? super Integer, ? super Boolean, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int length = zArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), Boolean.valueOf(zArr[i11])));
            i11++;
            i12++;
        }
        return arrayList;
    }

    /* renamed from: Rd */
    public static final <R> R m141296Rd(@NotNull double[] dArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super Double, ? super R, ? extends R> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140785Be = m140785Be(dArr); iM140785Be >= 0; iM140785Be--) {
            r11 = operation.invoke(Integer.valueOf(iM140785Be), Double.valueOf(dArr[iM140785Be]), r11);
        }
        return r11;
    }

    @Nullable
    /* renamed from: Re */
    public static final Boolean m141297Re(@NotNull boolean[] zArr, int i11) {
        C35645f0.m144276p(zArr, "<this>");
        if (i11 < 0 || i11 >= zArr.length) {
            return null;
        }
        return Boolean.valueOf(zArr[i11]);
    }

    /* renamed from: Rf */
    public static int m141298Rf(@NotNull long[] jArr, long j11) {
        C35645f0.m144276p(jArr, "<this>");
        int length = jArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (j11 == jArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Rg */
    public static final <A extends Appendable> A m141299Rg(@NotNull float[] fArr, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Float, ? extends CharSequence> interfaceC39210l) throws IOException {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(buffer, "buffer");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (float f11 : fArr) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            if (interfaceC39210l != null) {
                buffer.append(interfaceC39210l.invoke(Float.valueOf(f11)));
            } else {
                buffer.append(String.valueOf(f11));
            }
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* renamed from: Rh */
    public static final int m141300Rh(@NotNull char[] cArr, char c11) {
        C35645f0.m144276p(cArr, "<this>");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (c11 == cArr[length]) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Ri */
    public static final <T, R, C extends Collection<? super R>> C m141301Ri(@NotNull T[] tArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super T, ? extends R> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = tArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            destination.add(transform.invoke(Integer.valueOf(i12), tArr[i11]));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Rj */
    public static final <R extends Comparable<? super R>> R m141302Rj(double[] dArr, InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Double.valueOf(dArr[0]));
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                R rInvoke2 = selector.invoke(Double.valueOf(dArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Rk */
    public static final Byte m141303Rk(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length == 0) {
            return null;
        }
        byte b11 = bArr[0];
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte b12 = bArr[i11];
                if (b11 < b12) {
                    b11 = b12;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Byte.valueOf(b11);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minByOrThrow")
    /* renamed from: Rl */
    public static final <R extends Comparable<? super R>> long m141304Rl(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        long j11 = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        if (iM140881Ee != 0) {
            R rInvoke = selector.invoke(Long.valueOf(j11));
            int i11 = 1;
            if (1 <= iM140881Ee) {
                while (true) {
                    long j12 = jArr[i11];
                    R rInvoke2 = selector.invoke(Long.valueOf(j12));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        j11 = j12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140881Ee) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return j11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Rm */
    public static final Float m141305Rm(float[] fArr, InterfaceC39210l<? super Float, Float> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Float.valueOf(fArr[0])).floatValue();
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Float.valueOf(fArr[i11])).floatValue());
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Rn */
    public static final Short m141306Rn(@NotNull short[] sArr, @NotNull Comparator<? super Short> comparator) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (sArr.length == 0) {
            return null;
        }
        short s11 = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short s12 = sArr[i11];
                if (comparator.compare(Short.valueOf(s11), Short.valueOf(s12)) > 0) {
                    s11 = s12;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Short.valueOf(s11);
    }

    @NotNull
    /* renamed from: Ro */
    public static final Pair<List<Long>, List<Long>> m141307Ro(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (long j11 : jArr) {
            if (predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                arrayList.add(Long.valueOf(j11));
            } else {
                arrayList2.add(Long.valueOf(j11));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    /* renamed from: Rp */
    public static final float m141308Rp(@NotNull float[] fArr, @NotNull InterfaceC39215q<? super Integer, ? super Float, ? super Float, Float> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (fArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        float fFloatValue = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                fFloatValue = operation.invoke(Integer.valueOf(i11), Float.valueOf(fFloatValue), Float.valueOf(fArr[i11])).floatValue();
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Rq */
    public static final Byte m141309Rq(@NotNull byte[] bArr, @NotNull InterfaceC39214p<? super Byte, ? super Byte, Byte> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM142388ze = m142388ze(bArr);
        if (iM142388ze < 0) {
            return null;
        }
        byte bByteValue = bArr[iM142388ze];
        for (int i11 = iM142388ze - 1; i11 >= 0; i11--) {
            bByteValue = operation.invoke(Byte.valueOf(bArr[i11]), Byte.valueOf(bByteValue)).byteValue();
        }
        return Byte.valueOf(bByteValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Rr */
    public static final <R> List<R> m141310Rr(short[] sArr, R r11, InterfaceC39214p<? super R, ? super Short, ? extends R> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (sArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(sArr.length + 1);
        arrayList.add(r11);
        for (short s11 : sArr) {
            r11 = operation.invoke(r11, Short.valueOf(s11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Rs */
    public static final void m141311Rs(@NotNull double[] dArr, @NotNull Random random) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(random, "random");
        for (int iM140785Be = m140785Be(dArr); iM140785Be > 0; iM140785Be--) {
            int iNextInt = random.nextInt(iM140785Be + 1);
            double d11 = dArr[iM140785Be];
            dArr[iM140785Be] = dArr[iNextInt];
            dArr[iNextInt] = d11;
        }
    }

    @NotNull
    /* renamed from: Rt */
    public static final List<Character> m141312Rt(@NotNull char[] cArr, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(Character.valueOf(cArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ru */
    public static final List<Byte> m141313Ru(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        Byte[] bArrM142910N4 = C35407q.m142910N4(bArr);
        C35407q.m142951U3(bArrM142910N4);
        return C35407q.m143078t(bArrM142910N4);
    }

    @NotNull
    /* renamed from: Rv */
    public static final List<Character> m141314Rv(@NotNull char[] cArr, @NotNull Comparator<? super Character> comparator) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Character[] chArrM142916O4 = C35407q.m142916O4(cArr);
        C35407q.m143016h4(chArrM142916O4, comparator);
        return C35407q.m143078t(chArrM142916O4);
    }

    @InterfaceC38925j(name = "sumOfFloat")
    /* renamed from: Rw */
    public static final float m141315Rw(@NotNull Float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        float fFloatValue = 0.0f;
        for (Float f11 : fArr) {
            fFloatValue += f11.floatValue();
        }
        return fFloatValue;
    }

    @NotNull
    /* renamed from: Rx */
    public static final List<Float> m141316Rx(@NotNull float[] fArr, int i11) {
        C35645f0.m144276p(fArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int length = fArr.length;
        if (i11 >= length) {
            return m141317Ry(fArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Float.valueOf(fArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = length - i11; i12 < length; i12++) {
            arrayList.add(Float.valueOf(fArr[i12]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ry */
    public static List<Float> m141317Ry(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        int length = fArr.length;
        return length != 0 ? length != 1 ? m141644bz(fArr) : C35378g0.m142517l(Float.valueOf(fArr[0])) : C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: Rz */
    public static final Iterable<C35435z0<Boolean>> m141318Rz(@NotNull final boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return new C35341a1(new InterfaceC39199a() { // from class: kotlin.collections.u
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C35340a0.m141580Zz(zArr);
            }
        });
    }

    @NotNull
    /* renamed from: S5 */
    public static InterfaceC36625m<Long> m141319S5(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return jArr.length == 0 ? SequencesKt__SequencesKt.m149285l() : new n(jArr);
    }

    @NotNull
    /* renamed from: S6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m141320S6(@NotNull float[] fArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Float, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (float f11 : fArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Float.valueOf(f11));
            destination.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: S7 */
    public static final short m141321S7(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return sArr[1];
    }

    @InterfaceC35063f
    /* renamed from: S8 */
    public static final int m141322S8(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return sArr.length;
    }

    @NotNull
    /* renamed from: S9 */
    public static final List<Float> m141323S9(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (float f11 : fArr) {
            if (z11) {
                arrayList.add(Float.valueOf(f11));
            } else if (!predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                arrayList.add(Float.valueOf(f11));
                z11 = true;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: SA */
    public static final <R, V> List<V> m141324SA(@NotNull short[] sArr, @NotNull R[] other, @NotNull InterfaceC39214p<? super Short, ? super R, ? extends V> transform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(sArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Short.valueOf(sArr[i11]), other[i11]));
        }
        return arrayList;
    }

    /* renamed from: Sa */
    public static final /* synthetic */ <R, C extends Collection<? super R>> C m141325Sa(Object[] objArr, C destination) {
        C35645f0.m144276p(objArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (Object obj : objArr) {
            C35645f0.m144285y(3, "R");
            if (C0264s.m968a(obj)) {
                destination.add(obj);
            }
        }
        return destination;
    }

    /* renamed from: Sb */
    public static final double m141326Sb(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length != 0) {
            return dArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC38925j(name = "flatMapIndexedIterableTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Sc */
    public static final <R, C extends Collection<? super R>> C m141327Sc(byte[] bArr, C destination, InterfaceC39214p<? super Integer, ? super Byte, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), Byte.valueOf(bArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    /* renamed from: Sd */
    public static final <R> R m141328Sd(@NotNull float[] fArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super Float, ? super R, ? extends R> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140817Ce = m140817Ce(fArr); iM140817Ce >= 0; iM140817Ce--) {
            r11 = operation.invoke(Integer.valueOf(iM140817Ce), Float.valueOf(fArr[iM140817Ce]), r11);
        }
        return r11;
    }

    @Nullable
    /* renamed from: Se */
    public static final Byte m141329Se(@NotNull byte[] bArr, int i11) {
        C35645f0.m144276p(bArr, "<this>");
        if (i11 < 0 || i11 >= bArr.length) {
            return null;
        }
        return Byte.valueOf(bArr[i11]);
    }

    /* renamed from: Sf */
    public static <T> int m141330Sf(@NotNull T[] tArr, T t11) {
        C35645f0.m144276p(tArr, "<this>");
        int i11 = 0;
        if (t11 == null) {
            int length = tArr.length;
            while (i11 < length) {
                if (tArr[i11] == null) {
                    return i11;
                }
                i11++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i11 < length2) {
            if (C35645f0.m144267g(t11, tArr[i11])) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    @NotNull
    /* renamed from: Sg */
    public static final <A extends Appendable> A m141331Sg(@NotNull int[] iArr, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Integer, ? extends CharSequence> interfaceC39210l) throws IOException {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(buffer, "buffer");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (int i13 : iArr) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            if (interfaceC39210l != null) {
                buffer.append(interfaceC39210l.invoke(Integer.valueOf(i13)));
            } else {
                buffer.append(String.valueOf(i13));
            }
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    @InterfaceC35700o(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'indexOfLast { it == element }' instead to continue using this behavior, or '.asList().lastIndexOf(element: T)' to get the same search behavior as in a list.", replaceWith = @InterfaceC36765z0(expression = "indexOfLast { it == element }", imports = {}))
    @InterfaceC35703p(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    /* renamed from: Sh */
    public static final /* synthetic */ int m141332Sh(double[] dArr, double d11) {
        C35645f0.m144276p(dArr, "<this>");
        int length = dArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (d11 == dArr[length]) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Si */
    public static final <R, C extends Collection<? super R>> C m141333Si(@NotNull short[] sArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Short, ? extends R> transform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = sArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            destination.add(transform.invoke(Integer.valueOf(i12), Short.valueOf(sArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Sj */
    public static final <R extends Comparable<? super R>> R m141334Sj(float[] fArr, InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Float.valueOf(fArr[0]));
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                R rInvoke2 = selector.invoke(Float.valueOf(fArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Sk */
    public static final Character m141335Sk(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length == 0) {
            return null;
        }
        char c11 = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                char c12 = cArr[i11];
                if (C35645f0.m144280t(c11, c12) < 0) {
                    c11 = c12;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(c11);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minByOrThrow")
    /* renamed from: Sl */
    public static final <T, R extends Comparable<? super R>> T m141336Sl(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t11 = tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        if (iM140913Fe != 0) {
            R rInvoke = selector.invoke(t11);
            int i11 = 1;
            if (1 <= iM140913Fe) {
                while (true) {
                    T t12 = tArr[i11];
                    R rInvoke2 = selector.invoke(t12);
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        t11 = t12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140913Fe) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Sm */
    public static final Float m141337Sm(int[] iArr, InterfaceC39210l<? super Integer, Float> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Integer.valueOf(iArr[0])).floatValue();
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Integer.valueOf(iArr[i11])).floatValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow")
    /* renamed from: Sn */
    public static final byte m141338Sn(@NotNull byte[] bArr, @NotNull Comparator<? super Byte> comparator) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        byte b11 = bArr[0];
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte b12 = bArr[i11];
                if (comparator.compare(Byte.valueOf(b11), Byte.valueOf(b12)) > 0) {
                    b11 = b12;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return b11;
    }

    @NotNull
    /* renamed from: So */
    public static final <T> Pair<List<T>, List<T>> m141339So(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (T t11 : tArr) {
            if (predicate.invoke(t11).booleanValue()) {
                arrayList.add(t11);
            } else {
                arrayList2.add(t11);
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    /* renamed from: Sp */
    public static final int m141340Sp(@NotNull int[] iArr, @NotNull InterfaceC39215q<? super Integer, ? super Integer, ? super Integer, Integer> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (iArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iIntValue = iArr[0];
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                iIntValue = operation.invoke(Integer.valueOf(i11), Integer.valueOf(iIntValue), Integer.valueOf(iArr[i11])).intValue();
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Sq */
    public static final Character m141341Sq(@NotNull char[] cArr, @NotNull InterfaceC39214p<? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140753Ae = m140753Ae(cArr);
        if (iM140753Ae < 0) {
            return null;
        }
        char cCharValue = cArr[iM140753Ae];
        for (int i11 = iM140753Ae - 1; i11 >= 0; i11--) {
            cCharValue = operation.invoke(Character.valueOf(cArr[i11]), Character.valueOf(cCharValue)).charValue();
        }
        return Character.valueOf(cCharValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Sr */
    public static final <R> List<R> m141342Sr(boolean[] zArr, R r11, InterfaceC39214p<? super R, ? super Boolean, ? extends R> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (zArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(zArr.length + 1);
        arrayList.add(r11);
        for (boolean z11 : zArr) {
            r11 = operation.invoke(r11, Boolean.valueOf(z11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Ss */
    public static final void m141343Ss(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        m141375Ts(fArr, Random.Default);
    }

    @NotNull
    /* renamed from: St */
    public static final List<Character> m141344St(@NotNull char[] cArr, @NotNull C41568l indices) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : C35407q.m143048o(C35407q.m143008g1(cArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1));
    }

    @NotNull
    /* renamed from: Su */
    public static final List<Character> m141345Su(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        Character[] chArrM142916O4 = C35407q.m142916O4(cArr);
        C35407q.m142951U3(chArrM142916O4);
        return C35407q.m143078t(chArrM142916O4);
    }

    @NotNull
    /* renamed from: Sv */
    public static final List<Double> m141346Sv(@NotNull double[] dArr, @NotNull Comparator<? super Double> comparator) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Double[] dArrM142922P4 = C35407q.m142922P4(dArr);
        C35407q.m143016h4(dArrM142922P4, comparator);
        return C35407q.m143078t(dArrM142922P4);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35063f
    /* renamed from: Sw */
    public static final int m141347Sw(byte[] bArr, InterfaceC39210l<? super Byte, Integer> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (byte b11 : bArr) {
            iIntValue += selector.invoke(Byte.valueOf(b11)).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: Sx */
    public static final List<Integer> m141348Sx(@NotNull int[] iArr, int i11) {
        C35645f0.m144276p(iArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int length = iArr.length;
        if (i11 >= length) {
            return m141349Sy(iArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Integer.valueOf(iArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = length - i11; i12 < length; i12++) {
            arrayList.add(Integer.valueOf(iArr[i12]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Sy */
    public static List<Integer> m141349Sy(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        int length = iArr.length;
        return length != 0 ? length != 1 ? m141676cz(iArr) : C35378g0.m142517l(Integer.valueOf(iArr[0])) : C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: T5 */
    public static <T> InterfaceC36625m<T> m141351T5(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return tArr.length == 0 ? SequencesKt__SequencesKt.m149285l() : new j(tArr);
    }

    @NotNull
    /* renamed from: T6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m141352T6(@NotNull int[] iArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Integer, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (int i11 : iArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Integer.valueOf(i11));
            destination.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: T7 */
    public static final boolean m141353T7(boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return zArr[1];
    }

    /* renamed from: T8 */
    public static final int m141354T8(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (short s11 : sArr) {
            if (predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @NotNull
    /* renamed from: T9 */
    public static final List<Integer> m141355T9(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (int i11 : iArr) {
            if (z11) {
                arrayList.add(Integer.valueOf(i11));
            } else if (!predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                arrayList.add(Integer.valueOf(i11));
                z11 = true;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: TA */
    public static final List<Pair<Short, Short>> m141356TA(@NotNull short[] sArr, @NotNull short[] other) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(sArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(Short.valueOf(sArr[i11]), Short.valueOf(other[i11])));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ta */
    public static final List<Byte> m141357Ta(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (byte b11 : bArr) {
            if (!predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                arrayList.add(Byte.valueOf(b11));
            }
        }
        return arrayList;
    }

    /* renamed from: Tb */
    public static final double m141358Tb(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (double d11 : dArr) {
            if (predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                return d11;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC38925j(name = "flatMapIndexedIterableTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Tc */
    public static final <R, C extends Collection<? super R>> C m141359Tc(char[] cArr, C destination, InterfaceC39214p<? super Integer, ? super Character, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = cArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), Character.valueOf(cArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    /* renamed from: Td */
    public static final <R> R m141360Td(@NotNull int[] iArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super Integer, ? super R, ? extends R> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140849De = m140849De(iArr); iM140849De >= 0; iM140849De--) {
            r11 = operation.invoke(Integer.valueOf(iM140849De), Integer.valueOf(iArr[iM140849De]), r11);
        }
        return r11;
    }

    @Nullable
    /* renamed from: Te */
    public static final Character m141361Te(@NotNull char[] cArr, int i11) {
        C35645f0.m144276p(cArr, "<this>");
        if (i11 < 0 || i11 >= cArr.length) {
            return null;
        }
        return Character.valueOf(cArr[i11]);
    }

    /* renamed from: Tf */
    public static int m141362Tf(@NotNull short[] sArr, short s11) {
        C35645f0.m144276p(sArr, "<this>");
        int length = sArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (s11 == sArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Tg */
    public static final <A extends Appendable> A m141363Tg(@NotNull long[] jArr, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Long, ? extends CharSequence> interfaceC39210l) throws IOException {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(buffer, "buffer");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (long j11 : jArr) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            if (interfaceC39210l != null) {
                buffer.append(interfaceC39210l.invoke(Long.valueOf(j11)));
            } else {
                buffer.append(String.valueOf(j11));
            }
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    @InterfaceC35700o(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'indexOfLast { it == element }' instead to continue using this behavior, or '.asList().lastIndexOf(element: T)' to get the same search behavior as in a list.", replaceWith = @InterfaceC36765z0(expression = "indexOfLast { it == element }", imports = {}))
    @InterfaceC35703p(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    /* renamed from: Th */
    public static final /* synthetic */ int m141364Th(float[] fArr, float f11) {
        C35645f0.m144276p(fArr, "<this>");
        int length = fArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (f11 == fArr[length]) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Ti */
    public static final <R, C extends Collection<? super R>> C m141365Ti(@NotNull boolean[] zArr, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Boolean, ? extends R> transform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = zArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            destination.add(transform.invoke(Integer.valueOf(i12), Boolean.valueOf(zArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Tj */
    public static final <R extends Comparable<? super R>> R m141366Tj(int[] iArr, InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Integer.valueOf(iArr[0]));
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                R rInvoke2 = selector.invoke(Integer.valueOf(iArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Tk */
    public static final <T extends Comparable<? super T>> T m141367Tk(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        T t11 = tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                T t12 = tArr[i11];
                if (t11.compareTo(t12) < 0) {
                    t11 = t12;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minByOrThrow")
    /* renamed from: Tl */
    public static final <R extends Comparable<? super R>> short m141368Tl(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        short s11 = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        if (iM140945Ge != 0) {
            R rInvoke = selector.invoke(Short.valueOf(s11));
            int i11 = 1;
            if (1 <= iM140945Ge) {
                while (true) {
                    short s12 = sArr[i11];
                    R rInvoke2 = selector.invoke(Short.valueOf(s12));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        s11 = s12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140945Ge) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Tm */
    public static final Float m141369Tm(long[] jArr, InterfaceC39210l<? super Long, Float> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Long.valueOf(jArr[0])).floatValue();
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Long.valueOf(jArr[i11])).floatValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow")
    /* renamed from: Tn */
    public static final char m141370Tn(@NotNull char[] cArr, @NotNull Comparator<? super Character> comparator) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        char c11 = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                char c12 = cArr[i11];
                if (comparator.compare(Character.valueOf(c11), Character.valueOf(c12)) > 0) {
                    c11 = c12;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return c11;
    }

    @NotNull
    /* renamed from: To */
    public static final Pair<List<Short>, List<Short>> m141371To(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (short s11 : sArr) {
            if (predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                arrayList.add(Short.valueOf(s11));
            } else {
                arrayList2.add(Short.valueOf(s11));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    /* renamed from: Tp */
    public static final long m141372Tp(@NotNull long[] jArr, @NotNull InterfaceC39215q<? super Integer, ? super Long, ? super Long, Long> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (jArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jLongValue = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                jLongValue = operation.invoke(Integer.valueOf(i11), Long.valueOf(jLongValue), Long.valueOf(jArr[i11])).longValue();
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return jLongValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Tq */
    public static final Double m141373Tq(@NotNull double[] dArr, @NotNull InterfaceC39214p<? super Double, ? super Double, Double> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140785Be = m140785Be(dArr);
        if (iM140785Be < 0) {
            return null;
        }
        double dDoubleValue = dArr[iM140785Be];
        for (int i11 = iM140785Be - 1; i11 >= 0; i11--) {
            dDoubleValue = operation.invoke(Double.valueOf(dArr[i11]), Double.valueOf(dDoubleValue)).doubleValue();
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Tr */
    public static final <R> List<R> m141374Tr(byte[] bArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Byte, ? extends R> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (bArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(bArr.length + 1);
        arrayList.add(r11);
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Byte.valueOf(bArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Ts */
    public static final void m141375Ts(@NotNull float[] fArr, @NotNull Random random) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(random, "random");
        for (int iM140817Ce = m140817Ce(fArr); iM140817Ce > 0; iM140817Ce--) {
            int iNextInt = random.nextInt(iM140817Ce + 1);
            float f11 = fArr[iM140817Ce];
            fArr[iM140817Ce] = fArr[iNextInt];
            fArr[iNextInt] = f11;
        }
    }

    @NotNull
    /* renamed from: Tt */
    public static final List<Double> m141376Tt(@NotNull double[] dArr, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(dArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Tu */
    public static final List<Double> m141377Tu(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        Double[] dArrM142922P4 = C35407q.m142922P4(dArr);
        C35407q.m142951U3(dArrM142922P4);
        return C35407q.m143078t(dArrM142922P4);
    }

    @NotNull
    /* renamed from: Tv */
    public static final List<Float> m141378Tv(@NotNull float[] fArr, @NotNull Comparator<? super Float> comparator) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Float[] fArrM142928Q4 = C35407q.m142928Q4(fArr);
        C35407q.m143016h4(fArrM142928Q4, comparator);
        return C35407q.m143078t(fArrM142928Q4);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35063f
    /* renamed from: Tw */
    public static final int m141379Tw(char[] cArr, InterfaceC39210l<? super Character, Integer> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (char c11 : cArr) {
            iIntValue += selector.invoke(Character.valueOf(c11)).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: Tx */
    public static final List<Long> m141380Tx(@NotNull long[] jArr, int i11) {
        C35645f0.m144276p(jArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int length = jArr.length;
        if (i11 >= length) {
            return m141381Ty(jArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Long.valueOf(jArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = length - i11; i12 < length; i12++) {
            arrayList.add(Long.valueOf(jArr[i12]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ty */
    public static List<Long> m141381Ty(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        int length = jArr.length;
        return length != 0 ? length != 1 ? m141707dz(jArr) : C35378g0.m142517l(Long.valueOf(jArr[0])) : C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: U5 */
    public static final InterfaceC36625m<Short> m141384U5(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return sArr.length == 0 ? SequencesKt__SequencesKt.m149285l() : new l(sArr);
    }

    @NotNull
    /* renamed from: U6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m141385U6(@NotNull long[] jArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Long, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (long j11 : jArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Long.valueOf(j11));
            destination.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: U7 */
    public static final byte m141386U7(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return bArr[2];
    }

    @InterfaceC35063f
    /* renamed from: U8 */
    public static final int m141387U8(boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return zArr.length;
    }

    @NotNull
    /* renamed from: U9 */
    public static final List<Long> m141388U9(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (long j11 : jArr) {
            if (z11) {
                arrayList.add(Long.valueOf(j11));
            } else if (!predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                arrayList.add(Long.valueOf(j11));
                z11 = true;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: UA */
    public static final <V> List<V> m141389UA(@NotNull short[] sArr, @NotNull short[] other, @NotNull InterfaceC39214p<? super Short, ? super Short, ? extends V> transform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(sArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Short.valueOf(sArr[i11]), Short.valueOf(other[i11])));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ua */
    public static final List<Character> m141390Ua(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (char c11 : cArr) {
            if (!predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                arrayList.add(Character.valueOf(c11));
            }
        }
        return arrayList;
    }

    /* renamed from: Ub */
    public static final float m141391Ub(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length != 0) {
            return fArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC38925j(name = "flatMapIndexedIterableTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Uc */
    public static final <R, C extends Collection<? super R>> C m141392Uc(double[] dArr, C destination, InterfaceC39214p<? super Integer, ? super Double, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = dArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), Double.valueOf(dArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    /* renamed from: Ud */
    public static final <R> R m141393Ud(@NotNull long[] jArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super Long, ? super R, ? extends R> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140881Ee = m140881Ee(jArr); iM140881Ee >= 0; iM140881Ee--) {
            r11 = operation.invoke(Integer.valueOf(iM140881Ee), Long.valueOf(jArr[iM140881Ee]), r11);
        }
        return r11;
    }

    @Nullable
    /* renamed from: Ue */
    public static final Double m141394Ue(@NotNull double[] dArr, int i11) {
        C35645f0.m144276p(dArr, "<this>");
        if (i11 < 0 || i11 >= dArr.length) {
            return null;
        }
        return Double.valueOf(dArr[i11]);
    }

    /* renamed from: Uf */
    public static final int m141395Uf(@NotNull boolean[] zArr, boolean z11) {
        C35645f0.m144276p(zArr, "<this>");
        int length = zArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (z11 == zArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Ug */
    public static final <T, A extends Appendable> A m141396Ug(@NotNull T[] tArr, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super T, ? extends CharSequence> interfaceC39210l) throws IOException {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(buffer, "buffer");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (T t11 : tArr) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            C36699v.m150493b(buffer, t11, interfaceC39210l);
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* renamed from: Uh */
    public static int m141397Uh(@NotNull int[] iArr, int i11) {
        C35645f0.m144276p(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i12 = length - 1;
                if (i11 == iArr[length]) {
                    return length;
                }
                if (i12 < 0) {
                    break;
                }
                length = i12;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Ui */
    public static final <T, R> List<R> m141398Ui(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (T t11 : tArr) {
            R rInvoke = transform.invoke(t11);
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Uj */
    public static final <R extends Comparable<? super R>> R m141399Uj(long[] jArr, InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Long.valueOf(jArr[0]));
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                R rInvoke2 = selector.invoke(Long.valueOf(jArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Uk */
    public static final Double m141400Uk(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        double dMax = dArr[0];
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                dMax = Math.max(dMax, dArr[i11]);
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dMax);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minByOrThrow")
    /* renamed from: Ul */
    public static final <R extends Comparable<? super R>> boolean m141401Ul(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        boolean z11 = zArr[0];
        int iM140977He = m140977He(zArr);
        if (iM140977He != 0) {
            R rInvoke = selector.invoke(Boolean.valueOf(z11));
            int i11 = 1;
            if (1 <= iM140977He) {
                while (true) {
                    boolean z12 = zArr[i11];
                    R rInvoke2 = selector.invoke(Boolean.valueOf(z12));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        z11 = z12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140977He) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return z11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Um */
    public static final <T> Float m141402Um(T[] tArr, InterfaceC39210l<? super T, Float> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(tArr[0]).floatValue();
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(tArr[i11]).floatValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow")
    /* renamed from: Un */
    public static final double m141403Un(@NotNull double[] dArr, @NotNull Comparator<? super Double> comparator) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double d11 = dArr[0];
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                double d12 = dArr[i11];
                if (comparator.compare(Double.valueOf(d11), Double.valueOf(d12)) > 0) {
                    d11 = d12;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return d11;
    }

    @NotNull
    /* renamed from: Uo */
    public static final Pair<List<Boolean>, List<Boolean>> m141404Uo(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (boolean z11 : zArr) {
            if (predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z11));
            } else {
                arrayList2.add(Boolean.valueOf(z11));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    /* renamed from: Up */
    public static final <S, T extends S> S m141405Up(@NotNull T[] tArr, @NotNull InterfaceC39215q<? super Integer, ? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (tArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        S sInvoke = (Object) tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                sInvoke = operation.invoke(Integer.valueOf(i11), sInvoke, (Object) tArr[i11]);
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return sInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Uq */
    public static final Float m141406Uq(@NotNull float[] fArr, @NotNull InterfaceC39214p<? super Float, ? super Float, Float> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140817Ce = m140817Ce(fArr);
        if (iM140817Ce < 0) {
            return null;
        }
        float fFloatValue = fArr[iM140817Ce];
        for (int i11 = iM140817Ce - 1; i11 >= 0; i11--) {
            fFloatValue = operation.invoke(Float.valueOf(fArr[i11]), Float.valueOf(fFloatValue)).floatValue();
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Ur */
    public static final <R> List<R> m141407Ur(char[] cArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Character, ? extends R> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (cArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(cArr.length + 1);
        arrayList.add(r11);
        int length = cArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Character.valueOf(cArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Us */
    public static final void m141408Us(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        m141441Vs(iArr, Random.Default);
    }

    @NotNull
    /* renamed from: Ut */
    public static final List<Double> m141409Ut(@NotNull double[] dArr, @NotNull C41568l indices) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : C35407q.m143054p(C35407q.m143013h1(dArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1));
    }

    @NotNull
    /* renamed from: Uu */
    public static final List<Float> m141410Uu(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        Float[] fArrM142928Q4 = C35407q.m142928Q4(fArr);
        C35407q.m142951U3(fArrM142928Q4);
        return C35407q.m143078t(fArrM142928Q4);
    }

    @NotNull
    /* renamed from: Uv */
    public static final List<Integer> m141411Uv(@NotNull int[] iArr, @NotNull Comparator<? super Integer> comparator) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Integer[] numArrM142934R4 = C35407q.m142934R4(iArr);
        C35407q.m143016h4(numArrM142934R4, comparator);
        return C35407q.m143078t(numArrM142934R4);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35063f
    /* renamed from: Uw */
    public static final int m141412Uw(double[] dArr, InterfaceC39210l<? super Double, Integer> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (double d11 : dArr) {
            iIntValue += selector.invoke(Double.valueOf(d11)).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: Ux */
    public static final <T> List<T> m141413Ux(@NotNull T[] tArr, int i11) {
        C35645f0.m144276p(tArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int length = tArr.length;
        if (i11 >= length) {
            return m141414Uy(tArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(tArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = length - i11; i12 < length; i12++) {
            arrayList.add(tArr[i12]);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Uy */
    public static <T> List<T> m141414Uy(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        int length = tArr.length;
        return length != 0 ? length != 1 ? m141739ez(tArr) : C35378g0.m142517l(tArr[0]) : C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: V5 */
    public static final InterfaceC36625m<Boolean> m141417V5(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return zArr.length == 0 ? SequencesKt__SequencesKt.m149285l() : new q(zArr);
    }

    @NotNull
    /* renamed from: V6 */
    public static final <T, K, V, M extends Map<? super K, ? super V>> M m141418V6(@NotNull T[] tArr, @NotNull M destination, @NotNull InterfaceC39210l<? super T, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (T t11 : tArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(t11);
            destination.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: V7 */
    public static final char m141419V7(char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return cArr[2];
    }

    /* renamed from: V8 */
    public static final int m141420V8(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (boolean z11 : zArr) {
            if (predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @NotNull
    /* renamed from: V9 */
    public static final <T> List<T> m141421V9(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (T t11 : tArr) {
            if (z11) {
                arrayList.add(t11);
            } else if (!predicate.invoke(t11).booleanValue()) {
                arrayList.add(t11);
                z11 = true;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: VA */
    public static final <R> List<Pair<Boolean, R>> m141422VA(@NotNull boolean[] zArr, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(other, "other");
        int length = zArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(C35632j1.m144207a(Boolean.valueOf(zArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Va */
    public static final List<Double> m141423Va(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (double d11 : dArr) {
            if (!predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                arrayList.add(Double.valueOf(d11));
            }
        }
        return arrayList;
    }

    /* renamed from: Vb */
    public static final float m141424Vb(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (float f11 : fArr) {
            if (predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                return f11;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC38925j(name = "flatMapIndexedIterableTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Vc */
    public static final <R, C extends Collection<? super R>> C m141425Vc(float[] fArr, C destination, InterfaceC39214p<? super Integer, ? super Float, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = fArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), Float.valueOf(fArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Vd */
    public static final <T, R> R m141426Vd(@NotNull T[] tArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super T, ? super R, ? extends R> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140913Fe = m140913Fe(tArr); iM140913Fe >= 0; iM140913Fe--) {
            r11 = operation.invoke(Integer.valueOf(iM140913Fe), tArr[iM140913Fe], r11);
        }
        return r11;
    }

    @Nullable
    /* renamed from: Ve */
    public static final Float m141427Ve(@NotNull float[] fArr, int i11) {
        C35645f0.m144276p(fArr, "<this>");
        if (i11 < 0 || i11 >= fArr.length) {
            return null;
        }
        return Float.valueOf(fArr[i11]);
    }

    /* renamed from: Vf */
    public static final int m141428Vf(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(Byte.valueOf(bArr[i11])).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Vg */
    public static final <A extends Appendable> A m141429Vg(@NotNull short[] sArr, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Short, ? extends CharSequence> interfaceC39210l) throws IOException {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(buffer, "buffer");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (short s11 : sArr) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            if (interfaceC39210l != null) {
                buffer.append(interfaceC39210l.invoke(Short.valueOf(s11)));
            } else {
                buffer.append(String.valueOf((int) s11));
            }
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* renamed from: Vh */
    public static int m141430Vh(@NotNull long[] jArr, long j11) {
        C35645f0.m144276p(jArr, "<this>");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (j11 == jArr[length]) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Vi */
    public static final <T, R, C extends Collection<? super R>> C m141431Vi(@NotNull T[] tArr, @NotNull C destination, @NotNull InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (T t11 : tArr) {
            R rInvoke = transform.invoke(t11);
            if (rInvoke != null) {
                destination.add(rInvoke);
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Vj */
    public static final <T, R extends Comparable<? super R>> R m141432Vj(T[] tArr, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(tArr[0]);
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                R rInvoke2 = selector.invoke(tArr[i11]);
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Vk */
    public static final Double m141433Vk(@NotNull Double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0].doubleValue();
        int iM140913Fe = m140913Fe(dArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, dArr[i11].doubleValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Vl */
    public static final double m141434Vl(byte[] bArr, InterfaceC39210l<? super Byte, Double> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Byte.valueOf(bArr[0])).doubleValue();
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Byte.valueOf(bArr[i11])).doubleValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Vm */
    public static final Float m141435Vm(short[] sArr, InterfaceC39210l<? super Short, Float> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Short.valueOf(sArr[0])).floatValue();
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Short.valueOf(sArr[i11])).floatValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow")
    /* renamed from: Vn */
    public static final float m141436Vn(@NotNull float[] fArr, @NotNull Comparator<? super Float> comparator) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float f11 = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                float f12 = fArr[i11];
                if (comparator.compare(Float.valueOf(f11), Float.valueOf(f12)) > 0) {
                    f11 = f12;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return f11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: Vo */
    public static final byte m141437Vo(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return m141470Wo(bArr, Random.Default);
    }

    /* renamed from: Vp */
    public static final short m141438Vp(@NotNull short[] sArr, @NotNull InterfaceC39215q<? super Integer, ? super Short, ? super Short, Short> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (sArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sShortValue = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                sShortValue = operation.invoke(Integer.valueOf(i11), Short.valueOf(sShortValue), Short.valueOf(sArr[i11])).shortValue();
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return sShortValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Vq */
    public static final Integer m141439Vq(@NotNull int[] iArr, @NotNull InterfaceC39214p<? super Integer, ? super Integer, Integer> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140849De = m140849De(iArr);
        if (iM140849De < 0) {
            return null;
        }
        int iIntValue = iArr[iM140849De];
        for (int i11 = iM140849De - 1; i11 >= 0; i11--) {
            iIntValue = operation.invoke(Integer.valueOf(iArr[i11]), Integer.valueOf(iIntValue)).intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Vr */
    public static final <R> List<R> m141440Vr(double[] dArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Double, ? extends R> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (dArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(dArr.length + 1);
        arrayList.add(r11);
        int length = dArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Double.valueOf(dArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Vs */
    public static final void m141441Vs(@NotNull int[] iArr, @NotNull Random random) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(random, "random");
        for (int iM140849De = m140849De(iArr); iM140849De > 0; iM140849De--) {
            int iNextInt = random.nextInt(iM140849De + 1);
            int i11 = iArr[iM140849De];
            iArr[iM140849De] = iArr[iNextInt];
            iArr[iNextInt] = i11;
        }
    }

    @NotNull
    /* renamed from: Vt */
    public static final List<Float> m141442Vt(@NotNull float[] fArr, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(fArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Vu */
    public static final List<Integer> m141443Vu(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        Integer[] numArrM142934R4 = C35407q.m142934R4(iArr);
        C35407q.m142951U3(numArrM142934R4);
        return C35407q.m143078t(numArrM142934R4);
    }

    @NotNull
    /* renamed from: Vv */
    public static final List<Long> m141444Vv(@NotNull long[] jArr, @NotNull Comparator<? super Long> comparator) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Long[] lArrM142940S4 = C35407q.m142940S4(jArr);
        C35407q.m143016h4(lArrM142940S4, comparator);
        return C35407q.m143078t(lArrM142940S4);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35063f
    /* renamed from: Vw */
    public static final int m141445Vw(float[] fArr, InterfaceC39210l<? super Float, Integer> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (float f11 : fArr) {
            iIntValue += selector.invoke(Float.valueOf(f11)).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: Vx */
    public static final List<Short> m141446Vx(@NotNull short[] sArr, int i11) {
        C35645f0.m144276p(sArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int length = sArr.length;
        if (i11 >= length) {
            return m141447Vy(sArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Short.valueOf(sArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = length - i11; i12 < length; i12++) {
            arrayList.add(Short.valueOf(sArr[i12]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Vy */
    public static List<Short> m141447Vy(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        int length = sArr.length;
        return length != 0 ? length != 1 ? m141771fz(sArr) : C35378g0.m142517l(Short.valueOf(sArr[0])) : C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: W5 */
    public static final <K, V> Map<K, V> m141450W5(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(bArr.length), 16));
        for (byte b11 : bArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Byte.valueOf(b11));
            linkedHashMap.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: W6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m141451W6(@NotNull short[] sArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Short, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (short s11 : sArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Short.valueOf(s11));
            destination.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: W7 */
    public static final double m141452W7(double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return dArr[2];
    }

    @NotNull
    /* renamed from: W8 */
    public static final List<Byte> m141453W8(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return C35411r0.m143288a6(m141835hz(bArr));
    }

    @NotNull
    /* renamed from: W9 */
    public static final List<Short> m141454W9(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (short s11 : sArr) {
            if (z11) {
                arrayList.add(Short.valueOf(s11));
            } else if (!predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                arrayList.add(Short.valueOf(s11));
                z11 = true;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: WA */
    public static final <R, V> List<V> m141455WA(@NotNull boolean[] zArr, @NotNull Iterable<? extends R> other, @NotNull InterfaceC39214p<? super Boolean, ? super R, ? extends V> transform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int length = zArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(transform.invoke(Boolean.valueOf(zArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Wa */
    public static final List<Float> m141456Wa(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (float f11 : fArr) {
            if (!predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                arrayList.add(Float.valueOf(f11));
            }
        }
        return arrayList;
    }

    /* renamed from: Wb */
    public static int m141457Wb(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length != 0) {
            return iArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC38925j(name = "flatMapIndexedIterableTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Wc */
    public static final <R, C extends Collection<? super R>> C m141458Wc(int[] iArr, C destination, InterfaceC39214p<? super Integer, ? super Integer, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), Integer.valueOf(iArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    /* renamed from: Wd */
    public static final <R> R m141459Wd(@NotNull short[] sArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super Short, ? super R, ? extends R> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140945Ge = m140945Ge(sArr); iM140945Ge >= 0; iM140945Ge--) {
            r11 = operation.invoke(Integer.valueOf(iM140945Ge), Short.valueOf(sArr[iM140945Ge]), r11);
        }
        return r11;
    }

    @Nullable
    /* renamed from: We */
    public static Integer m141460We(@NotNull int[] iArr, int i11) {
        C35645f0.m144276p(iArr, "<this>");
        if (i11 < 0 || i11 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i11]);
    }

    /* renamed from: Wf */
    public static final int m141461Wf(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = cArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(Character.valueOf(cArr[i11])).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Wg */
    public static final <A extends Appendable> A m141462Wg(@NotNull boolean[] zArr, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Boolean, ? extends CharSequence> interfaceC39210l) throws IOException {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(buffer, "buffer");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        buffer.append(prefix);
        int i12 = 0;
        for (boolean z11 : zArr) {
            i12++;
            if (i12 > 1) {
                buffer.append(separator);
            }
            if (i11 >= 0 && i12 > i11) {
                break;
            }
            if (interfaceC39210l != null) {
                buffer.append(interfaceC39210l.invoke(Boolean.valueOf(z11)));
            } else {
                buffer.append(String.valueOf(z11));
            }
        }
        if (i11 >= 0 && i12 > i11) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* renamed from: Wh */
    public static final <T> int m141463Wh(@NotNull T[] tArr, T t11) {
        C35645f0.m144276p(tArr, "<this>");
        if (t11 == null) {
            int length = tArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i11 = length - 1;
                    if (tArr[length] == null) {
                        return length;
                    }
                    if (i11 < 0) {
                        break;
                    }
                    length = i11;
                }
            }
        } else {
            int length2 = tArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i12 = length2 - 1;
                    if (C35645f0.m144267g(t11, tArr[length2])) {
                        return length2;
                    }
                    if (i12 < 0) {
                        break;
                    }
                    length2 = i12;
                }
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Wi */
    public static final <R, C extends Collection<? super R>> C m141464Wi(@NotNull byte[] bArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Byte, ? extends R> transform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (byte b11 : bArr) {
            destination.add(transform.invoke(Byte.valueOf(b11)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Wj */
    public static final <R extends Comparable<? super R>> R m141465Wj(short[] sArr, InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Short.valueOf(sArr[0]));
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                R rInvoke2 = selector.invoke(Short.valueOf(sArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Wk */
    public static final Float m141466Wk(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fMax = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                fMax = Math.max(fMax, fArr[i11]);
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fMax);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Wl */
    public static final double m141467Wl(char[] cArr, InterfaceC39210l<? super Character, Double> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Character.valueOf(cArr[0])).doubleValue();
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Character.valueOf(cArr[i11])).doubleValue());
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Wm */
    public static final Float m141468Wm(boolean[] zArr, InterfaceC39210l<? super Boolean, Float> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Boolean.valueOf(zArr[0])).floatValue();
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Boolean.valueOf(zArr[i11])).floatValue());
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow")
    /* renamed from: Wn */
    public static final int m141469Wn(@NotNull int[] iArr, @NotNull Comparator<? super Integer> comparator) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i11 = iArr[0];
        int iM140849De = m140849De(iArr);
        int i12 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int i13 = iArr[i12];
                if (comparator.compare(Integer.valueOf(i11), Integer.valueOf(i13)) > 0) {
                    i11 = i13;
                }
                if (i12 == iM140849De) {
                    break;
                }
                i12++;
            }
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: Wo */
    public static final byte m141470Wo(@NotNull byte[] bArr, @NotNull Random random) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (bArr.length != 0) {
            return bArr[random.nextInt(bArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* renamed from: Wp */
    public static final boolean m141471Wp(@NotNull boolean[] zArr, @NotNull InterfaceC39215q<? super Integer, ? super Boolean, ? super Boolean, Boolean> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (zArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        boolean zBooleanValue = zArr[0];
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                zBooleanValue = operation.invoke(Integer.valueOf(i11), Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[i11])).booleanValue();
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return zBooleanValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Wq */
    public static final Long m141472Wq(@NotNull long[] jArr, @NotNull InterfaceC39214p<? super Long, ? super Long, Long> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140881Ee = m140881Ee(jArr);
        if (iM140881Ee < 0) {
            return null;
        }
        long jLongValue = jArr[iM140881Ee];
        for (int i11 = iM140881Ee - 1; i11 >= 0; i11--) {
            jLongValue = operation.invoke(Long.valueOf(jArr[i11]), Long.valueOf(jLongValue)).longValue();
        }
        return Long.valueOf(jLongValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Wr */
    public static final <R> List<R> m141473Wr(float[] fArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Float, ? extends R> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (fArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(fArr.length + 1);
        arrayList.add(r11);
        int length = fArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Float.valueOf(fArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Ws */
    public static final void m141474Ws(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        m141507Xs(jArr, Random.Default);
    }

    @NotNull
    /* renamed from: Wt */
    public static final List<Float> m141475Wt(@NotNull float[] fArr, @NotNull C41568l indices) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : C35407q.m143060q(C35407q.m143018i1(fArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1));
    }

    @NotNull
    /* renamed from: Wu */
    public static final List<Long> m141476Wu(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        Long[] lArrM142940S4 = C35407q.m142940S4(jArr);
        C35407q.m142951U3(lArrM142940S4);
        return C35407q.m143078t(lArrM142940S4);
    }

    @NotNull
    /* renamed from: Wv */
    public static <T> List<T> m141477Wv(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C35407q.m143078t(m142085pv(tArr, comparator));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35063f
    /* renamed from: Ww */
    public static final int m141478Ww(int[] iArr, InterfaceC39210l<? super Integer, Integer> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (int i11 : iArr) {
            iIntValue += selector.invoke(Integer.valueOf(i11)).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: Wx */
    public static final List<Boolean> m141479Wx(@NotNull boolean[] zArr, int i11) {
        C35645f0.m144276p(zArr, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C35381h0.m142535J();
        }
        int length = zArr.length;
        if (i11 >= length) {
            return m141480Wy(zArr);
        }
        if (i11 == 1) {
            return C35378g0.m142517l(Boolean.valueOf(zArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = length - i11; i12 < length; i12++) {
            arrayList.add(Boolean.valueOf(zArr[i12]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Wy */
    public static List<Boolean> m141480Wy(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        int length = zArr.length;
        return length != 0 ? length != 1 ? m141803gz(zArr) : C35378g0.m142517l(Boolean.valueOf(zArr[0])) : C35381h0.m142535J();
    }

    @NotNull
    /* renamed from: X5 */
    public static final <K, V> Map<K, V> m141483X5(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(cArr.length), 16));
        for (char c11 : cArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Character.valueOf(c11));
            linkedHashMap.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: X6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m141484X6(@NotNull boolean[] zArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Boolean, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (boolean z11 : zArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Boolean.valueOf(z11));
            destination.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: X7 */
    public static final float m141485X7(float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return fArr[2];
    }

    @NotNull
    /* renamed from: X8 */
    public static final List<Character> m141486X8(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return C35411r0.m143288a6(m141865iz(cArr));
    }

    @NotNull
    /* renamed from: X9 */
    public static final List<Boolean> m141487X9(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (boolean z12 : zArr) {
            if (z11) {
                arrayList.add(Boolean.valueOf(z12));
            } else if (!predicate.invoke(Boolean.valueOf(z12)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z12));
                z11 = true;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: XA */
    public static final <R> List<Pair<Boolean, R>> m141488XA(@NotNull boolean[] zArr, @NotNull R[] other) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(zArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            boolean z11 = zArr[i11];
            arrayList.add(C35632j1.m144207a(Boolean.valueOf(z11), other[i11]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Xa */
    public static final List<Integer> m141489Xa(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (int i11 : iArr) {
            if (!predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        return arrayList;
    }

    /* renamed from: Xb */
    public static final int m141490Xb(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 : iArr) {
            if (predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                return i11;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC38925j(name = "flatMapIndexedIterableTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Xc */
    public static final <R, C extends Collection<? super R>> C m141491Xc(long[] jArr, C destination, InterfaceC39214p<? super Integer, ? super Long, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = jArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), Long.valueOf(jArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    /* renamed from: Xd */
    public static final <R> R m141492Xd(@NotNull boolean[] zArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super Boolean, ? super R, ? extends R> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM140977He = m140977He(zArr); iM140977He >= 0; iM140977He--) {
            r11 = operation.invoke(Integer.valueOf(iM140977He), Boolean.valueOf(zArr[iM140977He]), r11);
        }
        return r11;
    }

    @Nullable
    /* renamed from: Xe */
    public static final Long m141493Xe(@NotNull long[] jArr, int i11) {
        C35645f0.m144276p(jArr, "<this>");
        if (i11 < 0 || i11 >= jArr.length) {
            return null;
        }
        return Long.valueOf(jArr[i11]);
    }

    /* renamed from: Xf */
    public static final int m141494Xf(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = dArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(Double.valueOf(dArr[i11])).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: Xh */
    public static int m141496Xh(@NotNull short[] sArr, short s11) {
        C35645f0.m144276p(sArr, "<this>");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (s11 == sArr[length]) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Xi */
    public static final <R, C extends Collection<? super R>> C m141497Xi(@NotNull char[] cArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Character, ? extends R> transform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (char c11 : cArr) {
            destination.add(transform.invoke(Character.valueOf(c11)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Xj */
    public static final <R extends Comparable<? super R>> R m141498Xj(boolean[] zArr, InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Boolean.valueOf(zArr[0]));
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                R rInvoke2 = selector.invoke(Boolean.valueOf(zArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Xk */
    public static final Float m141499Xk(@NotNull Float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0].floatValue();
        int iM140913Fe = m140913Fe(fArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, fArr[i11].floatValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Xl */
    public static final double m141500Xl(double[] dArr, InterfaceC39210l<? super Double, Double> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Double.valueOf(dArr[0])).doubleValue();
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Double.valueOf(dArr[i11])).doubleValue());
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Xm */
    public static final <R> R m141501Xm(byte[] bArr, Comparator<? super R> comparator, InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Byte.valueOf(bArr[0]));
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                Object obj2 = (R) selector.invoke(Byte.valueOf(bArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow")
    /* renamed from: Xn */
    public static final long m141502Xn(@NotNull long[] jArr, @NotNull Comparator<? super Long> comparator) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        long j11 = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long j12 = jArr[i11];
                if (comparator.compare(Long.valueOf(j11), Long.valueOf(j12)) > 0) {
                    j11 = j12;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return j11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: Xo */
    public static final char m141503Xo(char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return m141536Yo(cArr, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Xp */
    public static final Boolean m141504Xp(@NotNull boolean[] zArr, @NotNull InterfaceC39215q<? super Integer, ? super Boolean, ? super Boolean, Boolean> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (zArr.length == 0) {
            return null;
        }
        boolean zBooleanValue = zArr[0];
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                zBooleanValue = operation.invoke(Integer.valueOf(i11), Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[i11])).booleanValue();
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Xq */
    public static final <S, T extends S> S m141505Xq(@NotNull T[] tArr, @NotNull InterfaceC39214p<? super T, ? super S, ? extends S> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140913Fe = m140913Fe(tArr);
        if (iM140913Fe < 0) {
            return null;
        }
        S sInvoke = (S) tArr[iM140913Fe];
        for (int i11 = iM140913Fe - 1; i11 >= 0; i11--) {
            sInvoke = operation.invoke((Object) tArr[i11], sInvoke);
        }
        return sInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Xr */
    public static final <R> List<R> m141506Xr(int[] iArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Integer, ? extends R> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (iArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(iArr.length + 1);
        arrayList.add(r11);
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Integer.valueOf(iArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Xs */
    public static final void m141507Xs(@NotNull long[] jArr, @NotNull Random random) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(random, "random");
        for (int iM140881Ee = m140881Ee(jArr); iM140881Ee > 0; iM140881Ee--) {
            int iNextInt = random.nextInt(iM140881Ee + 1);
            long j11 = jArr[iM140881Ee];
            jArr[iM140881Ee] = jArr[iNextInt];
            jArr[iNextInt] = j11;
        }
    }

    @NotNull
    /* renamed from: Xt */
    public static final List<Integer> m141508Xt(@NotNull int[] iArr, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(iArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Xu */
    public static final <T extends Comparable<? super T>> List<T> m141509Xu(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return C35407q.m143078t(m141767fv(tArr));
    }

    @NotNull
    /* renamed from: Xv */
    public static final List<Short> m141510Xv(@NotNull short[] sArr, @NotNull Comparator<? super Short> comparator) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Short[] shArrM142946T4 = C35407q.m142946T4(sArr);
        C35407q.m143016h4(shArrM142946T4, comparator);
        return C35407q.m143078t(shArrM142946T4);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35063f
    /* renamed from: Xw */
    public static final int m141511Xw(long[] jArr, InterfaceC39210l<? super Long, Integer> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (long j11 : jArr) {
            iIntValue += selector.invoke(Long.valueOf(j11)).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: Xx */
    public static final List<Byte> m141512Xx(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM142388ze = m142388ze(bArr); -1 < iM142388ze; iM142388ze--) {
            if (!predicate.invoke(Byte.valueOf(bArr[iM142388ze])).booleanValue()) {
                return m142030o9(bArr, iM142388ze + 1);
            }
        }
        return m141221Oy(bArr);
    }

    @NotNull
    /* renamed from: Xy */
    public static final long[] m141513Xy(@NotNull Long[] lArr) {
        C35645f0.m144276p(lArr, "<this>");
        int length = lArr.length;
        long[] jArr = new long[length];
        for (int i11 = 0; i11 < length; i11++) {
            jArr[i11] = lArr[i11].longValue();
        }
        return jArr;
    }

    @NotNull
    /* renamed from: Y5 */
    public static final <K, V> Map<K, V> m141516Y5(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(dArr.length), 16));
        for (double d11 : dArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Double.valueOf(d11));
            linkedHashMap.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Y6 */
    public static final <V> Map<Byte, V> m141517Y6(byte[] bArr, InterfaceC39210l<? super Byte, ? extends V> valueSelector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(bArr.length), 16));
        for (byte b11 : bArr) {
            linkedHashMap.put(Byte.valueOf(b11), valueSelector.invoke(Byte.valueOf(b11)));
        }
        return linkedHashMap;
    }

    @InterfaceC35063f
    /* renamed from: Y7 */
    public static final int m141518Y7(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return iArr[2];
    }

    @NotNull
    /* renamed from: Y8 */
    public static final List<Double> m141519Y8(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return C35411r0.m143288a6(m141897jz(dArr));
    }

    @InterfaceC35063f
    /* renamed from: Y9 */
    public static final byte m141520Y9(byte[] bArr, int i11, InterfaceC39210l<? super Integer, Byte> defaultValue) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= bArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).byteValue() : bArr[i11];
    }

    @NotNull
    /* renamed from: YA */
    public static final <R, V> List<V> m141521YA(@NotNull boolean[] zArr, @NotNull R[] other, @NotNull InterfaceC39214p<? super Boolean, ? super R, ? extends V> transform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(zArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Boolean.valueOf(zArr[i11]), other[i11]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Ya */
    public static final List<Long> m141522Ya(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (long j11 : jArr) {
            if (!predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                arrayList.add(Long.valueOf(j11));
            }
        }
        return arrayList;
    }

    /* renamed from: Yb */
    public static long m141523Yb(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length != 0) {
            return jArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC38925j(name = "flatMapIndexedIterableTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Yc */
    public static final <T, R, C extends Collection<? super R>> C m141524Yc(T[] tArr, C destination, InterfaceC39214p<? super Integer, ? super T, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = tArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), tArr[i11]));
            i11++;
            i12++;
        }
        return destination;
    }

    /* renamed from: Yd */
    public static final void m141525Yd(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, C35487h2> action) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (byte b11 : bArr) {
            action.invoke(Byte.valueOf(b11));
        }
    }

    @Nullable
    /* renamed from: Ye */
    public static <T> T m141526Ye(@NotNull T[] tArr, int i11) {
        C35645f0.m144276p(tArr, "<this>");
        if (i11 < 0 || i11 >= tArr.length) {
            return null;
        }
        return tArr[i11];
    }

    /* renamed from: Yf */
    public static final int m141527Yf(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = fArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(Float.valueOf(fArr[i11])).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: Yh */
    public static final int m141529Yh(@NotNull boolean[] zArr, boolean z11) {
        C35645f0.m144276p(zArr, "<this>");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (z11 == zArr[length]) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: Yi */
    public static final <R, C extends Collection<? super R>> C m141530Yi(@NotNull double[] dArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Double, ? extends R> transform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (double d11 : dArr) {
            destination.add(transform.invoke(Double.valueOf(d11)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Yj */
    public static final <R extends Comparable<? super R>> R m141531Yj(byte[] bArr, InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Byte.valueOf(bArr[0]));
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                R rInvoke2 = selector.invoke(Byte.valueOf(bArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Yk */
    public static final Integer m141532Yk(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i11 = iArr[0];
        int iM140849De = m140849De(iArr);
        int i12 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int i13 = iArr[i12];
                if (i11 < i13) {
                    i11 = i13;
                }
                if (i12 == iM140849De) {
                    break;
                }
                i12++;
            }
        }
        return Integer.valueOf(i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Yl */
    public static final double m141533Yl(float[] fArr, InterfaceC39210l<? super Float, Double> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Float.valueOf(fArr[0])).doubleValue();
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Float.valueOf(fArr[i11])).doubleValue());
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Ym */
    public static final <R> R m141534Ym(char[] cArr, Comparator<? super R> comparator, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Character.valueOf(cArr[0]));
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                Object obj2 = (R) selector.invoke(Character.valueOf(cArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow")
    /* renamed from: Yn */
    public static final <T> T m141535Yn(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t11 = tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                T t12 = tArr[i11];
                if (comparator.compare(t11, t12) > 0) {
                    t11 = t12;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: Yo */
    public static final char m141536Yo(@NotNull char[] cArr, @NotNull Random random) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (cArr.length != 0) {
            return cArr[random.nextInt(cArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Yp */
    public static final Byte m141537Yp(@NotNull byte[] bArr, @NotNull InterfaceC39215q<? super Integer, ? super Byte, ? super Byte, Byte> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (bArr.length == 0) {
            return null;
        }
        byte bByteValue = bArr[0];
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                bByteValue = operation.invoke(Integer.valueOf(i11), Byte.valueOf(bByteValue), Byte.valueOf(bArr[i11])).byteValue();
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Byte.valueOf(bByteValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Yq */
    public static final Short m141538Yq(@NotNull short[] sArr, @NotNull InterfaceC39214p<? super Short, ? super Short, Short> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140945Ge = m140945Ge(sArr);
        if (iM140945Ge < 0) {
            return null;
        }
        short sShortValue = sArr[iM140945Ge];
        for (int i11 = iM140945Ge - 1; i11 >= 0; i11--) {
            sShortValue = operation.invoke(Short.valueOf(sArr[i11]), Short.valueOf(sShortValue)).shortValue();
        }
        return Short.valueOf(sShortValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Yr */
    public static final <R> List<R> m141539Yr(long[] jArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Long, ? extends R> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (jArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(jArr.length + 1);
        arrayList.add(r11);
        int length = jArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Long.valueOf(jArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Ys */
    public static final <T> void m141540Ys(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        m141573Zs(tArr, Random.Default);
    }

    @NotNull
    /* renamed from: Yt */
    public static final List<Integer> m141541Yt(@NotNull int[] iArr, @NotNull C41568l indices) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : C35407q.m143066r(C35407q.m143023j1(iArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1));
    }

    @NotNull
    /* renamed from: Yu */
    public static final List<Short> m141542Yu(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        Short[] shArrM142946T4 = C35407q.m142946T4(sArr);
        C35407q.m142951U3(shArrM142946T4);
        return C35407q.m143078t(shArrM142946T4);
    }

    @NotNull
    /* renamed from: Yv */
    public static final List<Boolean> m141543Yv(@NotNull boolean[] zArr, @NotNull Comparator<? super Boolean> comparator) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        Boolean[] boolArrM142904M4 = C35407q.m142904M4(zArr);
        C35407q.m143016h4(boolArrM142904M4, comparator);
        return C35407q.m143078t(boolArrM142904M4);
    }

    @InterfaceC38925j(name = "sumOfInt")
    /* renamed from: Yw */
    public static final int m141544Yw(@NotNull Integer[] numArr) {
        C35645f0.m144276p(numArr, "<this>");
        int iIntValue = 0;
        for (Integer num : numArr) {
            iIntValue += num.intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: Yx */
    public static final List<Character> m141545Yx(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140753Ae = m140753Ae(cArr); -1 < iM140753Ae; iM140753Ae--) {
            if (!predicate.invoke(Character.valueOf(cArr[iM140753Ae])).booleanValue()) {
                return m142062p9(cArr, iM140753Ae + 1);
            }
        }
        return m141253Py(cArr);
    }

    @NotNull
    /* renamed from: Yy */
    public static final List<Byte> m141546Yy(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b11 : bArr) {
            arrayList.add(Byte.valueOf(b11));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Z5 */
    public static final <K, V> Map<K, V> m141549Z5(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(fArr.length), 16));
        for (float f11 : fArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Float.valueOf(f11));
            linkedHashMap.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Z6 */
    public static final <V> Map<Character, V> m141550Z6(char[] cArr, InterfaceC39210l<? super Character, ? extends V> valueSelector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C41577u.m168251B(cArr.length, 128)), 16));
        for (char c11 : cArr) {
            linkedHashMap.put(Character.valueOf(c11), valueSelector.invoke(Character.valueOf(c11)));
        }
        return linkedHashMap;
    }

    @InterfaceC35063f
    /* renamed from: Z7 */
    public static final long m141551Z7(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return jArr[2];
    }

    @NotNull
    /* renamed from: Z8 */
    public static final List<Float> m141552Z8(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return C35411r0.m143288a6(m141929kz(fArr));
    }

    @InterfaceC35063f
    /* renamed from: Z9 */
    public static final char m141553Z9(char[] cArr, int i11, InterfaceC39210l<? super Integer, Character> defaultValue) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= cArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).charValue() : cArr[i11];
    }

    @NotNull
    /* renamed from: ZA */
    public static final List<Pair<Boolean, Boolean>> m141554ZA(@NotNull boolean[] zArr, @NotNull boolean[] other) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(zArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(Boolean.valueOf(zArr[i11]), Boolean.valueOf(other[i11])));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Za */
    public static final <T> List<T> m141555Za(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t11 : tArr) {
            if (!predicate.invoke(t11).booleanValue()) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    /* renamed from: Zb */
    public static final long m141556Zb(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (long j11 : jArr) {
            if (predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                return j11;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC38925j(name = "flatMapIndexedIterableTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Zc */
    public static final <R, C extends Collection<? super R>> C m141557Zc(short[] sArr, C destination, InterfaceC39214p<? super Integer, ? super Short, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = sArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), Short.valueOf(sArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    /* renamed from: Zd */
    public static final void m141558Zd(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, C35487h2> action) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (char c11 : cArr) {
            action.invoke(Character.valueOf(c11));
        }
    }

    @Nullable
    /* renamed from: Ze */
    public static final Short m141559Ze(@NotNull short[] sArr, int i11) {
        C35645f0.m144276p(sArr, "<this>");
        if (i11 < 0 || i11 >= sArr.length) {
            return null;
        }
        return Short.valueOf(sArr[i11]);
    }

    /* renamed from: Zf */
    public static final int m141560Zf(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(Integer.valueOf(iArr[i11])).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    @Nullable
    /* renamed from: Zh */
    public static final Boolean m141562Zh(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        if (zArr.length == 0) {
            return null;
        }
        return Boolean.valueOf(zArr[zArr.length - 1]);
    }

    @NotNull
    /* renamed from: Zi */
    public static final <R, C extends Collection<? super R>> C m141563Zi(@NotNull float[] fArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Float, ? extends R> transform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (float f11 : fArr) {
            destination.add(transform.invoke(Float.valueOf(f11)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Zj */
    public static final <R extends Comparable<? super R>> R m141564Zj(char[] cArr, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Character.valueOf(cArr[0]));
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                R rInvoke2 = selector.invoke(Character.valueOf(cArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Zk */
    public static final Long m141565Zk(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length == 0) {
            return null;
        }
        long j11 = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long j12 = jArr[i11];
                if (j11 < j12) {
                    j11 = j12;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Long.valueOf(j11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Zl */
    public static final double m141566Zl(int[] iArr, InterfaceC39210l<? super Integer, Double> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Integer.valueOf(iArr[0])).doubleValue();
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Integer.valueOf(iArr[i11])).doubleValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: Zm */
    public static final <R> R m141567Zm(double[] dArr, Comparator<? super R> comparator, InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Double.valueOf(dArr[0]));
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                Object obj2 = (R) selector.invoke(Double.valueOf(dArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow")
    /* renamed from: Zn */
    public static final short m141568Zn(@NotNull short[] sArr, @NotNull Comparator<? super Short> comparator) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        short s11 = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short s12 = sArr[i11];
                if (comparator.compare(Short.valueOf(s11), Short.valueOf(s12)) > 0) {
                    s11 = s12;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: Zo */
    public static final double m141569Zo(double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return m141603ap(dArr, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: Zp */
    public static final Character m141570Zp(@NotNull char[] cArr, @NotNull InterfaceC39215q<? super Integer, ? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (cArr.length == 0) {
            return null;
        }
        char cCharValue = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                cCharValue = operation.invoke(Integer.valueOf(i11), Character.valueOf(cCharValue), Character.valueOf(cArr[i11])).charValue();
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(cCharValue);
    }

    @NotNull
    /* renamed from: Zq */
    public static final <T> T[] m141571Zq(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        for (T t11 : tArr) {
            if (t11 == null) {
                throw new IllegalArgumentException("null element found in " + tArr + '.');
            }
        }
        return tArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: Zr */
    public static final <T, R> List<R> m141572Zr(@NotNull T[] tArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (tArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r11);
        int length = tArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, tArr[i11]);
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: Zs */
    public static final <T> void m141573Zs(@NotNull T[] tArr, @NotNull Random random) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(random, "random");
        for (int iM140913Fe = m140913Fe(tArr); iM140913Fe > 0; iM140913Fe--) {
            int iNextInt = random.nextInt(iM140913Fe + 1);
            T t11 = tArr[iM140913Fe];
            tArr[iM140913Fe] = tArr[iNextInt];
            tArr[iNextInt] = t11;
        }
    }

    @NotNull
    /* renamed from: Zt */
    public static final List<Long> m141574Zt(@NotNull long[] jArr, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(jArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Zu */
    public static final byte[] m141575Zu(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        C35407q.m142867G3(bArrCopyOf);
        return bArrCopyOf;
    }

    @NotNull
    /* renamed from: Zv */
    public static final Set<Byte> m141576Zv(@NotNull byte[] bArr, @NotNull Iterable<Byte> other) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Byte> setM141835hz = m141835hz(bArr);
        C35396m0.m142713J0(setM141835hz, other);
        return setM141835hz;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35063f
    /* renamed from: Zw */
    public static final <T> int m141577Zw(T[] tArr, InterfaceC39210l<? super T, Integer> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (T t11 : tArr) {
            iIntValue += selector.invoke(t11).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: Zx */
    public static final List<Double> m141578Zx(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140785Be = m140785Be(dArr); -1 < iM140785Be; iM140785Be--) {
            if (!predicate.invoke(Double.valueOf(dArr[iM140785Be])).booleanValue()) {
                return m142094q9(dArr, iM140785Be + 1);
            }
        }
        return m141285Qy(dArr);
    }

    @NotNull
    /* renamed from: Zy */
    public static final List<Character> m141579Zy(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c11 : cArr) {
            arrayList.add(Character.valueOf(c11));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: a6 */
    public static final <K, V> Map<K, V> m141582a6(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(iArr.length), 16));
        for (int i11 : iArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Integer.valueOf(i11));
            linkedHashMap.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: a7 */
    public static final <V> Map<Double, V> m141583a7(double[] dArr, InterfaceC39210l<? super Double, ? extends V> valueSelector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(dArr.length), 16));
        for (double d11 : dArr) {
            linkedHashMap.put(Double.valueOf(d11), valueSelector.invoke(Double.valueOf(d11)));
        }
        return linkedHashMap;
    }

    @InterfaceC35063f
    /* renamed from: a8 */
    public static final <T> T m141584a8(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return tArr[2];
    }

    @NotNull
    /* renamed from: a9 */
    public static final List<Integer> m141585a9(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return C35411r0.m143288a6(m141961lz(iArr));
    }

    @NotNull
    /* renamed from: aB */
    public static final <V> List<V> m141587aB(@NotNull boolean[] zArr, @NotNull boolean[] other, @NotNull InterfaceC39214p<? super Boolean, ? super Boolean, ? extends V> transform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(zArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Boolean.valueOf(zArr[i11]), Boolean.valueOf(other[i11])));
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: aa */
    public static final double m141588aa(double[] dArr, int i11, InterfaceC39210l<? super Integer, Double> defaultValue) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= dArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).doubleValue() : dArr[i11];
    }

    @NotNull
    /* renamed from: ab */
    public static final List<Short> m141589ab(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (short s11 : sArr) {
            if (!predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                arrayList.add(Short.valueOf(s11));
            }
        }
        return arrayList;
    }

    /* renamed from: ac */
    public static <T> T m141590ac(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC38925j(name = "flatMapIndexedIterableTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: ad */
    public static final <R, C extends Collection<? super R>> C m141591ad(boolean[] zArr, C destination, InterfaceC39214p<? super Integer, ? super Boolean, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = zArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), Boolean.valueOf(zArr[i11])));
            i11++;
            i12++;
        }
        return destination;
    }

    /* renamed from: ae */
    public static final void m141592ae(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, C35487h2> action) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (double d11 : dArr) {
            action.invoke(Double.valueOf(d11));
        }
    }

    @NotNull
    /* renamed from: af */
    public static final <K> Map<K, List<Byte>> m141593af(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends K> keySelector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (byte b11 : bArr) {
            K kInvoke = keySelector.invoke(Byte.valueOf(b11));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Byte.valueOf(b11));
        }
        return linkedHashMap;
    }

    /* renamed from: ag */
    public static final int m141594ag(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = jArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(Long.valueOf(jArr[i11])).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    @Nullable
    /* renamed from: ai */
    public static final Boolean m141596ai(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = zArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            boolean z11 = zArr[length];
            if (predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                return Boolean.valueOf(z11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @NotNull
    /* renamed from: aj */
    public static final <R, C extends Collection<? super R>> C m141597aj(@NotNull int[] iArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Integer, ? extends R> transform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (int i11 : iArr) {
            destination.add(transform.invoke(Integer.valueOf(i11)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: ak */
    public static final <R extends Comparable<? super R>> R m141598ak(double[] dArr, InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Double.valueOf(dArr[0]));
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                R rInvoke2 = selector.invoke(Double.valueOf(dArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: al */
    public static final Short m141599al(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length == 0) {
            return null;
        }
        short s11 = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short s12 = sArr[i11];
                if (s11 < s12) {
                    s11 = s12;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Short.valueOf(s11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: am */
    public static final double m141600am(long[] jArr, InterfaceC39210l<? super Long, Double> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Long.valueOf(jArr[0])).doubleValue();
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Long.valueOf(jArr[i11])).doubleValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: an */
    public static final <R> R m141601an(float[] fArr, Comparator<? super R> comparator, InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Float.valueOf(fArr[0]));
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                Object obj2 = (R) selector.invoke(Float.valueOf(fArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow")
    /* renamed from: ao */
    public static final boolean m141602ao(@NotNull boolean[] zArr, @NotNull Comparator<? super Boolean> comparator) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        boolean z11 = zArr[0];
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                boolean z12 = zArr[i11];
                if (comparator.compare(Boolean.valueOf(z11), Boolean.valueOf(z12)) > 0) {
                    z11 = z12;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return z11;
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: ap */
    public static final double m141603ap(@NotNull double[] dArr, @NotNull Random random) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (dArr.length != 0) {
            return dArr[random.nextInt(dArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: aq */
    public static final Double m141604aq(@NotNull double[] dArr, @NotNull InterfaceC39215q<? super Integer, ? super Double, ? super Double, Double> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0];
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                dDoubleValue = operation.invoke(Integer.valueOf(i11), Double.valueOf(dDoubleValue), Double.valueOf(dArr[i11])).doubleValue();
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    /* renamed from: ar */
    public static void m141605ar(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        int length = (bArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iM142388ze = m142388ze(bArr);
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            byte b11 = bArr[i11];
            bArr[i11] = bArr[iM142388ze];
            bArr[iM142388ze] = b11;
            iM142388ze--;
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: as */
    public static final <R> List<R> m141606as(short[] sArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Short, ? extends R> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (sArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(sArr.length + 1);
        arrayList.add(r11);
        int length = sArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Short.valueOf(sArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: at */
    public static final void m141607at(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        m141639bt(sArr, Random.Default);
    }

    @NotNull
    /* renamed from: au */
    public static final List<Long> m141608au(@NotNull long[] jArr, @NotNull C41568l indices) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : C35407q.m143072s(C35407q.m143028k1(jArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1));
    }

    @NotNull
    /* renamed from: av */
    public static final char[] m141609av(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length == 0) {
            return cArr;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        C35645f0.m144275o(cArrCopyOf, "copyOf(...)");
        C35407q.m142879I3(cArrCopyOf);
        return cArrCopyOf;
    }

    @NotNull
    /* renamed from: aw */
    public static final Set<Character> m141610aw(@NotNull char[] cArr, @NotNull Iterable<Character> other) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Character> setM141865iz = m141865iz(cArr);
        C35396m0.m142713J0(setM141865iz, other);
        return setM141865iz;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35063f
    /* renamed from: ax */
    public static final int m141611ax(short[] sArr, InterfaceC39210l<? super Short, Integer> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (short s11 : sArr) {
            iIntValue += selector.invoke(Short.valueOf(s11)).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: ay */
    public static final List<Float> m141612ay(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140817Ce = m140817Ce(fArr); -1 < iM140817Ce; iM140817Ce--) {
            if (!predicate.invoke(Float.valueOf(fArr[iM140817Ce])).booleanValue()) {
                return m142126r9(fArr, iM140817Ce + 1);
            }
        }
        return m141317Ry(fArr);
    }

    @NotNull
    /* renamed from: az */
    public static final List<Double> m141613az(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d11 : dArr) {
            arrayList.add(Double.valueOf(d11));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b6 */
    public static final <K, V> Map<K, V> m141615b6(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(jArr.length), 16));
        for (long j11 : jArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Long.valueOf(j11));
            linkedHashMap.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: b7 */
    public static final <V> Map<Float, V> m141616b7(float[] fArr, InterfaceC39210l<? super Float, ? extends V> valueSelector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(fArr.length), 16));
        for (float f11 : fArr) {
            linkedHashMap.put(Float.valueOf(f11), valueSelector.invoke(Float.valueOf(f11)));
        }
        return linkedHashMap;
    }

    @InterfaceC35063f
    /* renamed from: b8 */
    public static final short m141617b8(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return sArr[2];
    }

    @NotNull
    /* renamed from: b9 */
    public static final List<Long> m141618b9(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return C35411r0.m143288a6(m141993mz(jArr));
    }

    @NotNull
    /* renamed from: bA */
    public static final <R> List<Pair<Byte, R>> m141619bA(@NotNull byte[] bArr, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(other, "other");
        int length = bArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(C35632j1.m144207a(Byte.valueOf(bArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: ba */
    public static final float m141620ba(float[] fArr, int i11, InterfaceC39210l<? super Integer, Float> defaultValue) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= fArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).floatValue() : fArr[i11];
    }

    @NotNull
    /* renamed from: bb */
    public static final List<Boolean> m141621bb(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (boolean z11 : zArr) {
            if (!predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z11));
            }
        }
        return arrayList;
    }

    /* renamed from: bc */
    public static final <T> T m141622bc(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : tArr) {
            if (predicate.invoke(t11).booleanValue()) {
                return t11;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC38925j(name = "flatMapIndexedSequence")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: bd */
    public static final <T, R> List<R> m141623bd(T[] tArr, InterfaceC39214p<? super Integer, ? super T, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142730t0(arrayList, transform.invoke(Integer.valueOf(i12), tArr[i11]));
            i11++;
            i12++;
        }
        return arrayList;
    }

    /* renamed from: be */
    public static final void m141624be(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, C35487h2> action) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (float f11 : fArr) {
            action.invoke(Float.valueOf(f11));
        }
    }

    @NotNull
    /* renamed from: bf */
    public static final <K, V> Map<K, List<V>> m141625bf(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Byte, ? extends V> valueTransform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (byte b11 : bArr) {
            K kInvoke = keySelector.invoke(Byte.valueOf(b11));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(Byte.valueOf(b11)));
        }
        return linkedHashMap;
    }

    /* renamed from: bg */
    public static final <T> int m141626bg(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = tArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(tArr[i11]).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    @Nullable
    /* renamed from: bi */
    public static final Byte m141628bi(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length == 0) {
            return null;
        }
        return Byte.valueOf(bArr[bArr.length - 1]);
    }

    @NotNull
    /* renamed from: bj */
    public static final <R, C extends Collection<? super R>> C m141629bj(@NotNull long[] jArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Long, ? extends R> transform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (long j11 : jArr) {
            destination.add(transform.invoke(Long.valueOf(j11)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: bk */
    public static final <R extends Comparable<? super R>> R m141630bk(float[] fArr, InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Float.valueOf(fArr[0]));
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                R rInvoke2 = selector.invoke(Float.valueOf(fArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: bl */
    public static final byte m141631bl(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        byte b11 = bArr[0];
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte b12 = bArr[i11];
                if (b11 < b12) {
                    b11 = b12;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return b11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: bm */
    public static final <T> double m141632bm(T[] tArr, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(tArr[0]).doubleValue();
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(tArr[i11]).doubleValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: bn */
    public static final <R> R m141633bn(int[] iArr, Comparator<? super R> comparator, InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Integer.valueOf(iArr[0]));
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                Object obj2 = (R) selector.invoke(Integer.valueOf(iArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* renamed from: bo */
    public static final boolean m141634bo(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return bArr.length == 0;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: bp */
    public static final float m141635bp(float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return m141666cp(fArr, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: bq */
    public static final Float m141636bq(@NotNull float[] fArr, @NotNull InterfaceC39215q<? super Integer, ? super Float, ? super Float, Float> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                fFloatValue = operation.invoke(Integer.valueOf(i11), Float.valueOf(fFloatValue), Float.valueOf(fArr[i11])).floatValue();
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: br */
    public static void m141637br(@NotNull byte[] bArr, int i11, int i12) {
        C35645f0.m144276p(bArr, "<this>");
        AbstractC35368d.Companion.m142478d(i11, i12, bArr.length);
        int i13 = (i11 + i12) / 2;
        if (i11 == i13) {
            return;
        }
        int i14 = i12 - 1;
        while (i11 < i13) {
            byte b11 = bArr[i11];
            bArr[i11] = bArr[i14];
            bArr[i14] = b11;
            i14--;
            i11++;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: bs */
    public static final <R> List<R> m141638bs(boolean[] zArr, R r11, InterfaceC39215q<? super Integer, ? super R, ? super Boolean, ? extends R> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (zArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(zArr.length + 1);
        arrayList.add(r11);
        int length = zArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Boolean.valueOf(zArr[i11]));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: bt */
    public static final void m141639bt(@NotNull short[] sArr, @NotNull Random random) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(random, "random");
        for (int iM140945Ge = m140945Ge(sArr); iM140945Ge > 0; iM140945Ge--) {
            int iNextInt = random.nextInt(iM140945Ge + 1);
            short s11 = sArr[iM140945Ge];
            sArr[iM140945Ge] = sArr[iNextInt];
            sArr[iNextInt] = s11;
        }
    }

    @NotNull
    /* renamed from: bu */
    public static final <T> List<T> m141640bu(@NotNull T[] tArr, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(tArr[it.next().intValue()]);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: bv */
    public static final double[] m141641bv(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            return dArr;
        }
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        C35645f0.m144275o(dArrCopyOf, "copyOf(...)");
        C35407q.m142891K3(dArrCopyOf);
        return dArrCopyOf;
    }

    @NotNull
    /* renamed from: bw */
    public static final Set<Double> m141642bw(@NotNull double[] dArr, @NotNull Iterable<Double> other) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Double> setM141897jz = m141897jz(dArr);
        C35396m0.m142713J0(setM141897jz, other);
        return setM141897jz;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35063f
    /* renamed from: bx */
    public static final int m141643bx(boolean[] zArr, InterfaceC39210l<? super Boolean, Integer> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (boolean z11 : zArr) {
            iIntValue += selector.invoke(Boolean.valueOf(z11)).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: bz */
    public static final List<Float> m141644bz(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f11 : fArr) {
            arrayList.add(Float.valueOf(f11));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: c6 */
    public static final <T, K, V> Map<K, V> m141646c6(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(tArr.length), 16));
        for (AbstractC0000a.a aVar : tArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(aVar);
            linkedHashMap.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: c7 */
    public static final <V> Map<Integer, V> m141647c7(int[] iArr, InterfaceC39210l<? super Integer, ? extends V> valueSelector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(iArr.length), 16));
        for (int i11 : iArr) {
            linkedHashMap.put(Integer.valueOf(i11), valueSelector.invoke(Integer.valueOf(i11)));
        }
        return linkedHashMap;
    }

    @InterfaceC35063f
    /* renamed from: c8 */
    public static final boolean m141648c8(boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return zArr[2];
    }

    @NotNull
    /* renamed from: c9 */
    public static final <T> List<T> m141649c9(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return C35411r0.m143288a6(m142025nz(tArr));
    }

    @NotNull
    /* renamed from: cA */
    public static final <R, V> List<V> m141650cA(@NotNull byte[] bArr, @NotNull Iterable<? extends R> other, @NotNull InterfaceC39214p<? super Byte, ? super R, ? extends V> transform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int length = bArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(transform.invoke(Byte.valueOf(bArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: ca */
    public static final int m141651ca(int[] iArr, int i11, InterfaceC39210l<? super Integer, Integer> defaultValue) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= iArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).intValue() : iArr[i11];
    }

    @NotNull
    /* renamed from: cb */
    public static <T> List<T> m141652cb(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return (List) m141684db(tArr, new ArrayList());
    }

    /* renamed from: cc */
    public static short m141653cc(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length != 0) {
            return sArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC38925j(name = "flatMapIndexedSequenceTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: cd */
    public static final <T, R, C extends Collection<? super R>> C m141654cd(T[] tArr, C destination, InterfaceC39214p<? super Integer, ? super T, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int length = tArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C35396m0.m142730t0(destination, transform.invoke(Integer.valueOf(i12), tArr[i11]));
            i11++;
            i12++;
        }
        return destination;
    }

    /* renamed from: ce */
    public static final void m141655ce(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, C35487h2> action) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (int i11 : iArr) {
            action.invoke(Integer.valueOf(i11));
        }
    }

    @NotNull
    /* renamed from: cf */
    public static final <K> Map<K, List<Character>> m141656cf(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (char c11 : cArr) {
            K kInvoke = keySelector.invoke(Character.valueOf(c11));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Character.valueOf(c11));
        }
        return linkedHashMap;
    }

    /* renamed from: cg */
    public static final int m141657cg(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = sArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(Short.valueOf(sArr[i11])).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    @Nullable
    /* renamed from: ci */
    public static final Byte m141659ci(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = bArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            byte b11 = bArr[length];
            if (predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                return Byte.valueOf(b11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @NotNull
    /* renamed from: cj */
    public static final <T, R, C extends Collection<? super R>> C m141660cj(@NotNull T[] tArr, @NotNull C destination, @NotNull InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (T t11 : tArr) {
            destination.add(transform.invoke(t11));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: ck */
    public static final <R extends Comparable<? super R>> R m141661ck(int[] iArr, InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Integer.valueOf(iArr[0]));
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                R rInvoke2 = selector.invoke(Integer.valueOf(iArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: cl */
    public static final char m141662cl(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        char c11 = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                char c12 = cArr[i11];
                if (C35645f0.m144280t(c11, c12) < 0) {
                    c11 = c12;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return c11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: cm */
    public static final double m141663cm(short[] sArr, InterfaceC39210l<? super Short, Double> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Short.valueOf(sArr[0])).doubleValue();
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Short.valueOf(sArr[i11])).doubleValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: cn */
    public static final <R> R m141664cn(long[] jArr, Comparator<? super R> comparator, InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Long.valueOf(jArr[0]));
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                Object obj2 = (R) selector.invoke(Long.valueOf(jArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* renamed from: co */
    public static final boolean m141665co(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (byte b11 : bArr) {
            if (predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: cp */
    public static final float m141666cp(@NotNull float[] fArr, @NotNull Random random) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (fArr.length != 0) {
            return fArr[random.nextInt(fArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: cq */
    public static final Integer m141667cq(@NotNull int[] iArr, @NotNull InterfaceC39215q<? super Integer, ? super Integer, ? super Integer, Integer> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (iArr.length == 0) {
            return null;
        }
        int iIntValue = iArr[0];
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                iIntValue = operation.invoke(Integer.valueOf(i11), Integer.valueOf(iIntValue), Integer.valueOf(iArr[i11])).intValue();
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return Integer.valueOf(iIntValue);
    }

    /* renamed from: cr */
    public static final void m141668cr(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        int length = (cArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iM140753Ae = m140753Ae(cArr);
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            char c11 = cArr[i11];
            cArr[i11] = cArr[iM140753Ae];
            cArr[iM140753Ae] = c11;
            iM140753Ae--;
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: cs */
    public static final List<Byte> m141669cs(byte[] bArr, InterfaceC39214p<? super Byte, ? super Byte, Byte> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (bArr.length == 0) {
            return C35381h0.m142535J();
        }
        byte bByteValue = bArr[0];
        ArrayList arrayList = new ArrayList(bArr.length);
        arrayList.add(Byte.valueOf(bByteValue));
        int length = bArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            bByteValue = operation.invoke(Byte.valueOf(bByteValue), Byte.valueOf(bArr[i11])).byteValue();
            arrayList.add(Byte.valueOf(bByteValue));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: ct */
    public static final void m141670ct(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        m141701dt(zArr, Random.Default);
    }

    @NotNull
    /* renamed from: cu */
    public static final <T> List<T> m141671cu(@NotNull T[] tArr, @NotNull C41568l indices) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : C35407q.m143078t(C35407q.m143033l1(tArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1));
    }

    @NotNull
    /* renamed from: cv */
    public static final float[] m141672cv(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            return fArr;
        }
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        C35645f0.m144275o(fArrCopyOf, "copyOf(...)");
        C35407q.m142903M3(fArrCopyOf);
        return fArrCopyOf;
    }

    @NotNull
    /* renamed from: cw */
    public static final Set<Float> m141673cw(@NotNull float[] fArr, @NotNull Iterable<Float> other) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Float> setM141929kz = m141929kz(fArr);
        C35396m0.m142713J0(setM141929kz, other);
        return setM141929kz;
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: cx */
    public static final long m141674cx(byte[] bArr, InterfaceC39210l<? super Byte, Long> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jLongValue = 0;
        for (byte b11 : bArr) {
            jLongValue += selector.invoke(Byte.valueOf(b11)).longValue();
        }
        return jLongValue;
    }

    @NotNull
    /* renamed from: cy */
    public static final List<Integer> m141675cy(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140849De = m140849De(iArr); -1 < iM140849De; iM140849De--) {
            if (!predicate.invoke(Integer.valueOf(iArr[iM140849De])).booleanValue()) {
                return m142158s9(iArr, iM140849De + 1);
            }
        }
        return m141349Sy(iArr);
    }

    @NotNull
    /* renamed from: cz */
    public static List<Integer> m141676cz(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i11 : iArr) {
            arrayList.add(Integer.valueOf(i11));
        }
        return arrayList;
    }

    /* renamed from: d5 */
    public static final boolean m141677d5(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (byte b11 : bArr) {
            if (!predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: d6 */
    public static final <K, V> Map<K, V> m141678d6(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(sArr.length), 16));
        for (short s11 : sArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Short.valueOf(s11));
            linkedHashMap.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: d7 */
    public static final <V> Map<Long, V> m141679d7(long[] jArr, InterfaceC39210l<? super Long, ? extends V> valueSelector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(jArr.length), 16));
        for (long j11 : jArr) {
            linkedHashMap.put(Long.valueOf(j11), valueSelector.invoke(Long.valueOf(j11)));
        }
        return linkedHashMap;
    }

    @InterfaceC35063f
    /* renamed from: d8 */
    public static final byte m141680d8(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return bArr[3];
    }

    @NotNull
    /* renamed from: d9 */
    public static final List<Short> m141681d9(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return C35411r0.m143288a6(m142057oz(sArr));
    }

    @NotNull
    /* renamed from: dA */
    public static final List<Pair<Byte, Byte>> m141682dA(@NotNull byte[] bArr, @NotNull byte[] other) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(bArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(Byte.valueOf(bArr[i11]), Byte.valueOf(other[i11])));
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: da */
    public static final long m141683da(long[] jArr, int i11, InterfaceC39210l<? super Integer, Long> defaultValue) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= jArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).longValue() : jArr[i11];
    }

    @NotNull
    /* renamed from: db */
    public static final <C extends Collection<? super T>, T> C m141684db(@NotNull T[] tArr, @NotNull C destination) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (T t11 : tArr) {
            if (t11 != null) {
                destination.add(t11);
            }
        }
        return destination;
    }

    /* renamed from: dc */
    public static final short m141685dc(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (short s11 : sArr) {
            if (predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                return s11;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC38925j(name = "flatMapSequence")
    @InterfaceC36586s0
    @NotNull
    @InterfaceC35332b1(version = "1.4")
    /* renamed from: dd */
    public static final <T, R> List<R> m141686dd(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (T t11 : tArr) {
            C35396m0.m142730t0(arrayList, transform.invoke(t11));
        }
        return arrayList;
    }

    /* renamed from: de */
    public static final void m141687de(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, C35487h2> action) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (long j11 : jArr) {
            action.invoke(Long.valueOf(j11));
        }
    }

    @NotNull
    /* renamed from: df */
    public static final <K, V> Map<K, List<V>> m141688df(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Character, ? extends V> valueTransform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (char c11 : cArr) {
            K kInvoke = keySelector.invoke(Character.valueOf(c11));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(Character.valueOf(c11)));
        }
        return linkedHashMap;
    }

    /* renamed from: dg */
    public static final int m141689dg(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = zArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(Boolean.valueOf(zArr[i11])).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    @Nullable
    /* renamed from: di */
    public static final Character m141691di(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length == 0) {
            return null;
        }
        return Character.valueOf(cArr[cArr.length - 1]);
    }

    @NotNull
    /* renamed from: dj */
    public static final <R, C extends Collection<? super R>> C m141692dj(@NotNull short[] sArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Short, ? extends R> transform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (short s11 : sArr) {
            destination.add(transform.invoke(Short.valueOf(s11)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: dk */
    public static final <R extends Comparable<? super R>> R m141693dk(long[] jArr, InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Long.valueOf(jArr[0]));
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                R rInvoke2 = selector.invoke(Long.valueOf(jArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: dl */
    public static final double m141694dl(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dMax = dArr[0];
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                dMax = Math.max(dMax, dArr[i11]);
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return dMax;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: dm */
    public static final double m141695dm(boolean[] zArr, InterfaceC39210l<? super Boolean, Double> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Boolean.valueOf(zArr[0])).doubleValue();
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Boolean.valueOf(zArr[i11])).doubleValue());
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: dn */
    public static final <T, R> R m141696dn(T[] tArr, Comparator<? super R> comparator, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(tArr[0]);
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                Object obj2 = (R) selector.invoke(tArr[i11]);
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: dp */
    public static final int m141697dp(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return m141729ep(iArr, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: dq */
    public static final Long m141698dq(@NotNull long[] jArr, @NotNull InterfaceC39215q<? super Integer, ? super Long, ? super Long, Long> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (jArr.length == 0) {
            return null;
        }
        long jLongValue = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                jLongValue = operation.invoke(Integer.valueOf(i11), Long.valueOf(jLongValue), Long.valueOf(jArr[i11])).longValue();
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Long.valueOf(jLongValue);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: dr */
    public static final void m141699dr(@NotNull char[] cArr, int i11, int i12) {
        C35645f0.m144276p(cArr, "<this>");
        AbstractC35368d.Companion.m142478d(i11, i12, cArr.length);
        int i13 = (i11 + i12) / 2;
        if (i11 == i13) {
            return;
        }
        int i14 = i12 - 1;
        while (i11 < i13) {
            char c11 = cArr[i11];
            cArr[i11] = cArr[i14];
            cArr[i14] = c11;
            i14--;
            i11++;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: ds */
    public static final List<Character> m141700ds(char[] cArr, InterfaceC39214p<? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (cArr.length == 0) {
            return C35381h0.m142535J();
        }
        char c11 = cArr[0];
        ArrayList arrayList = new ArrayList(cArr.length);
        arrayList.add(Character.valueOf(c11));
        int length = cArr.length;
        int i11 = 1;
        while (i11 < length) {
            Character chInvoke = operation.invoke(Character.valueOf(c11), Character.valueOf(cArr[i11]));
            char cCharValue = chInvoke.charValue();
            arrayList.add(chInvoke);
            i11++;
            c11 = cCharValue;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: dt */
    public static final void m141701dt(@NotNull boolean[] zArr, @NotNull Random random) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(random, "random");
        for (int iM140977He = m140977He(zArr); iM140977He > 0; iM140977He--) {
            int iNextInt = random.nextInt(iM140977He + 1);
            boolean z11 = zArr[iM140977He];
            zArr[iM140977He] = zArr[iNextInt];
            zArr[iNextInt] = z11;
        }
    }

    @NotNull
    /* renamed from: du */
    public static final List<Short> m141702du(@NotNull short[] sArr, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(Short.valueOf(sArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: dv */
    public static final int[] m141703dv(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length == 0) {
            return iArr;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        C35407q.m142915O3(iArrCopyOf);
        return iArrCopyOf;
    }

    @NotNull
    /* renamed from: dw */
    public static final Set<Integer> m141704dw(@NotNull int[] iArr, @NotNull Iterable<Integer> other) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Integer> setM141961lz = m141961lz(iArr);
        C35396m0.m142713J0(setM141961lz, other);
        return setM141961lz;
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: dx */
    public static final long m141705dx(char[] cArr, InterfaceC39210l<? super Character, Long> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jLongValue = 0;
        for (char c11 : cArr) {
            jLongValue += selector.invoke(Character.valueOf(c11)).longValue();
        }
        return jLongValue;
    }

    @NotNull
    /* renamed from: dy */
    public static final List<Long> m141706dy(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140881Ee = m140881Ee(jArr); -1 < iM140881Ee; iM140881Ee--) {
            if (!predicate.invoke(Long.valueOf(jArr[iM140881Ee])).booleanValue()) {
                return m142190t9(jArr, iM140881Ee + 1);
            }
        }
        return m141381Ty(jArr);
    }

    @NotNull
    /* renamed from: dz */
    public static final List<Long> m141707dz(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j11 : jArr) {
            arrayList.add(Long.valueOf(j11));
        }
        return arrayList;
    }

    /* renamed from: e5 */
    public static final boolean m141708e5(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (char c11 : cArr) {
            if (!predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: e6 */
    public static final <K, V> Map<K, V> m141709e6(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(zArr.length), 16));
        for (boolean z11 : zArr) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Boolean.valueOf(z11));
            linkedHashMap.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: e7 */
    public static final <K, V> Map<K, V> m141710e7(@NotNull K[] kArr, @NotNull InterfaceC39210l<? super K, ? extends V> valueSelector) {
        C35645f0.m144276p(kArr, "<this>");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(kArr.length), 16));
        for (K k11 : kArr) {
            linkedHashMap.put(k11, valueSelector.invoke(k11));
        }
        return linkedHashMap;
    }

    @InterfaceC35063f
    /* renamed from: e8 */
    public static final char m141711e8(char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return cArr[3];
    }

    @NotNull
    /* renamed from: e9 */
    public static final List<Boolean> m141712e9(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return C35411r0.m143288a6(m142089pz(zArr));
    }

    @NotNull
    /* renamed from: eA */
    public static final <V> List<V> m141713eA(@NotNull byte[] bArr, @NotNull byte[] other, @NotNull InterfaceC39214p<? super Byte, ? super Byte, ? extends V> transform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(bArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Byte.valueOf(bArr[i11]), Byte.valueOf(other[i11])));
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: ea */
    public static final <T> T m141714ea(T[] tArr, int i11, InterfaceC39210l<? super Integer, ? extends T> defaultValue) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= tArr.length) ? defaultValue.invoke(Integer.valueOf(i11)) : tArr[i11];
    }

    @NotNull
    /* renamed from: eb */
    public static final <C extends Collection<? super Byte>> C m141715eb(@NotNull byte[] bArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (byte b11 : bArr) {
            if (!predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                destination.add(Byte.valueOf(b11));
            }
        }
        return destination;
    }

    /* renamed from: ec */
    public static final boolean m141716ec(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        if (zArr.length != 0) {
            return zArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC38925j(name = "flatMapSequenceTo")
    @InterfaceC36586s0
    @NotNull
    @InterfaceC35332b1(version = "1.4")
    /* renamed from: ed */
    public static final <T, R, C extends Collection<? super R>> C m141717ed(@NotNull T[] tArr, @NotNull C destination, @NotNull InterfaceC39210l<? super T, ? extends InterfaceC36625m<? extends R>> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (T t11 : tArr) {
            C35396m0.m142730t0(destination, transform.invoke(t11));
        }
        return destination;
    }

    /* renamed from: ee */
    public static final <T> void m141718ee(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, C35487h2> action) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (T t11 : tArr) {
            action.invoke(t11);
        }
    }

    @NotNull
    /* renamed from: ef */
    public static final <K> Map<K, List<Double>> m141719ef(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends K> keySelector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (double d11 : dArr) {
            K kInvoke = keySelector.invoke(Double.valueOf(d11));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Double.valueOf(d11));
        }
        return linkedHashMap;
    }

    /* renamed from: eg */
    public static final int m141720eg(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(Byte.valueOf(bArr[length])).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @Nullable
    /* renamed from: ei */
    public static final Character m141722ei(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = cArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            char c11 = cArr[length];
            if (predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                return Character.valueOf(c11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @NotNull
    /* renamed from: ej */
    public static final <R, C extends Collection<? super R>> C m141723ej(@NotNull boolean[] zArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Boolean, ? extends R> transform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (boolean z11 : zArr) {
            destination.add(transform.invoke(Boolean.valueOf(z11)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: ek */
    public static final <T, R extends Comparable<? super R>> R m141724ek(T[] tArr, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(tArr[0]);
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                R rInvoke2 = selector.invoke(tArr[i11]);
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: el */
    public static final double m141725el(@NotNull Double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = dArr[0].doubleValue();
        int iM140913Fe = m140913Fe(dArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, dArr[i11].doubleValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: em */
    public static final float m141726em(byte[] bArr, InterfaceC39210l<? super Byte, Float> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Byte.valueOf(bArr[0])).floatValue();
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Byte.valueOf(bArr[i11])).floatValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: en */
    public static final <R> R m141727en(short[] sArr, Comparator<? super R> comparator, InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Short.valueOf(sArr[0]));
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                Object obj2 = (R) selector.invoke(Short.valueOf(sArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* renamed from: eo */
    public static final boolean m141728eo(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return cArr.length == 0;
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: ep */
    public static final int m141729ep(@NotNull int[] iArr, @NotNull Random random) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (iArr.length != 0) {
            return iArr[random.nextInt(iArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: eq */
    public static final <S, T extends S> S m141730eq(@NotNull T[] tArr, @NotNull InterfaceC39215q<? super Integer, ? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (tArr.length == 0) {
            return null;
        }
        S sInvoke = (Object) tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                sInvoke = operation.invoke(Integer.valueOf(i11), sInvoke, (Object) tArr[i11]);
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return sInvoke;
    }

    /* renamed from: er */
    public static final void m141731er(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        int length = (dArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iM140785Be = m140785Be(dArr);
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            double d11 = dArr[i11];
            dArr[i11] = dArr[iM140785Be];
            dArr[iM140785Be] = d11;
            iM140785Be--;
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: es */
    public static final List<Double> m141732es(double[] dArr, InterfaceC39214p<? super Double, ? super Double, Double> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (dArr.length == 0) {
            return C35381h0.m142535J();
        }
        double dDoubleValue = dArr[0];
        ArrayList arrayList = new ArrayList(dArr.length);
        arrayList.add(Double.valueOf(dDoubleValue));
        int length = dArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            dDoubleValue = operation.invoke(Double.valueOf(dDoubleValue), Double.valueOf(dArr[i11])).doubleValue();
            arrayList.add(Double.valueOf(dDoubleValue));
        }
        return arrayList;
    }

    /* renamed from: et */
    public static byte m141733et(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        int length = bArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return bArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @NotNull
    /* renamed from: eu */
    public static final List<Short> m141734eu(@NotNull short[] sArr, @NotNull C41568l indices) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : C35407q.m143084u(C35407q.m143038m1(sArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1));
    }

    @NotNull
    /* renamed from: ev */
    public static final long[] m141735ev(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length == 0) {
            return jArr;
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        C35407q.m142927Q3(jArrCopyOf);
        return jArrCopyOf;
    }

    @NotNull
    /* renamed from: ew */
    public static final Set<Long> m141736ew(@NotNull long[] jArr, @NotNull Iterable<Long> other) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Long> setM141993mz = m141993mz(jArr);
        C35396m0.m142713J0(setM141993mz, other);
        return setM141993mz;
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: ex */
    public static final long m141737ex(double[] dArr, InterfaceC39210l<? super Double, Long> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jLongValue = 0;
        for (double d11 : dArr) {
            jLongValue += selector.invoke(Double.valueOf(d11)).longValue();
        }
        return jLongValue;
    }

    @NotNull
    /* renamed from: ey */
    public static final <T> List<T> m141738ey(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140913Fe = m140913Fe(tArr); -1 < iM140913Fe; iM140913Fe--) {
            if (!predicate.invoke(tArr[iM140913Fe]).booleanValue()) {
                return m142222u9(tArr, iM140913Fe + 1);
            }
        }
        return m141414Uy(tArr);
    }

    @NotNull
    /* renamed from: ez */
    public static <T> List<T> m141739ez(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return new ArrayList(C35381h0.m142559v(tArr, false, 1, null));
    }

    /* renamed from: f5 */
    public static final boolean m141740f5(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (double d11 : dArr) {
            if (!predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: f6 */
    public static final <K> Map<K, Byte> m141741f6(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends K> keySelector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(bArr.length), 16));
        for (byte b11 : bArr) {
            linkedHashMap.put(keySelector.invoke(Byte.valueOf(b11)), Byte.valueOf(b11));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: f7 */
    public static final <V> Map<Short, V> m141742f7(short[] sArr, InterfaceC39210l<? super Short, ? extends V> valueSelector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(sArr.length), 16));
        for (short s11 : sArr) {
            linkedHashMap.put(Short.valueOf(s11), valueSelector.invoke(Short.valueOf(s11)));
        }
        return linkedHashMap;
    }

    @InterfaceC35063f
    /* renamed from: f8 */
    public static final double m141743f8(double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return dArr[3];
    }

    @NotNull
    /* renamed from: f9 */
    public static final <K> List<Byte> m141744f9(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends K> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (byte b11 : bArr) {
            if (hashSet.add(selector.invoke(Byte.valueOf(b11)))) {
                arrayList.add(Byte.valueOf(b11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: fA */
    public static final <R> List<Pair<Byte, R>> m141745fA(@NotNull byte[] bArr, @NotNull R[] other) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(bArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            byte b11 = bArr[i11];
            arrayList.add(C35632j1.m144207a(Byte.valueOf(b11), other[i11]));
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: fa */
    public static final short m141746fa(short[] sArr, int i11, InterfaceC39210l<? super Integer, Short> defaultValue) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= sArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).shortValue() : sArr[i11];
    }

    @NotNull
    /* renamed from: fb */
    public static final <C extends Collection<? super Character>> C m141747fb(@NotNull char[] cArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (char c11 : cArr) {
            if (!predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                destination.add(Character.valueOf(c11));
            }
        }
        return destination;
    }

    /* renamed from: fc */
    public static final boolean m141748fc(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (boolean z11 : zArr) {
            if (predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                return z11;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: fd */
    public static final <R, C extends Collection<? super R>> C m141749fd(@NotNull byte[] bArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Byte, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (byte b11 : bArr) {
            C35396m0.m142729s0(destination, transform.invoke(Byte.valueOf(b11)));
        }
        return destination;
    }

    /* renamed from: fe */
    public static final void m141750fe(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, C35487h2> action) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (short s11 : sArr) {
            action.invoke(Short.valueOf(s11));
        }
    }

    @NotNull
    /* renamed from: ff */
    public static final <K, V> Map<K, List<V>> m141751ff(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Double, ? extends V> valueTransform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (double d11 : dArr) {
            K kInvoke = keySelector.invoke(Double.valueOf(d11));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(Double.valueOf(d11)));
        }
        return linkedHashMap;
    }

    /* renamed from: fg */
    public static final int m141752fg(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(Character.valueOf(cArr[length])).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @Nullable
    /* renamed from: fi */
    public static final Double m141754fi(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        return Double.valueOf(dArr[dArr.length - 1]);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: fj */
    public static final <R extends Comparable<? super R>> Boolean m141755fj(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            return null;
        }
        boolean z11 = zArr[0];
        int iM140977He = m140977He(zArr);
        if (iM140977He == 0) {
            return Boolean.valueOf(z11);
        }
        R rInvoke = selector.invoke(Boolean.valueOf(z11));
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                boolean z12 = zArr[i11];
                R rInvoke2 = selector.invoke(Boolean.valueOf(z12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    z11 = z12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return Boolean.valueOf(z11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: fk */
    public static final <R extends Comparable<? super R>> R m141756fk(short[] sArr, InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Short.valueOf(sArr[0]));
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                R rInvoke2 = selector.invoke(Short.valueOf(sArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: fl */
    public static final float m141757fl(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fMax = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                fMax = Math.max(fMax, fArr[i11]);
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return fMax;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: fm */
    public static final float m141758fm(char[] cArr, InterfaceC39210l<? super Character, Float> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Character.valueOf(cArr[0])).floatValue();
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Character.valueOf(cArr[i11])).floatValue());
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: fn */
    public static final <R> R m141759fn(boolean[] zArr, Comparator<? super R> comparator, InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Boolean.valueOf(zArr[0]));
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                Object obj2 = (R) selector.invoke(Boolean.valueOf(zArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* renamed from: fo */
    public static final boolean m141760fo(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (char c11 : cArr) {
            if (predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: fp */
    public static final long m141761fp(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return m141793gp(jArr, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: fq */
    public static final Short m141762fq(@NotNull short[] sArr, @NotNull InterfaceC39215q<? super Integer, ? super Short, ? super Short, Short> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (sArr.length == 0) {
            return null;
        }
        short sShortValue = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                sShortValue = operation.invoke(Integer.valueOf(i11), Short.valueOf(sShortValue), Short.valueOf(sArr[i11])).shortValue();
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Short.valueOf(sShortValue);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: fr */
    public static final void m141763fr(@NotNull double[] dArr, int i11, int i12) {
        C35645f0.m144276p(dArr, "<this>");
        AbstractC35368d.Companion.m142478d(i11, i12, dArr.length);
        int i13 = (i11 + i12) / 2;
        if (i11 == i13) {
            return;
        }
        int i14 = i12 - 1;
        while (i11 < i13) {
            double d11 = dArr[i11];
            dArr[i11] = dArr[i14];
            dArr[i14] = d11;
            i14--;
            i11++;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: fs */
    public static final List<Float> m141764fs(float[] fArr, InterfaceC39214p<? super Float, ? super Float, Float> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (fArr.length == 0) {
            return C35381h0.m142535J();
        }
        float fFloatValue = fArr[0];
        ArrayList arrayList = new ArrayList(fArr.length);
        arrayList.add(Float.valueOf(fFloatValue));
        int length = fArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            fFloatValue = operation.invoke(Float.valueOf(fFloatValue), Float.valueOf(fArr[i11])).floatValue();
            arrayList.add(Float.valueOf(fFloatValue));
        }
        return arrayList;
    }

    /* renamed from: ft */
    public static final byte m141765ft(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Byte bValueOf = null;
        boolean z11 = false;
        for (byte b11 : bArr) {
            if (predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                bValueOf = Byte.valueOf(b11);
                z11 = true;
            }
        }
        if (!z11) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C35645f0.m144274n(bValueOf, "null cannot be cast to non-null type kotlin.Byte");
        return bValueOf.byteValue();
    }

    @NotNull
    /* renamed from: fu */
    public static final List<Boolean> m141766fu(@NotNull boolean[] zArr, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(zArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: fv */
    public static final <T extends Comparable<? super T>> T[] m141767fv(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length == 0) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length);
        C35645f0.m144275o(objArrCopyOf, "copyOf(...)");
        T[] tArr2 = (T[]) ((Comparable[]) objArrCopyOf);
        C35407q.m142951U3(tArr2);
        return tArr2;
    }

    @NotNull
    /* renamed from: fw */
    public static final <T> Set<T> m141768fw(@NotNull T[] tArr, @NotNull Iterable<? extends T> other) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<T> setM142025nz = m142025nz(tArr);
        C35396m0.m142713J0(setM142025nz, other);
        return setM142025nz;
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: fx */
    public static final long m141769fx(float[] fArr, InterfaceC39210l<? super Float, Long> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jLongValue = 0;
        for (float f11 : fArr) {
            jLongValue += selector.invoke(Float.valueOf(f11)).longValue();
        }
        return jLongValue;
    }

    @NotNull
    /* renamed from: fy */
    public static final List<Short> m141770fy(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140945Ge = m140945Ge(sArr); -1 < iM140945Ge; iM140945Ge--) {
            if (!predicate.invoke(Short.valueOf(sArr[iM140945Ge])).booleanValue()) {
                return m142254v9(sArr, iM140945Ge + 1);
            }
        }
        return m141447Vy(sArr);
    }

    @NotNull
    /* renamed from: fz */
    public static final List<Short> m141771fz(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s11 : sArr) {
            arrayList.add(Short.valueOf(s11));
        }
        return arrayList;
    }

    /* renamed from: g5 */
    public static final boolean m141772g5(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (float f11 : fArr) {
            if (!predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: g6 */
    public static final <K, V> Map<K, V> m141773g6(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Byte, ? extends V> valueTransform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(bArr.length), 16));
        for (byte b11 : bArr) {
            linkedHashMap.put(keySelector.invoke(Byte.valueOf(b11)), valueTransform.invoke(Byte.valueOf(b11)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: g7 */
    public static final <V> Map<Boolean, V> m141774g7(boolean[] zArr, InterfaceC39210l<? super Boolean, ? extends V> valueSelector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(zArr.length), 16));
        for (boolean z11 : zArr) {
            linkedHashMap.put(Boolean.valueOf(z11), valueSelector.invoke(Boolean.valueOf(z11)));
        }
        return linkedHashMap;
    }

    @InterfaceC35063f
    /* renamed from: g8 */
    public static final float m141775g8(float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return fArr[3];
    }

    @NotNull
    /* renamed from: g9 */
    public static final <K> List<Character> m141776g9(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends K> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (char c11 : cArr) {
            if (hashSet.add(selector.invoke(Character.valueOf(c11)))) {
                arrayList.add(Character.valueOf(c11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: gA */
    public static final <R, V> List<V> m141777gA(@NotNull byte[] bArr, @NotNull R[] other, @NotNull InterfaceC39214p<? super Byte, ? super R, ? extends V> transform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(bArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Byte.valueOf(bArr[i11]), other[i11]));
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: ga */
    public static final boolean m141778ga(boolean[] zArr, int i11, InterfaceC39210l<? super Integer, Boolean> defaultValue) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= zArr.length) ? defaultValue.invoke(Integer.valueOf(i11)).booleanValue() : zArr[i11];
    }

    @NotNull
    /* renamed from: gb */
    public static final <C extends Collection<? super Double>> C m141779gb(@NotNull double[] dArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (double d11 : dArr) {
            if (!predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                destination.add(Double.valueOf(d11));
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: gc */
    public static final <T, R> R m141780gc(T[] tArr, InterfaceC39210l<? super T, ? extends R> transform) {
        R rInvoke;
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        int length = tArr.length;
        int i11 = 0;
        while (true) {
            if (i11 < length) {
                rInvoke = transform.invoke(tArr[i11]);
                if (rInvoke != null) {
                    break;
                }
                i11++;
            } else {
                rInvoke = null;
                break;
            }
        }
        if (rInvoke != null) {
            return rInvoke;
        }
        throw new NoSuchElementException("No element of the array was transformed to a non-null value.");
    }

    @NotNull
    /* renamed from: gd */
    public static final <R, C extends Collection<? super R>> C m141781gd(@NotNull char[] cArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Character, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (char c11 : cArr) {
            C35396m0.m142729s0(destination, transform.invoke(Character.valueOf(c11)));
        }
        return destination;
    }

    /* renamed from: ge */
    public static final void m141782ge(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, C35487h2> action) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (boolean z11 : zArr) {
            action.invoke(Boolean.valueOf(z11));
        }
    }

    @NotNull
    /* renamed from: gf */
    public static final <K> Map<K, List<Float>> m141783gf(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends K> keySelector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (float f11 : fArr) {
            K kInvoke = keySelector.invoke(Float.valueOf(f11));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Float.valueOf(f11));
        }
        return linkedHashMap;
    }

    /* renamed from: gg */
    public static final int m141784gg(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = dArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(Double.valueOf(dArr[length])).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: gh */
    public static final String m141785gh(@NotNull byte[] bArr, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Byte, ? extends CharSequence> interfaceC39210l) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        return ((StringBuilder) m141203Og(bArr, new StringBuilder(), separator, prefix, postfix, i11, truncated, interfaceC39210l)).toString();
    }

    @Nullable
    /* renamed from: gi */
    public static final Double m141786gi(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = dArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            double d11 = dArr[length];
            if (predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                return Double.valueOf(d11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: gj */
    public static final <R extends Comparable<? super R>> Byte m141787gj(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b11 = bArr[0];
        int iM142388ze = m142388ze(bArr);
        if (iM142388ze == 0) {
            return Byte.valueOf(b11);
        }
        R rInvoke = selector.invoke(Byte.valueOf(b11));
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte b12 = bArr[i11];
                R rInvoke2 = selector.invoke(Byte.valueOf(b12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    b11 = b12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Byte.valueOf(b11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: gk */
    public static final <R extends Comparable<? super R>> R m141788gk(boolean[] zArr, InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Boolean.valueOf(zArr[0]));
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                R rInvoke2 = selector.invoke(Boolean.valueOf(zArr[i11]));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: gl */
    public static final float m141789gl(@NotNull Float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = fArr[0].floatValue();
        int iM140913Fe = m140913Fe(fArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, fArr[i11].floatValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: gm */
    public static final float m141790gm(double[] dArr, InterfaceC39210l<? super Double, Float> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Double.valueOf(dArr[0])).floatValue();
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Double.valueOf(dArr[i11])).floatValue());
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: gn */
    public static final <R> R m141791gn(byte[] bArr, Comparator<? super R> comparator, InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Byte.valueOf(bArr[0]));
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                Object obj2 = (R) selector.invoke(Byte.valueOf(bArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* renamed from: go */
    public static final boolean m141792go(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return dArr.length == 0;
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: gp */
    public static final long m141793gp(@NotNull long[] jArr, @NotNull Random random) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (jArr.length != 0) {
            return jArr[random.nextInt(jArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: gq */
    public static final Boolean m141794gq(@NotNull boolean[] zArr, @NotNull InterfaceC39214p<? super Boolean, ? super Boolean, Boolean> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (zArr.length == 0) {
            return null;
        }
        boolean zBooleanValue = zArr[0];
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                zBooleanValue = operation.invoke(Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[i11])).booleanValue();
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* renamed from: gr */
    public static final void m141795gr(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        int length = (fArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iM140817Ce = m140817Ce(fArr);
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            float f11 = fArr[i11];
            fArr[i11] = fArr[iM140817Ce];
            fArr[iM140817Ce] = f11;
            iM140817Ce--;
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: gs */
    public static final List<Integer> m141796gs(int[] iArr, InterfaceC39214p<? super Integer, ? super Integer, Integer> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (iArr.length == 0) {
            return C35381h0.m142535J();
        }
        int iIntValue = iArr[0];
        ArrayList arrayList = new ArrayList(iArr.length);
        arrayList.add(Integer.valueOf(iIntValue));
        int length = iArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            iIntValue = operation.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iArr[i11])).intValue();
            arrayList.add(Integer.valueOf(iIntValue));
        }
        return arrayList;
    }

    /* renamed from: gt */
    public static char m141797gt(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @NotNull
    /* renamed from: gu */
    public static final List<Boolean> m141798gu(@NotNull boolean[] zArr, @NotNull C41568l indices) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? C35381h0.m142535J() : C35407q.m143090v(C35407q.m143044n1(zArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1));
    }

    @NotNull
    /* renamed from: gv */
    public static final short[] m141799gv(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length == 0) {
            return sArr;
        }
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        C35407q.m142961W3(sArrCopyOf);
        return sArrCopyOf;
    }

    @NotNull
    /* renamed from: gw */
    public static final Set<Short> m141800gw(@NotNull short[] sArr, @NotNull Iterable<Short> other) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Short> setM142057oz = m142057oz(sArr);
        C35396m0.m142713J0(setM142057oz, other);
        return setM142057oz;
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: gx */
    public static final long m141801gx(int[] iArr, InterfaceC39210l<? super Integer, Long> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jLongValue = 0;
        for (int i11 : iArr) {
            jLongValue += selector.invoke(Integer.valueOf(i11)).longValue();
        }
        return jLongValue;
    }

    @NotNull
    /* renamed from: gy */
    public static final List<Boolean> m141802gy(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM140977He = m140977He(zArr); -1 < iM140977He; iM140977He--) {
            if (!predicate.invoke(Boolean.valueOf(zArr[iM140977He])).booleanValue()) {
                return m142286w9(zArr, iM140977He + 1);
            }
        }
        return m141480Wy(zArr);
    }

    @NotNull
    /* renamed from: gz */
    public static final List<Boolean> m141803gz(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z11 : zArr) {
            arrayList.add(Boolean.valueOf(z11));
        }
        return arrayList;
    }

    /* renamed from: h5 */
    public static final boolean m141804h5(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 : iArr) {
            if (!predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: h6 */
    public static final <K> Map<K, Character> m141805h6(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(cArr.length), 16));
        for (char c11 : cArr) {
            linkedHashMap.put(keySelector.invoke(Character.valueOf(c11)), Character.valueOf(c11));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: h7 */
    public static final <V, M extends Map<? super Byte, ? super V>> M m141806h7(byte[] bArr, M destination, InterfaceC39210l<? super Byte, ? extends V> valueSelector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        for (byte b11 : bArr) {
            destination.put(Byte.valueOf(b11), valueSelector.invoke(Byte.valueOf(b11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: h8 */
    public static final int m141807h8(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return iArr[3];
    }

    @NotNull
    /* renamed from: h9 */
    public static final <K> List<Double> m141808h9(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends K> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (double d11 : dArr) {
            if (hashSet.add(selector.invoke(Double.valueOf(d11)))) {
                arrayList.add(Double.valueOf(d11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: hA */
    public static final <R> List<Pair<Character, R>> m141809hA(@NotNull char[] cArr, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(other, "other");
        int length = cArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(C35632j1.m144207a(Character.valueOf(cArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: ha */
    public static final Boolean m141810ha(boolean[] zArr, int i11) {
        C35645f0.m144276p(zArr, "<this>");
        return m141297Re(zArr, i11);
    }

    @NotNull
    /* renamed from: hb */
    public static final <C extends Collection<? super Float>> C m141811hb(@NotNull float[] fArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (float f11 : fArr) {
            if (!predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                destination.add(Float.valueOf(f11));
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: hc */
    public static final <T, R> R m141812hc(T[] tArr, InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        for (T t11 : tArr) {
            R rInvoke = transform.invoke(t11);
            if (rInvoke != null) {
                return rInvoke;
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: hd */
    public static final <R, C extends Collection<? super R>> C m141813hd(@NotNull double[] dArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Double, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (double d11 : dArr) {
            C35396m0.m142729s0(destination, transform.invoke(Double.valueOf(d11)));
        }
        return destination;
    }

    /* renamed from: he */
    public static final void m141814he(@NotNull byte[] bArr, @NotNull InterfaceC39214p<? super Integer, ? super Byte, C35487h2> action) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Byte.valueOf(bArr[i11]));
            i11++;
            i12++;
        }
    }

    @NotNull
    /* renamed from: hf */
    public static final <K, V> Map<K, List<V>> m141815hf(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Float, ? extends V> valueTransform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (float f11 : fArr) {
            K kInvoke = keySelector.invoke(Float.valueOf(f11));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(Float.valueOf(f11)));
        }
        return linkedHashMap;
    }

    /* renamed from: hg */
    public static final int m141816hg(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = fArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(Float.valueOf(fArr[length])).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: hh */
    public static final String m141817hh(@NotNull char[] cArr, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Character, ? extends CharSequence> interfaceC39210l) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        return ((StringBuilder) m141235Pg(cArr, new StringBuilder(), separator, prefix, postfix, i11, truncated, interfaceC39210l)).toString();
    }

    @Nullable
    /* renamed from: hi */
    public static final Float m141818hi(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[fArr.length - 1]);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: hj */
    public static final <R extends Comparable<? super R>> Character m141819hj(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            return null;
        }
        char c11 = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        if (iM140753Ae == 0) {
            return Character.valueOf(c11);
        }
        R rInvoke = selector.invoke(Character.valueOf(c11));
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                char c12 = cArr[i11];
                R rInvoke2 = selector.invoke(Character.valueOf(c12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    c11 = c12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(c11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: hk */
    public static final Double m141820hk(byte[] bArr, InterfaceC39210l<? super Byte, Double> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Byte.valueOf(bArr[0])).doubleValue();
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Byte.valueOf(bArr[i11])).doubleValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: hl */
    public static final int m141821hl(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i11 = iArr[0];
        int iM140849De = m140849De(iArr);
        int i12 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int i13 = iArr[i12];
                if (i11 < i13) {
                    i11 = i13;
                }
                if (i12 == iM140849De) {
                    break;
                }
                i12++;
            }
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: hm */
    public static final float m141822hm(float[] fArr, InterfaceC39210l<? super Float, Float> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Float.valueOf(fArr[0])).floatValue();
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Float.valueOf(fArr[i11])).floatValue());
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: hn */
    public static final <R> R m141823hn(char[] cArr, Comparator<? super R> comparator, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Character.valueOf(cArr[0]));
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                Object obj2 = (R) selector.invoke(Character.valueOf(cArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* renamed from: ho */
    public static final boolean m141824ho(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (double d11 : dArr) {
            if (predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: hp */
    public static final <T> T m141825hp(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return (T) m141856ip(tArr, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: hq */
    public static final Byte m141826hq(@NotNull byte[] bArr, @NotNull InterfaceC39214p<? super Byte, ? super Byte, Byte> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (bArr.length == 0) {
            return null;
        }
        byte bByteValue = bArr[0];
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                bByteValue = operation.invoke(Byte.valueOf(bByteValue), Byte.valueOf(bArr[i11])).byteValue();
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Byte.valueOf(bByteValue);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: hr */
    public static final void m141827hr(@NotNull float[] fArr, int i11, int i12) {
        C35645f0.m144276p(fArr, "<this>");
        AbstractC35368d.Companion.m142478d(i11, i12, fArr.length);
        int i13 = (i11 + i12) / 2;
        if (i11 == i13) {
            return;
        }
        int i14 = i12 - 1;
        while (i11 < i13) {
            float f11 = fArr[i11];
            fArr[i11] = fArr[i14];
            fArr[i14] = f11;
            i14--;
            i11++;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: hs */
    public static final List<Long> m141828hs(long[] jArr, InterfaceC39214p<? super Long, ? super Long, Long> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (jArr.length == 0) {
            return C35381h0.m142535J();
        }
        long jLongValue = jArr[0];
        ArrayList arrayList = new ArrayList(jArr.length);
        arrayList.add(Long.valueOf(jLongValue));
        int length = jArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            jLongValue = operation.invoke(Long.valueOf(jLongValue), Long.valueOf(jArr[i11])).longValue();
            arrayList.add(Long.valueOf(jLongValue));
        }
        return arrayList;
    }

    /* renamed from: ht */
    public static final char m141829ht(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Character chValueOf = null;
        boolean z11 = false;
        for (char c11 : cArr) {
            if (predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                chValueOf = Character.valueOf(c11);
                z11 = true;
            }
        }
        if (!z11) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C35645f0.m144274n(chValueOf, "null cannot be cast to non-null type kotlin.Char");
        return chValueOf.charValue();
    }

    @NotNull
    /* renamed from: hu */
    public static byte[] m141830hu(@NotNull byte[] bArr, @NotNull Collection<Integer> indices) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        byte[] bArr2 = new byte[indices.size()];
        Iterator<Integer> it = indices.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            bArr2[i11] = bArr[it.next().intValue()];
            i11++;
        }
        return bArr2;
    }

    @NotNull
    /* renamed from: hv */
    public static final byte[] m141831hv(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
        m140801Bu(bArrCopyOf);
        return bArrCopyOf;
    }

    @NotNull
    /* renamed from: hw */
    public static final Set<Boolean> m141832hw(@NotNull boolean[] zArr, @NotNull Iterable<Boolean> other) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Boolean> setM142089pz = m142089pz(zArr);
        C35396m0.m142713J0(setM142089pz, other);
        return setM142089pz;
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: hx */
    public static final long m141833hx(long[] jArr, InterfaceC39210l<? super Long, Long> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jLongValue = 0;
        for (long j11 : jArr) {
            jLongValue += selector.invoke(Long.valueOf(j11)).longValue();
        }
        return jLongValue;
    }

    @NotNull
    /* renamed from: hy */
    public static final List<Byte> m141834hy(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (byte b11 : bArr) {
            if (!predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                break;
            }
            arrayList.add(Byte.valueOf(b11));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: hz */
    public static final Set<Byte> m141835hz(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return (Set) m142216ty(bArr, new LinkedHashSet(C35388j1.m142584j(bArr.length)));
    }

    /* renamed from: i5 */
    public static final boolean m141836i5(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (long j11 : jArr) {
            if (!predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: i6 */
    public static final <K, V> Map<K, V> m141837i6(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Character, ? extends V> valueTransform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(cArr.length), 16));
        for (char c11 : cArr) {
            linkedHashMap.put(keySelector.invoke(Character.valueOf(c11)), valueTransform.invoke(Character.valueOf(c11)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: i7 */
    public static final <V, M extends Map<? super Character, ? super V>> M m141838i7(char[] cArr, M destination, InterfaceC39210l<? super Character, ? extends V> valueSelector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        for (char c11 : cArr) {
            destination.put(Character.valueOf(c11), valueSelector.invoke(Character.valueOf(c11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: i8 */
    public static final long m141839i8(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return jArr[3];
    }

    @NotNull
    /* renamed from: i9 */
    public static final <K> List<Float> m141840i9(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends K> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (float f11 : fArr) {
            if (hashSet.add(selector.invoke(Float.valueOf(f11)))) {
                arrayList.add(Float.valueOf(f11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: iA */
    public static final <R, V> List<V> m141841iA(@NotNull char[] cArr, @NotNull Iterable<? extends R> other, @NotNull InterfaceC39214p<? super Character, ? super R, ? extends V> transform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int length = cArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(transform.invoke(Character.valueOf(cArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: ia */
    public static final Byte m141842ia(byte[] bArr, int i11) {
        C35645f0.m144276p(bArr, "<this>");
        return m141329Se(bArr, i11);
    }

    @NotNull
    /* renamed from: ib */
    public static final <C extends Collection<? super Integer>> C m141843ib(@NotNull int[] iArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 : iArr) {
            if (!predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                destination.add(Integer.valueOf(i11));
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: ic */
    public static final Boolean m141844ic(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        if (zArr.length == 0) {
            return null;
        }
        return Boolean.valueOf(zArr[0]);
    }

    @NotNull
    /* renamed from: id */
    public static final <R, C extends Collection<? super R>> C m141845id(@NotNull float[] fArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Float, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (float f11 : fArr) {
            C35396m0.m142729s0(destination, transform.invoke(Float.valueOf(f11)));
        }
        return destination;
    }

    /* renamed from: ie */
    public static final void m141846ie(@NotNull char[] cArr, @NotNull InterfaceC39214p<? super Integer, ? super Character, C35487h2> action) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = cArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Character.valueOf(cArr[i11]));
            i11++;
            i12++;
        }
    }

    /* renamed from: ig */
    public static final int m141847ig(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(Integer.valueOf(iArr[length])).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: ih */
    public static final String m141848ih(@NotNull double[] dArr, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Double, ? extends CharSequence> interfaceC39210l) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        return ((StringBuilder) m141267Qg(dArr, new StringBuilder(), separator, prefix, postfix, i11, truncated, interfaceC39210l)).toString();
    }

    @Nullable
    /* renamed from: ii */
    public static final Float m141849ii(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = fArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            float f11 = fArr[length];
            if (predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                return Float.valueOf(f11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: ij */
    public static final <R extends Comparable<? super R>> Double m141850ij(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double d11 = dArr[0];
        int iM140785Be = m140785Be(dArr);
        if (iM140785Be == 0) {
            return Double.valueOf(d11);
        }
        R rInvoke = selector.invoke(Double.valueOf(d11));
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                double d12 = dArr[i11];
                R rInvoke2 = selector.invoke(Double.valueOf(d12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    d11 = d12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(d11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: ik */
    public static final Double m141851ik(char[] cArr, InterfaceC39210l<? super Character, Double> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Character.valueOf(cArr[0])).doubleValue();
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Character.valueOf(cArr[i11])).doubleValue());
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: il */
    public static final long m141852il(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        long j11 = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long j12 = jArr[i11];
                if (j11 < j12) {
                    j11 = j12;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return j11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: im */
    public static final float m141853im(int[] iArr, InterfaceC39210l<? super Integer, Float> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Integer.valueOf(iArr[0])).floatValue();
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Integer.valueOf(iArr[i11])).floatValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: in */
    public static final <R> R m141854in(double[] dArr, Comparator<? super R> comparator, InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Double.valueOf(dArr[0]));
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                Object obj2 = (R) selector.invoke(Double.valueOf(dArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* renamed from: io */
    public static final boolean m141855io(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return fArr.length == 0;
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: ip */
    public static final <T> T m141856ip(@NotNull T[] tArr, @NotNull Random random) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (tArr.length != 0) {
            return tArr[random.nextInt(tArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: iq */
    public static final Character m141857iq(@NotNull char[] cArr, @NotNull InterfaceC39214p<? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (cArr.length == 0) {
            return null;
        }
        char cCharValue = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                cCharValue = operation.invoke(Character.valueOf(cCharValue), Character.valueOf(cArr[i11])).charValue();
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(cCharValue);
    }

    /* renamed from: ir */
    public static void m141858ir(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        int length = (iArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iM140849De = m140849De(iArr);
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            int i12 = iArr[i11];
            iArr[i11] = iArr[iM140849De];
            iArr[iM140849De] = i12;
            iM140849De--;
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: is */
    public static final <S, T extends S> List<S> m141859is(@NotNull T[] tArr, @NotNull InterfaceC39214p<? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (tArr.length == 0) {
            return C35381h0.m142535J();
        }
        S sInvoke = (Object) tArr[0];
        ArrayList arrayList = new ArrayList(tArr.length);
        arrayList.add(sInvoke);
        int length = tArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            sInvoke = operation.invoke(sInvoke, (Object) tArr[i11]);
            arrayList.add(sInvoke);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: iu */
    public static byte[] m141860iu(@NotNull byte[] bArr, @NotNull C41568l indices) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? new byte[0] : C35407q.m143003f1(bArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
    }

    @NotNull
    /* renamed from: iv */
    public static final char[] m141861iv(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length == 0) {
            return cArr;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        C35645f0.m144275o(cArrCopyOf, "copyOf(...)");
        m140865Du(cArrCopyOf);
        return cArrCopyOf;
    }

    /* renamed from: iw */
    public static final double m141862iw(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        double d11 = 0.0d;
        for (double d12 : dArr) {
            d11 += d12;
        }
        return d11;
    }

    @InterfaceC38925j(name = "sumOfLong")
    /* renamed from: ix */
    public static final long m141863ix(@NotNull Long[] lArr) {
        C35645f0.m144276p(lArr, "<this>");
        long jLongValue = 0;
        for (Long l11 : lArr) {
            jLongValue += l11.longValue();
        }
        return jLongValue;
    }

    @NotNull
    /* renamed from: iy */
    public static final List<Character> m141864iy(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (char c11 : cArr) {
            if (!predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                break;
            }
            arrayList.add(Character.valueOf(c11));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: iz */
    public static final Set<Character> m141865iz(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return (Set) m142248uy(cArr, new LinkedHashSet(C35388j1.m142584j(C41577u.m168251B(cArr.length, 128))));
    }

    /* renamed from: j5 */
    public static final <T> boolean m141866j5(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : tArr) {
            if (!predicate.invoke(t11).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: j6 */
    public static final <K> Map<K, Double> m141867j6(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends K> keySelector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(dArr.length), 16));
        for (double d11 : dArr) {
            linkedHashMap.put(keySelector.invoke(Double.valueOf(d11)), Double.valueOf(d11));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: j7 */
    public static final <V, M extends Map<? super Double, ? super V>> M m141868j7(double[] dArr, M destination, InterfaceC39210l<? super Double, ? extends V> valueSelector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        for (double d11 : dArr) {
            destination.put(Double.valueOf(d11), valueSelector.invoke(Double.valueOf(d11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: j8 */
    public static final <T> T m141869j8(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return tArr[3];
    }

    @NotNull
    /* renamed from: j9 */
    public static final <K> List<Integer> m141870j9(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends K> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (int i11 : iArr) {
            if (hashSet.add(selector.invoke(Integer.valueOf(i11)))) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: jA */
    public static final List<Pair<Character, Character>> m141871jA(@NotNull char[] cArr, @NotNull char[] other) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(cArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(Character.valueOf(cArr[i11]), Character.valueOf(other[i11])));
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: ja */
    public static final Character m141872ja(char[] cArr, int i11) {
        C35645f0.m144276p(cArr, "<this>");
        return m141361Te(cArr, i11);
    }

    @NotNull
    /* renamed from: jb */
    public static final <C extends Collection<? super Long>> C m141873jb(@NotNull long[] jArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (long j11 : jArr) {
            if (!predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                destination.add(Long.valueOf(j11));
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: jc */
    public static final Boolean m141874jc(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (boolean z11 : zArr) {
            if (predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                return Boolean.valueOf(z11);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: jd */
    public static final <R, C extends Collection<? super R>> C m141875jd(@NotNull int[] iArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Integer, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (int i11 : iArr) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i11)));
        }
        return destination;
    }

    /* renamed from: je */
    public static final void m141876je(@NotNull double[] dArr, @NotNull InterfaceC39214p<? super Integer, ? super Double, C35487h2> action) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = dArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Double.valueOf(dArr[i11]));
            i11++;
            i12++;
        }
    }

    @NotNull
    /* renamed from: jf */
    public static final <K> Map<K, List<Integer>> m141877jf(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends K> keySelector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i11 : iArr) {
            K kInvoke = keySelector.invoke(Integer.valueOf(i11));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Integer.valueOf(i11));
        }
        return linkedHashMap;
    }

    /* renamed from: jg */
    public static final int m141878jg(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(Long.valueOf(jArr[length])).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: jh */
    public static final String m141879jh(@NotNull float[] fArr, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Float, ? extends CharSequence> interfaceC39210l) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        return ((StringBuilder) m141299Rg(fArr, new StringBuilder(), separator, prefix, postfix, i11, truncated, interfaceC39210l)).toString();
    }

    @Nullable
    /* renamed from: ji */
    public static final Integer m141880ji(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[iArr.length - 1]);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: jj */
    public static final <R extends Comparable<? super R>> Float m141881jj(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float f11 = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        if (iM140817Ce == 0) {
            return Float.valueOf(f11);
        }
        R rInvoke = selector.invoke(Float.valueOf(f11));
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                float f12 = fArr[i11];
                R rInvoke2 = selector.invoke(Float.valueOf(f12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    f11 = f12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(f11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: jk */
    public static final Double m141882jk(double[] dArr, InterfaceC39210l<? super Double, Double> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Double.valueOf(dArr[0])).doubleValue();
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Double.valueOf(dArr[i11])).doubleValue());
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    @NotNull
    /* renamed from: jl */
    public static final <T extends Comparable<? super T>> T m141883jl(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t11 = tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                T t12 = tArr[i11];
                if (t11.compareTo(t12) < 0) {
                    t11 = t12;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: jm */
    public static final float m141884jm(long[] jArr, InterfaceC39210l<? super Long, Float> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Long.valueOf(jArr[0])).floatValue();
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Long.valueOf(jArr[i11])).floatValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: jn */
    public static final <R> R m141885jn(float[] fArr, Comparator<? super R> comparator, InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Float.valueOf(fArr[0]));
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                Object obj2 = (R) selector.invoke(Float.valueOf(fArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* renamed from: jo */
    public static final boolean m141886jo(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (float f11 : fArr) {
            if (predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: jp */
    public static final short m141887jp(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return m141919kp(sArr, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: jq */
    public static final Double m141888jq(@NotNull double[] dArr, @NotNull InterfaceC39214p<? super Double, ? super Double, Double> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0];
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                dDoubleValue = operation.invoke(Double.valueOf(dDoubleValue), Double.valueOf(dArr[i11])).doubleValue();
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: jr */
    public static void m141889jr(@NotNull int[] iArr, int i11, int i12) {
        C35645f0.m144276p(iArr, "<this>");
        AbstractC35368d.Companion.m142478d(i11, i12, iArr.length);
        int i13 = (i11 + i12) / 2;
        if (i11 == i13) {
            return;
        }
        int i14 = i12 - 1;
        while (i11 < i13) {
            int i15 = iArr[i11];
            iArr[i11] = iArr[i14];
            iArr[i14] = i15;
            i14--;
            i11++;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: js */
    public static final List<Short> m141890js(short[] sArr, InterfaceC39214p<? super Short, ? super Short, Short> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (sArr.length == 0) {
            return C35381h0.m142535J();
        }
        short sShortValue = sArr[0];
        ArrayList arrayList = new ArrayList(sArr.length);
        arrayList.add(Short.valueOf(sShortValue));
        int length = sArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            sShortValue = operation.invoke(Short.valueOf(sShortValue), Short.valueOf(sArr[i11])).shortValue();
            arrayList.add(Short.valueOf(sShortValue));
        }
        return arrayList;
    }

    /* renamed from: jt */
    public static final double m141891jt(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        int length = dArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return dArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @NotNull
    /* renamed from: ju */
    public static final char[] m141892ju(@NotNull char[] cArr, @NotNull Collection<Integer> indices) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        char[] cArr2 = new char[indices.size()];
        Iterator<Integer> it = indices.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            cArr2[i11] = cArr[it.next().intValue()];
            i11++;
        }
        return cArr2;
    }

    @NotNull
    /* renamed from: jv */
    public static final double[] m141893jv(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            return dArr;
        }
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        C35645f0.m144275o(dArrCopyOf, "copyOf(...)");
        m140929Fu(dArrCopyOf);
        return dArrCopyOf;
    }

    /* renamed from: jw */
    public static final float m141894jw(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        float f11 = 0.0f;
        for (float f12 : fArr) {
            f11 += f12;
        }
        return f11;
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: jx */
    public static final <T> long m141895jx(T[] tArr, InterfaceC39210l<? super T, Long> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jLongValue = 0;
        for (T t11 : tArr) {
            jLongValue += selector.invoke(t11).longValue();
        }
        return jLongValue;
    }

    @NotNull
    /* renamed from: jy */
    public static final List<Double> m141896jy(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (double d11 : dArr) {
            if (!predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                break;
            }
            arrayList.add(Double.valueOf(d11));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: jz */
    public static final Set<Double> m141897jz(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return (Set) m142280vy(dArr, new LinkedHashSet(C35388j1.m142584j(dArr.length)));
    }

    /* renamed from: k5 */
    public static final boolean m141898k5(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (short s11 : sArr) {
            if (!predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: k6 */
    public static final <K, V> Map<K, V> m141899k6(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Double, ? extends V> valueTransform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(dArr.length), 16));
        for (double d11 : dArr) {
            linkedHashMap.put(keySelector.invoke(Double.valueOf(d11)), valueTransform.invoke(Double.valueOf(d11)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: k7 */
    public static final <V, M extends Map<? super Float, ? super V>> M m141900k7(float[] fArr, M destination, InterfaceC39210l<? super Float, ? extends V> valueSelector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        for (float f11 : fArr) {
            destination.put(Float.valueOf(f11), valueSelector.invoke(Float.valueOf(f11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: k8 */
    public static final short m141901k8(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return sArr[3];
    }

    @NotNull
    /* renamed from: k9 */
    public static final <K> List<Long> m141902k9(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends K> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (long j11 : jArr) {
            if (hashSet.add(selector.invoke(Long.valueOf(j11)))) {
                arrayList.add(Long.valueOf(j11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: kA */
    public static final <V> List<V> m141903kA(@NotNull char[] cArr, @NotNull char[] other, @NotNull InterfaceC39214p<? super Character, ? super Character, ? extends V> transform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(cArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Character.valueOf(cArr[i11]), Character.valueOf(other[i11])));
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: ka */
    public static final Double m141904ka(double[] dArr, int i11) {
        C35645f0.m144276p(dArr, "<this>");
        return m141394Ue(dArr, i11);
    }

    @NotNull
    /* renamed from: kb */
    public static final <T, C extends Collection<? super T>> C m141905kb(@NotNull T[] tArr, @NotNull C destination, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : tArr) {
            if (!predicate.invoke(t11).booleanValue()) {
                destination.add(t11);
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: kc */
    public static final Byte m141906kc(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length == 0) {
            return null;
        }
        return Byte.valueOf(bArr[0]);
    }

    @NotNull
    /* renamed from: kd */
    public static final <R, C extends Collection<? super R>> C m141907kd(@NotNull long[] jArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Long, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (long j11 : jArr) {
            C35396m0.m142729s0(destination, transform.invoke(Long.valueOf(j11)));
        }
        return destination;
    }

    /* renamed from: ke */
    public static final void m141908ke(@NotNull float[] fArr, @NotNull InterfaceC39214p<? super Integer, ? super Float, C35487h2> action) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = fArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Float.valueOf(fArr[i11]));
            i11++;
            i12++;
        }
    }

    @NotNull
    /* renamed from: kf */
    public static final <K, V> Map<K, List<V>> m141909kf(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Integer, ? extends V> valueTransform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i11 : iArr) {
            K kInvoke = keySelector.invoke(Integer.valueOf(i11));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(Integer.valueOf(i11)));
        }
        return linkedHashMap;
    }

    /* renamed from: kg */
    public static final <T> int m141910kg(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = tArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(tArr[length]).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: kh */
    public static final String m141911kh(@NotNull int[] iArr, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Integer, ? extends CharSequence> interfaceC39210l) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        return ((StringBuilder) m141331Sg(iArr, new StringBuilder(), separator, prefix, postfix, i11, truncated, interfaceC39210l)).toString();
    }

    @Nullable
    /* renamed from: ki */
    public static final Integer m141912ki(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = iArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            int i12 = iArr[length];
            if (predicate.invoke(Integer.valueOf(i12)).booleanValue()) {
                return Integer.valueOf(i12);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: kj */
    public static final <R extends Comparable<? super R>> Integer m141913kj(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i11 = iArr[0];
        int iM140849De = m140849De(iArr);
        if (iM140849De == 0) {
            return Integer.valueOf(i11);
        }
        R rInvoke = selector.invoke(Integer.valueOf(i11));
        int i12 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int i13 = iArr[i12];
                R rInvoke2 = selector.invoke(Integer.valueOf(i13));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    i11 = i13;
                    rInvoke = rInvoke2;
                }
                if (i12 == iM140849De) {
                    break;
                }
                i12++;
            }
        }
        return Integer.valueOf(i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: kk */
    public static final Double m141914kk(float[] fArr, InterfaceC39210l<? super Float, Double> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Float.valueOf(fArr[0])).doubleValue();
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Float.valueOf(fArr[i11])).doubleValue());
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: kl */
    public static final short m141915kl(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        short s11 = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short s12 = sArr[i11];
                if (s11 < s12) {
                    s11 = s12;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: km */
    public static final <T> float m141916km(T[] tArr, InterfaceC39210l<? super T, Float> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(tArr[0]).floatValue();
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(tArr[i11]).floatValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: kn */
    public static final <R> R m141917kn(int[] iArr, Comparator<? super R> comparator, InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Integer.valueOf(iArr[0]));
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                Object obj2 = (R) selector.invoke(Integer.valueOf(iArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* renamed from: ko */
    public static final boolean m141918ko(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return iArr.length == 0;
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: kp */
    public static final short m141919kp(@NotNull short[] sArr, @NotNull Random random) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (sArr.length != 0) {
            return sArr[random.nextInt(sArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: kq */
    public static final Float m141920kq(@NotNull float[] fArr, @NotNull InterfaceC39214p<? super Float, ? super Float, Float> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                fFloatValue = operation.invoke(Float.valueOf(fFloatValue), Float.valueOf(fArr[i11])).floatValue();
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* renamed from: kr */
    public static void m141921kr(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        int length = (jArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iM140881Ee = m140881Ee(jArr);
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            jArr[i11] = jArr[iM140881Ee];
            jArr[iM140881Ee] = j11;
            iM140881Ee--;
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: ks */
    public static final List<Boolean> m141922ks(boolean[] zArr, InterfaceC39214p<? super Boolean, ? super Boolean, Boolean> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (zArr.length == 0) {
            return C35381h0.m142535J();
        }
        boolean z11 = zArr[0];
        ArrayList arrayList = new ArrayList(zArr.length);
        arrayList.add(Boolean.valueOf(z11));
        int length = zArr.length;
        int i11 = 1;
        while (i11 < length) {
            Boolean boolInvoke = operation.invoke(Boolean.valueOf(z11), Boolean.valueOf(zArr[i11]));
            boolean zBooleanValue = boolInvoke.booleanValue();
            arrayList.add(boolInvoke);
            i11++;
            z11 = zBooleanValue;
        }
        return arrayList;
    }

    /* renamed from: kt */
    public static final double m141923kt(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Double dValueOf = null;
        boolean z11 = false;
        for (double d11 : dArr) {
            if (predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                dValueOf = Double.valueOf(d11);
                z11 = true;
            }
        }
        if (!z11) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C35645f0.m144274n(dValueOf, "null cannot be cast to non-null type kotlin.Double");
        return dValueOf.doubleValue();
    }

    @NotNull
    /* renamed from: ku */
    public static final char[] m141924ku(@NotNull char[] cArr, @NotNull C41568l indices) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? new char[0] : C35407q.m143008g1(cArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
    }

    @NotNull
    /* renamed from: kv */
    public static final float[] m141925kv(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            return fArr;
        }
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        C35645f0.m144275o(fArrCopyOf, "copyOf(...)");
        m140993Hu(fArrCopyOf);
        return fArrCopyOf;
    }

    /* renamed from: kw */
    public static final int m141926kw(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        int i11 = 0;
        for (byte b11 : bArr) {
            i11 += b11;
        }
        return i11;
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: kx */
    public static final long m141927kx(short[] sArr, InterfaceC39210l<? super Short, Long> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jLongValue = 0;
        for (short s11 : sArr) {
            jLongValue += selector.invoke(Short.valueOf(s11)).longValue();
        }
        return jLongValue;
    }

    @NotNull
    /* renamed from: ky */
    public static final List<Float> m141928ky(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (float f11 : fArr) {
            if (!predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                break;
            }
            arrayList.add(Float.valueOf(f11));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: kz */
    public static final Set<Float> m141929kz(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return (Set) m142312wy(fArr, new LinkedHashSet(C35388j1.m142584j(fArr.length)));
    }

    /* renamed from: l5 */
    public static final boolean m141930l5(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (boolean z11 : zArr) {
            if (!predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: l6 */
    public static final <K> Map<K, Float> m141931l6(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends K> keySelector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(fArr.length), 16));
        for (float f11 : fArr) {
            linkedHashMap.put(keySelector.invoke(Float.valueOf(f11)), Float.valueOf(f11));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: l7 */
    public static final <V, M extends Map<? super Integer, ? super V>> M m141932l7(int[] iArr, M destination, InterfaceC39210l<? super Integer, ? extends V> valueSelector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        for (int i11 : iArr) {
            destination.put(Integer.valueOf(i11), valueSelector.invoke(Integer.valueOf(i11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: l8 */
    public static final boolean m141933l8(boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return zArr[3];
    }

    @NotNull
    /* renamed from: l9 */
    public static final <T, K> List<T> m141934l9(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends K> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (T t11 : tArr) {
            if (hashSet.add(selector.invoke(t11))) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: lA */
    public static final <R> List<Pair<Character, R>> m141935lA(@NotNull char[] cArr, @NotNull R[] other) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(cArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            char c11 = cArr[i11];
            arrayList.add(C35632j1.m144207a(Character.valueOf(c11), other[i11]));
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: la */
    public static final Float m141936la(float[] fArr, int i11) {
        C35645f0.m144276p(fArr, "<this>");
        return m141427Ve(fArr, i11);
    }

    @NotNull
    /* renamed from: lb */
    public static final <C extends Collection<? super Short>> C m141937lb(@NotNull short[] sArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (short s11 : sArr) {
            if (!predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                destination.add(Short.valueOf(s11));
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: lc */
    public static final Byte m141938lc(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (byte b11 : bArr) {
            if (predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                return Byte.valueOf(b11);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: ld */
    public static final <T, R, C extends Collection<? super R>> C m141939ld(@NotNull T[] tArr, @NotNull C destination, @NotNull InterfaceC39210l<? super T, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (T t11 : tArr) {
            C35396m0.m142729s0(destination, transform.invoke(t11));
        }
        return destination;
    }

    /* renamed from: le */
    public static final void m141940le(@NotNull int[] iArr, @NotNull InterfaceC39214p<? super Integer, ? super Integer, C35487h2> action) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Integer.valueOf(iArr[i11]));
            i11++;
            i12++;
        }
    }

    @NotNull
    /* renamed from: lf */
    public static final <K> Map<K, List<Long>> m141941lf(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends K> keySelector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (long j11 : jArr) {
            K kInvoke = keySelector.invoke(Long.valueOf(j11));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Long.valueOf(j11));
        }
        return linkedHashMap;
    }

    /* renamed from: lg */
    public static final int m141942lg(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(Short.valueOf(sArr[length])).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: lh */
    public static final String m141943lh(@NotNull long[] jArr, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Long, ? extends CharSequence> interfaceC39210l) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        return ((StringBuilder) m141363Tg(jArr, new StringBuilder(), separator, prefix, postfix, i11, truncated, interfaceC39210l)).toString();
    }

    @Nullable
    /* renamed from: li */
    public static final Long m141944li(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length == 0) {
            return null;
        }
        return Long.valueOf(jArr[jArr.length - 1]);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: lj */
    public static final <R extends Comparable<? super R>> Long m141945lj(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j11 = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        if (iM140881Ee == 0) {
            return Long.valueOf(j11);
        }
        R rInvoke = selector.invoke(Long.valueOf(j11));
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long j12 = jArr[i11];
                R rInvoke2 = selector.invoke(Long.valueOf(j12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    j11 = j12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Long.valueOf(j11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: lk */
    public static final Double m141946lk(int[] iArr, InterfaceC39210l<? super Integer, Double> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Integer.valueOf(iArr[0])).doubleValue();
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Integer.valueOf(iArr[i11])).doubleValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: ll */
    public static final Boolean m141947ll(@NotNull boolean[] zArr, @NotNull Comparator<? super Boolean> comparator) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (zArr.length == 0) {
            return null;
        }
        boolean z11 = zArr[0];
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                boolean z12 = zArr[i11];
                if (comparator.compare(Boolean.valueOf(z11), Boolean.valueOf(z12)) < 0) {
                    z11 = z12;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return Boolean.valueOf(z11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: lm */
    public static final float m141948lm(short[] sArr, InterfaceC39210l<? super Short, Float> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Short.valueOf(sArr[0])).floatValue();
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Short.valueOf(sArr[i11])).floatValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: ln */
    public static final <R> R m141949ln(long[] jArr, Comparator<? super R> comparator, InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Long.valueOf(jArr[0]));
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                Object obj2 = (R) selector.invoke(Long.valueOf(jArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* renamed from: lo */
    public static final boolean m141950lo(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 : iArr) {
            if (predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: lp */
    public static final boolean m141951lp(boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return m141983mp(zArr, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: lq */
    public static final Integer m141952lq(@NotNull int[] iArr, @NotNull InterfaceC39214p<? super Integer, ? super Integer, Integer> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (iArr.length == 0) {
            return null;
        }
        int iIntValue = iArr[0];
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                iIntValue = operation.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iArr[i11])).intValue();
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return Integer.valueOf(iIntValue);
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: lr */
    public static void m141953lr(@NotNull long[] jArr, int i11, int i12) {
        C35645f0.m144276p(jArr, "<this>");
        AbstractC35368d.Companion.m142478d(i11, i12, jArr.length);
        int i13 = (i11 + i12) / 2;
        if (i11 == i13) {
            return;
        }
        int i14 = i12 - 1;
        while (i11 < i13) {
            long j11 = jArr[i11];
            jArr[i11] = jArr[i14];
            jArr[i14] = j11;
            i14--;
            i11++;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: ls */
    public static final List<Byte> m141954ls(byte[] bArr, InterfaceC39215q<? super Integer, ? super Byte, ? super Byte, Byte> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (bArr.length == 0) {
            return C35381h0.m142535J();
        }
        byte bByteValue = bArr[0];
        ArrayList arrayList = new ArrayList(bArr.length);
        arrayList.add(Byte.valueOf(bByteValue));
        int length = bArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            bByteValue = operation.invoke(Integer.valueOf(i11), Byte.valueOf(bByteValue), Byte.valueOf(bArr[i11])).byteValue();
            arrayList.add(Byte.valueOf(bByteValue));
        }
        return arrayList;
    }

    /* renamed from: lt */
    public static final float m141955lt(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        int length = fArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return fArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @NotNull
    /* renamed from: lu */
    public static final double[] m141956lu(@NotNull double[] dArr, @NotNull Collection<Integer> indices) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        double[] dArr2 = new double[indices.size()];
        Iterator<Integer> it = indices.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            dArr2[i11] = dArr[it.next().intValue()];
            i11++;
        }
        return dArr2;
    }

    @NotNull
    /* renamed from: lv */
    public static final int[] m141957lv(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length == 0) {
            return iArr;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
        m141057Ju(iArrCopyOf);
        return iArrCopyOf;
    }

    /* renamed from: lw */
    public static int m141958lw(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        int i11 = 0;
        for (int i12 : iArr) {
            i11 += i12;
        }
        return i11;
    }

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: lx */
    public static final long m141959lx(boolean[] zArr, InterfaceC39210l<? super Boolean, Long> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jLongValue = 0;
        for (boolean z11 : zArr) {
            jLongValue += selector.invoke(Boolean.valueOf(z11)).longValue();
        }
        return jLongValue;
    }

    @NotNull
    /* renamed from: ly */
    public static final List<Integer> m141960ly(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (int i11 : iArr) {
            if (!predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                break;
            }
            arrayList.add(Integer.valueOf(i11));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: lz */
    public static final Set<Integer> m141961lz(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return (Set) m142344xy(iArr, new LinkedHashSet(C35388j1.m142584j(iArr.length)));
    }

    /* renamed from: m5 */
    public static boolean m141962m5(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return !(bArr.length == 0);
    }

    @NotNull
    /* renamed from: m6 */
    public static final <K, V> Map<K, V> m141963m6(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Float, ? extends V> valueTransform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(fArr.length), 16));
        for (float f11 : fArr) {
            linkedHashMap.put(keySelector.invoke(Float.valueOf(f11)), valueTransform.invoke(Float.valueOf(f11)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: m7 */
    public static final <V, M extends Map<? super Long, ? super V>> M m141964m7(long[] jArr, M destination, InterfaceC39210l<? super Long, ? extends V> valueSelector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        for (long j11 : jArr) {
            destination.put(Long.valueOf(j11), valueSelector.invoke(Long.valueOf(j11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: m8 */
    public static final byte m141965m8(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return bArr[4];
    }

    @NotNull
    /* renamed from: m9 */
    public static final <K> List<Short> m141966m9(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends K> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (short s11 : sArr) {
            if (hashSet.add(selector.invoke(Short.valueOf(s11)))) {
                arrayList.add(Short.valueOf(s11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: mA */
    public static final <R, V> List<V> m141967mA(@NotNull char[] cArr, @NotNull R[] other, @NotNull InterfaceC39214p<? super Character, ? super R, ? extends V> transform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(cArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Character.valueOf(cArr[i11]), other[i11]));
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: ma */
    public static final Integer m141968ma(int[] iArr, int i11) {
        C35645f0.m144276p(iArr, "<this>");
        return m141460We(iArr, i11);
    }

    @NotNull
    /* renamed from: mb */
    public static final <C extends Collection<? super Boolean>> C m141969mb(@NotNull boolean[] zArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (boolean z11 : zArr) {
            if (!predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                destination.add(Boolean.valueOf(z11));
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: mc */
    public static final Character m141970mc(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length == 0) {
            return null;
        }
        return Character.valueOf(cArr[0]);
    }

    @NotNull
    /* renamed from: md */
    public static final <R, C extends Collection<? super R>> C m141971md(@NotNull short[] sArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Short, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (short s11 : sArr) {
            C35396m0.m142729s0(destination, transform.invoke(Short.valueOf(s11)));
        }
        return destination;
    }

    /* renamed from: me */
    public static final void m141972me(@NotNull long[] jArr, @NotNull InterfaceC39214p<? super Integer, ? super Long, C35487h2> action) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = jArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Long.valueOf(jArr[i11]));
            i11++;
            i12++;
        }
    }

    @NotNull
    /* renamed from: mf */
    public static final <K, V> Map<K, List<V>> m141973mf(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Long, ? extends V> valueTransform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (long j11 : jArr) {
            K kInvoke = keySelector.invoke(Long.valueOf(j11));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(Long.valueOf(j11)));
        }
        return linkedHashMap;
    }

    /* renamed from: mg */
    public static final int m141974mg(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(Boolean.valueOf(zArr[length])).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: mh */
    public static final <T> String m141975mh(@NotNull T[] tArr, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super T, ? extends CharSequence> interfaceC39210l) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        return ((StringBuilder) m141396Ug(tArr, new StringBuilder(), separator, prefix, postfix, i11, truncated, interfaceC39210l)).toString();
    }

    @Nullable
    /* renamed from: mi */
    public static final Long m141976mi(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = jArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            long j11 = jArr[length];
            if (predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                return Long.valueOf(j11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: mj */
    public static final <T, R extends Comparable<? super R>> T m141977mj(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            return null;
        }
        T t11 = tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        if (iM140913Fe != 0) {
            R rInvoke = selector.invoke(t11);
            int i11 = 1;
            if (1 <= iM140913Fe) {
                while (true) {
                    T t12 = tArr[i11];
                    R rInvoke2 = selector.invoke(t12);
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        t11 = t12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140913Fe) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: mk */
    public static final Double m141978mk(long[] jArr, InterfaceC39210l<? super Long, Double> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Long.valueOf(jArr[0])).doubleValue();
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Long.valueOf(jArr[i11])).doubleValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: ml */
    public static final Byte m141979ml(@NotNull byte[] bArr, @NotNull Comparator<? super Byte> comparator) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (bArr.length == 0) {
            return null;
        }
        byte b11 = bArr[0];
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte b12 = bArr[i11];
                if (comparator.compare(Byte.valueOf(b11), Byte.valueOf(b12)) < 0) {
                    b11 = b12;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Byte.valueOf(b11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: mm */
    public static final float m141980mm(boolean[] zArr, InterfaceC39210l<? super Boolean, Float> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Boolean.valueOf(zArr[0])).floatValue();
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Boolean.valueOf(zArr[i11])).floatValue());
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: mn */
    public static final <T, R> R m141981mn(T[] tArr, Comparator<? super R> comparator, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(tArr[0]);
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                Object obj2 = (R) selector.invoke(tArr[i11]);
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* renamed from: mo */
    public static final boolean m141982mo(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return jArr.length == 0;
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: mp */
    public static final boolean m141983mp(@NotNull boolean[] zArr, @NotNull Random random) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (zArr.length != 0) {
            return zArr[random.nextInt(zArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: mq */
    public static final Long m141984mq(@NotNull long[] jArr, @NotNull InterfaceC39214p<? super Long, ? super Long, Long> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (jArr.length == 0) {
            return null;
        }
        long jLongValue = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                jLongValue = operation.invoke(Long.valueOf(jLongValue), Long.valueOf(jArr[i11])).longValue();
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Long.valueOf(jLongValue);
    }

    /* renamed from: mr */
    public static final <T> void m141985mr(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        int length = (tArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iM140913Fe = m140913Fe(tArr);
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            T t11 = tArr[i11];
            tArr[i11] = tArr[iM140913Fe];
            tArr[iM140913Fe] = t11;
            iM140913Fe--;
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: ms */
    public static final List<Character> m141986ms(char[] cArr, InterfaceC39215q<? super Integer, ? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (cArr.length == 0) {
            return C35381h0.m142535J();
        }
        char c11 = cArr[0];
        ArrayList arrayList = new ArrayList(cArr.length);
        arrayList.add(Character.valueOf(c11));
        int length = cArr.length;
        int i11 = 1;
        while (i11 < length) {
            Character chInvoke = operation.invoke(Integer.valueOf(i11), Character.valueOf(c11), Character.valueOf(cArr[i11]));
            char cCharValue = chInvoke.charValue();
            arrayList.add(chInvoke);
            i11++;
            c11 = cCharValue;
        }
        return arrayList;
    }

    /* renamed from: mt */
    public static final float m141987mt(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Float fValueOf = null;
        boolean z11 = false;
        for (float f11 : fArr) {
            if (predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                fValueOf = Float.valueOf(f11);
                z11 = true;
            }
        }
        if (!z11) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C35645f0.m144274n(fValueOf, "null cannot be cast to non-null type kotlin.Float");
        return fValueOf.floatValue();
    }

    @NotNull
    /* renamed from: mu */
    public static final double[] m141988mu(@NotNull double[] dArr, @NotNull C41568l indices) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? new double[0] : C35407q.m143013h1(dArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
    }

    @NotNull
    /* renamed from: mv */
    public static final long[] m141989mv(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length == 0) {
            return jArr;
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
        m141121Lu(jArrCopyOf);
        return jArrCopyOf;
    }

    /* renamed from: mw */
    public static final int m141990mw(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        int i11 = 0;
        for (short s11 : sArr) {
            i11 += s11;
        }
        return i11;
    }

    @InterfaceC38925j(name = "sumOfShort")
    /* renamed from: mx */
    public static final int m141991mx(@NotNull Short[] shArr) {
        C35645f0.m144276p(shArr, "<this>");
        int iShortValue = 0;
        for (Short sh2 : shArr) {
            iShortValue += sh2.shortValue();
        }
        return iShortValue;
    }

    @NotNull
    /* renamed from: my */
    public static final List<Long> m141992my(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (long j11 : jArr) {
            if (!predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                break;
            }
            arrayList.add(Long.valueOf(j11));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: mz */
    public static final Set<Long> m141993mz(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return (Set) m142376yy(jArr, new LinkedHashSet(C35388j1.m142584j(jArr.length)));
    }

    /* renamed from: n5 */
    public static final boolean m141994n5(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (byte b11 : bArr) {
            if (predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: n6 */
    public static final <K> Map<K, Integer> m141995n6(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends K> keySelector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(iArr.length), 16));
        for (int i11 : iArr) {
            linkedHashMap.put(keySelector.invoke(Integer.valueOf(i11)), Integer.valueOf(i11));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: n7 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m141996n7(@NotNull K[] kArr, @NotNull M destination, @NotNull InterfaceC39210l<? super K, ? extends V> valueSelector) {
        C35645f0.m144276p(kArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        for (K k11 : kArr) {
            destination.put(k11, valueSelector.invoke(k11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: n8 */
    public static final char m141997n8(char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return cArr[4];
    }

    @NotNull
    /* renamed from: n9 */
    public static final <K> List<Boolean> m141998n9(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends K> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (boolean z11 : zArr) {
            if (hashSet.add(selector.invoke(Boolean.valueOf(z11)))) {
                arrayList.add(Boolean.valueOf(z11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: nA */
    public static final <R> List<Pair<Double, R>> m141999nA(@NotNull double[] dArr, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(other, "other");
        int length = dArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(C35632j1.m144207a(Double.valueOf(dArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: na */
    public static final Long m142000na(long[] jArr, int i11) {
        C35645f0.m144276p(jArr, "<this>");
        return m141493Xe(jArr, i11);
    }

    @NotNull
    /* renamed from: nb */
    public static final <C extends Collection<? super Byte>> C m142001nb(@NotNull byte[] bArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (byte b11 : bArr) {
            if (predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                destination.add(Byte.valueOf(b11));
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: nc */
    public static final Character m142002nc(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (char c11 : cArr) {
            if (predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                return Character.valueOf(c11);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: nd */
    public static final <R, C extends Collection<? super R>> C m142003nd(@NotNull boolean[] zArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Boolean, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (boolean z11 : zArr) {
            C35396m0.m142729s0(destination, transform.invoke(Boolean.valueOf(z11)));
        }
        return destination;
    }

    /* renamed from: ne */
    public static final <T> void m142004ne(@NotNull T[] tArr, @NotNull InterfaceC39214p<? super Integer, ? super T, C35487h2> action) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = tArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), tArr[i11]);
            i11++;
            i12++;
        }
    }

    @NotNull
    /* renamed from: nf */
    public static final <T, K> Map<K, List<T>> m142005nf(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t11 : tArr) {
            K kInvoke = keySelector.invoke(t11);
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(t11);
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: ng */
    public static final Set<Byte> m142006ng(@NotNull byte[] bArr, @NotNull Iterable<Byte> other) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Byte> setM141835hz = m141835hz(bArr);
        C35396m0.m142723T0(setM141835hz, other);
        return setM141835hz;
    }

    @NotNull
    /* renamed from: nh */
    public static final String m142007nh(@NotNull short[] sArr, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Short, ? extends CharSequence> interfaceC39210l) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        return ((StringBuilder) m141429Vg(sArr, new StringBuilder(), separator, prefix, postfix, i11, truncated, interfaceC39210l)).toString();
    }

    @Nullable
    /* renamed from: ni */
    public static final <T> T m142008ni(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[tArr.length - 1];
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: nj */
    public static final <R extends Comparable<? super R>> Short m142009nj(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s11 = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        if (iM140945Ge == 0) {
            return Short.valueOf(s11);
        }
        R rInvoke = selector.invoke(Short.valueOf(s11));
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short s12 = sArr[i11];
                R rInvoke2 = selector.invoke(Short.valueOf(s12));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    s11 = s12;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Short.valueOf(s11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: nk */
    public static final <T> Double m142010nk(T[] tArr, InterfaceC39210l<? super T, Double> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(tArr[0]).doubleValue();
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(tArr[i11]).doubleValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: nl */
    public static final Character m142011nl(@NotNull char[] cArr, @NotNull Comparator<? super Character> comparator) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (cArr.length == 0) {
            return null;
        }
        char c11 = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                char c12 = cArr[i11];
                if (comparator.compare(Character.valueOf(c11), Character.valueOf(c12)) < 0) {
                    c11 = c12;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(c11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: nm */
    public static final <R extends Comparable<? super R>> R m142012nm(byte[] bArr, InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Byte.valueOf(bArr[0]));
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                R rInvoke2 = selector.invoke(Byte.valueOf(bArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: nn */
    public static final <R> R m142013nn(short[] sArr, Comparator<? super R> comparator, InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Short.valueOf(sArr[0]));
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                Object obj2 = (R) selector.invoke(Short.valueOf(sArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* renamed from: no */
    public static final boolean m142014no(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (long j11 : jArr) {
            if (predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: np */
    public static final Boolean m142015np(boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return m142047op(zArr, Random.Default);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: nq */
    public static final <S, T extends S> S m142016nq(@NotNull T[] tArr, @NotNull InterfaceC39214p<? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (tArr.length == 0) {
            return null;
        }
        S sInvoke = (Object) tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                sInvoke = operation.invoke(sInvoke, (Object) tArr[i11]);
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return sInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: nr */
    public static final <T> void m142017nr(@NotNull T[] tArr, int i11, int i12) {
        C35645f0.m144276p(tArr, "<this>");
        AbstractC35368d.Companion.m142478d(i11, i12, tArr.length);
        int i13 = (i11 + i12) / 2;
        if (i11 == i13) {
            return;
        }
        int i14 = i12 - 1;
        while (i11 < i13) {
            T t11 = tArr[i11];
            tArr[i11] = tArr[i14];
            tArr[i14] = t11;
            i14--;
            i11++;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: ns */
    public static final List<Double> m142018ns(double[] dArr, InterfaceC39215q<? super Integer, ? super Double, ? super Double, Double> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (dArr.length == 0) {
            return C35381h0.m142535J();
        }
        double dDoubleValue = dArr[0];
        ArrayList arrayList = new ArrayList(dArr.length);
        arrayList.add(Double.valueOf(dDoubleValue));
        int length = dArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            dDoubleValue = operation.invoke(Integer.valueOf(i11), Double.valueOf(dDoubleValue), Double.valueOf(dArr[i11])).doubleValue();
            arrayList.add(Double.valueOf(dDoubleValue));
        }
        return arrayList;
    }

    /* renamed from: nt */
    public static int m142019nt(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        int length = iArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return iArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @NotNull
    /* renamed from: nu */
    public static final float[] m142020nu(@NotNull float[] fArr, @NotNull Collection<Integer> indices) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        float[] fArr2 = new float[indices.size()];
        Iterator<Integer> it = indices.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            fArr2[i11] = fArr[it.next().intValue()];
            i11++;
        }
        return fArr2;
    }

    @NotNull
    /* renamed from: nv */
    public static final <T extends Comparable<? super T>> T[] m142021nv(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length == 0) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length);
        C35645f0.m144275o(objArrCopyOf, "copyOf(...)");
        T[] tArr2 = (T[]) ((Comparable[]) objArrCopyOf);
        C35407q.m143016h4(tArr2, C3132g.m5196x());
        return tArr2;
    }

    /* renamed from: nw */
    public static long m142022nw(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        long j11 = 0;
        for (long j12 : jArr) {
            j11 += j12;
        }
        return j11;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35063f
    /* renamed from: nx */
    public static final int m142023nx(byte[] bArr, InterfaceC39210l<? super Byte, C36649t1> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        for (byte b11 : bArr) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(Byte.valueOf(b11)).m149692q0());
        }
        return iM149667j;
    }

    @NotNull
    /* renamed from: ny */
    public static final <T> List<T> m142024ny(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t11 : tArr) {
            if (!predicate.invoke(t11).booleanValue()) {
                break;
            }
            arrayList.add(t11);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: nz */
    public static final <T> Set<T> m142025nz(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return (Set) m142408zy(tArr, new LinkedHashSet(C35388j1.m142584j(tArr.length)));
    }

    /* renamed from: o5 */
    public static final boolean m142026o5(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return !(cArr.length == 0);
    }

    @NotNull
    /* renamed from: o6 */
    public static final <K, V> Map<K, V> m142027o6(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Integer, ? extends V> valueTransform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(iArr.length), 16));
        for (int i11 : iArr) {
            linkedHashMap.put(keySelector.invoke(Integer.valueOf(i11)), valueTransform.invoke(Integer.valueOf(i11)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: o7 */
    public static final <V, M extends Map<? super Short, ? super V>> M m142028o7(short[] sArr, M destination, InterfaceC39210l<? super Short, ? extends V> valueSelector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        for (short s11 : sArr) {
            destination.put(Short.valueOf(s11), valueSelector.invoke(Short.valueOf(s11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: o8 */
    public static final double m142029o8(double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return dArr[4];
    }

    @NotNull
    /* renamed from: o9 */
    public static final List<Byte> m142030o9(@NotNull byte[] bArr, int i11) {
        C35645f0.m144276p(bArr, "<this>");
        if (i11 >= 0) {
            return m141220Ox(bArr, C41577u.m168385u(bArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: oA */
    public static final <R, V> List<V> m142031oA(@NotNull double[] dArr, @NotNull Iterable<? extends R> other, @NotNull InterfaceC39214p<? super Double, ? super R, ? extends V> transform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int length = dArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(transform.invoke(Double.valueOf(dArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: oa */
    public static final <T> T m142032oa(T[] tArr, int i11) {
        C35645f0.m144276p(tArr, "<this>");
        return (T) m141526Ye(tArr, i11);
    }

    @NotNull
    /* renamed from: ob */
    public static final <C extends Collection<? super Character>> C m142033ob(@NotNull char[] cArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (char c11 : cArr) {
            if (predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                destination.add(Character.valueOf(c11));
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: oc */
    public static final Double m142034oc(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        return Double.valueOf(dArr[0]);
    }

    /* renamed from: od */
    public static final <R> R m142035od(@NotNull byte[] bArr, R r11, @NotNull InterfaceC39214p<? super R, ? super Byte, ? extends R> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (byte b11 : bArr) {
            r11 = operation.invoke(r11, Byte.valueOf(b11));
        }
        return r11;
    }

    /* renamed from: oe */
    public static final void m142036oe(@NotNull short[] sArr, @NotNull InterfaceC39214p<? super Integer, ? super Short, C35487h2> action) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = sArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Short.valueOf(sArr[i11]));
            i11++;
            i12++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: of */
    public static final <T, K, V> Map<K, List<V>> m142037of(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector, @NotNull InterfaceC39210l<? super T, ? extends V> valueTransform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AbstractC0000a.a aVar : tArr) {
            K kInvoke = keySelector.invoke(aVar);
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(aVar));
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: og */
    public static final Set<Character> m142038og(@NotNull char[] cArr, @NotNull Iterable<Character> other) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Character> setM141865iz = m141865iz(cArr);
        C35396m0.m142723T0(setM141865iz, other);
        return setM141865iz;
    }

    @NotNull
    /* renamed from: oh */
    public static final String m142039oh(@NotNull boolean[] zArr, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i11, @NotNull CharSequence truncated, @Nullable InterfaceC39210l<? super Boolean, ? extends CharSequence> interfaceC39210l) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(separator, "separator");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(postfix, "postfix");
        C35645f0.m144276p(truncated, "truncated");
        return ((StringBuilder) m141462Wg(zArr, new StringBuilder(), separator, prefix, postfix, i11, truncated, interfaceC39210l)).toString();
    }

    @Nullable
    /* renamed from: oi */
    public static final <T> T m142040oi(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = tArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            T t11 = tArr[length];
            if (predicate.invoke(t11).booleanValue()) {
                return t11;
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxByOrThrow")
    /* renamed from: oj */
    public static final <R extends Comparable<? super R>> byte m142041oj(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        byte b11 = bArr[0];
        int iM142388ze = m142388ze(bArr);
        if (iM142388ze != 0) {
            R rInvoke = selector.invoke(Byte.valueOf(b11));
            int i11 = 1;
            if (1 <= iM142388ze) {
                while (true) {
                    byte b12 = bArr[i11];
                    R rInvoke2 = selector.invoke(Byte.valueOf(b12));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        b11 = b12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM142388ze) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return b11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: ok */
    public static final Double m142042ok(short[] sArr, InterfaceC39210l<? super Short, Double> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Short.valueOf(sArr[0])).doubleValue();
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Short.valueOf(sArr[i11])).doubleValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: ol */
    public static final Double m142043ol(@NotNull double[] dArr, @NotNull Comparator<? super Double> comparator) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (dArr.length == 0) {
            return null;
        }
        double d11 = dArr[0];
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                double d12 = dArr[i11];
                if (comparator.compare(Double.valueOf(d11), Double.valueOf(d12)) < 0) {
                    d11 = d12;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(d11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: om */
    public static final <R extends Comparable<? super R>> R m142044om(char[] cArr, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Character.valueOf(cArr[0]));
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                R rInvoke2 = selector.invoke(Character.valueOf(cArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: on */
    public static final <R> R m142045on(boolean[] zArr, Comparator<? super R> comparator, InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Boolean.valueOf(zArr[0]));
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                Object obj2 = (R) selector.invoke(Boolean.valueOf(zArr[i11]));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    /* renamed from: oo */
    public static final <T> boolean m142046oo(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return tArr.length == 0;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: op */
    public static final Boolean m142047op(@NotNull boolean[] zArr, @NotNull Random random) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (zArr.length == 0) {
            return null;
        }
        return Boolean.valueOf(zArr[random.nextInt(zArr.length)]);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: oq */
    public static final Short m142048oq(@NotNull short[] sArr, @NotNull InterfaceC39214p<? super Short, ? super Short, Short> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (sArr.length == 0) {
            return null;
        }
        short sShortValue = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                sShortValue = operation.invoke(Short.valueOf(sShortValue), Short.valueOf(sArr[i11])).shortValue();
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Short.valueOf(sShortValue);
    }

    /* renamed from: or */
    public static void m142049or(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        int length = (sArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iM140945Ge = m140945Ge(sArr);
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            short s11 = sArr[i11];
            sArr[i11] = sArr[iM140945Ge];
            sArr[iM140945Ge] = s11;
            iM140945Ge--;
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: os */
    public static final List<Float> m142050os(float[] fArr, InterfaceC39215q<? super Integer, ? super Float, ? super Float, Float> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (fArr.length == 0) {
            return C35381h0.m142535J();
        }
        float fFloatValue = fArr[0];
        ArrayList arrayList = new ArrayList(fArr.length);
        arrayList.add(Float.valueOf(fFloatValue));
        int length = fArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            fFloatValue = operation.invoke(Integer.valueOf(i11), Float.valueOf(fFloatValue), Float.valueOf(fArr[i11])).floatValue();
            arrayList.add(Float.valueOf(fFloatValue));
        }
        return arrayList;
    }

    /* renamed from: ot */
    public static final int m142051ot(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Integer numValueOf = null;
        boolean z11 = false;
        for (int i11 : iArr) {
            if (predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                numValueOf = Integer.valueOf(i11);
                z11 = true;
            }
        }
        if (!z11) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C35645f0.m144274n(numValueOf, "null cannot be cast to non-null type kotlin.Int");
        return numValueOf.intValue();
    }

    @NotNull
    /* renamed from: ou */
    public static final float[] m142052ou(@NotNull float[] fArr, @NotNull C41568l indices) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? new float[0] : C35407q.m143018i1(fArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
    }

    @NotNull
    /* renamed from: ov */
    public static final short[] m142053ov(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length == 0) {
            return sArr;
        }
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C35645f0.m144275o(sArrCopyOf, "copyOf(...)");
        m141249Pu(sArrCopyOf);
        return sArrCopyOf;
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: ow */
    public static final int m142054ow(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Integer> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (byte b11 : bArr) {
            iIntValue += selector.invoke(Byte.valueOf(b11)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35063f
    /* renamed from: ox */
    public static final int m142055ox(char[] cArr, InterfaceC39210l<? super Character, C36649t1> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        for (char c11 : cArr) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(Character.valueOf(c11)).m149692q0());
        }
        return iM149667j;
    }

    @NotNull
    /* renamed from: oy */
    public static final List<Short> m142056oy(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (short s11 : sArr) {
            if (!predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                break;
            }
            arrayList.add(Short.valueOf(s11));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: oz */
    public static final Set<Short> m142057oz(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return (Set) m140773Ay(sArr, new LinkedHashSet(C35388j1.m142584j(sArr.length)));
    }

    /* renamed from: p5 */
    public static final boolean m142058p5(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (char c11 : cArr) {
            if (predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: p6 */
    public static final <K> Map<K, Long> m142059p6(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends K> keySelector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(jArr.length), 16));
        for (long j11 : jArr) {
            linkedHashMap.put(keySelector.invoke(Long.valueOf(j11)), Long.valueOf(j11));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: p7 */
    public static final <V, M extends Map<? super Boolean, ? super V>> M m142060p7(boolean[] zArr, M destination, InterfaceC39210l<? super Boolean, ? extends V> valueSelector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        for (boolean z11 : zArr) {
            destination.put(Boolean.valueOf(z11), valueSelector.invoke(Boolean.valueOf(z11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: p8 */
    public static final float m142061p8(float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return fArr[4];
    }

    @NotNull
    /* renamed from: p9 */
    public static final List<Character> m142062p9(@NotNull char[] cArr, int i11) {
        C35645f0.m144276p(cArr, "<this>");
        if (i11 >= 0) {
            return m141252Px(cArr, C41577u.m168385u(cArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: pA */
    public static final List<Pair<Double, Double>> m142063pA(@NotNull double[] dArr, @NotNull double[] other) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(dArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(Double.valueOf(dArr[i11]), Double.valueOf(other[i11])));
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: pa */
    public static final Short m142064pa(short[] sArr, int i11) {
        C35645f0.m144276p(sArr, "<this>");
        return m141559Ze(sArr, i11);
    }

    @NotNull
    /* renamed from: pb */
    public static final <C extends Collection<? super Double>> C m142065pb(@NotNull double[] dArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (double d11 : dArr) {
            if (predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                destination.add(Double.valueOf(d11));
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: pc */
    public static final Double m142066pc(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (double d11 : dArr) {
            if (predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                return Double.valueOf(d11);
            }
        }
        return null;
    }

    /* renamed from: pd */
    public static final <R> R m142067pd(@NotNull char[] cArr, R r11, @NotNull InterfaceC39214p<? super R, ? super Character, ? extends R> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (char c11 : cArr) {
            r11 = operation.invoke(r11, Character.valueOf(c11));
        }
        return r11;
    }

    /* renamed from: pe */
    public static final void m142068pe(@NotNull boolean[] zArr, @NotNull InterfaceC39214p<? super Integer, ? super Boolean, C35487h2> action) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(action, "action");
        int length = zArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            action.invoke(Integer.valueOf(i12), Boolean.valueOf(zArr[i11]));
            i11++;
            i12++;
        }
    }

    @NotNull
    /* renamed from: pf */
    public static final <K> Map<K, List<Short>> m142069pf(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends K> keySelector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (short s11 : sArr) {
            K kInvoke = keySelector.invoke(Short.valueOf(s11));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Short.valueOf(s11));
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: pg */
    public static final Set<Double> m142070pg(@NotNull double[] dArr, @NotNull Iterable<Double> other) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Double> setM141897jz = m141897jz(dArr);
        C35396m0.m142723T0(setM141897jz, other);
        return setM141897jz;
    }

    /* renamed from: ph */
    public static /* synthetic */ String m142071ph(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i12 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i12 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        if ((i12 & 16) != 0) {
            charSequence4 = C35212b.f133044f;
        }
        if ((i12 & 32) != 0) {
            interfaceC39210l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC39210l interfaceC39210l2 = interfaceC39210l;
        return m141785gh(bArr, charSequence, charSequence2, charSequence3, i11, charSequence5, interfaceC39210l2);
    }

    @Nullable
    /* renamed from: pi */
    public static final Short m142072pi(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length == 0) {
            return null;
        }
        return Short.valueOf(sArr[sArr.length - 1]);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxByOrThrow")
    /* renamed from: pj */
    public static final <R extends Comparable<? super R>> char m142073pj(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        char c11 = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        if (iM140753Ae != 0) {
            R rInvoke = selector.invoke(Character.valueOf(c11));
            int i11 = 1;
            if (1 <= iM140753Ae) {
                while (true) {
                    char c12 = cArr[i11];
                    R rInvoke2 = selector.invoke(Character.valueOf(c12));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        c11 = c12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140753Ae) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return c11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: pk */
    public static final Double m142074pk(boolean[] zArr, InterfaceC39210l<? super Boolean, Double> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Boolean.valueOf(zArr[0])).doubleValue();
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Boolean.valueOf(zArr[i11])).doubleValue());
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: pl */
    public static final Float m142075pl(@NotNull float[] fArr, @NotNull Comparator<? super Float> comparator) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (fArr.length == 0) {
            return null;
        }
        float f11 = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                float f12 = fArr[i11];
                if (comparator.compare(Float.valueOf(f11), Float.valueOf(f12)) < 0) {
                    f11 = f12;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(f11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: pm */
    public static final <R extends Comparable<? super R>> R m142076pm(double[] dArr, InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Double.valueOf(dArr[0]));
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                R rInvoke2 = selector.invoke(Double.valueOf(dArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: pn */
    public static final Byte m142077pn(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length == 0) {
            return null;
        }
        byte b11 = bArr[0];
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte b12 = bArr[i11];
                if (b11 > b12) {
                    b11 = b12;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Byte.valueOf(b11);
    }

    /* renamed from: po */
    public static final <T> boolean m142078po(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : tArr) {
            if (predicate.invoke(t11).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: pp */
    public static final Byte m142079pp(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return m142111qp(bArr, Random.Default);
    }

    /* renamed from: pq */
    public static final byte m142080pq(@NotNull byte[] bArr, @NotNull InterfaceC39214p<? super Byte, ? super Byte, Byte> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM142388ze = m142388ze(bArr);
        if (iM142388ze < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bByteValue = bArr[iM142388ze];
        for (int i11 = iM142388ze - 1; i11 >= 0; i11--) {
            bByteValue = operation.invoke(Byte.valueOf(bArr[i11]), Byte.valueOf(bByteValue)).byteValue();
        }
        return bByteValue;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: pr */
    public static void m142081pr(@NotNull short[] sArr, int i11, int i12) {
        C35645f0.m144276p(sArr, "<this>");
        AbstractC35368d.Companion.m142478d(i11, i12, sArr.length);
        int i13 = (i11 + i12) / 2;
        if (i11 == i13) {
            return;
        }
        int i14 = i12 - 1;
        while (i11 < i13) {
            short s11 = sArr[i11];
            sArr[i11] = sArr[i14];
            sArr[i14] = s11;
            i14--;
            i11++;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: ps */
    public static final List<Integer> m142082ps(int[] iArr, InterfaceC39215q<? super Integer, ? super Integer, ? super Integer, Integer> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (iArr.length == 0) {
            return C35381h0.m142535J();
        }
        int iIntValue = iArr[0];
        ArrayList arrayList = new ArrayList(iArr.length);
        arrayList.add(Integer.valueOf(iIntValue));
        int length = iArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            iIntValue = operation.invoke(Integer.valueOf(i11), Integer.valueOf(iIntValue), Integer.valueOf(iArr[i11])).intValue();
            arrayList.add(Integer.valueOf(iIntValue));
        }
        return arrayList;
    }

    /* renamed from: pt */
    public static long m142083pt(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        int length = jArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return jArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @NotNull
    /* renamed from: pu */
    public static int[] m142084pu(@NotNull int[] iArr, @NotNull Collection<Integer> indices) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        int[] iArr2 = new int[indices.size()];
        Iterator<Integer> it = indices.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr2[i11] = iArr[it.next().intValue()];
            i11++;
        }
        return iArr2;
    }

    @NotNull
    /* renamed from: pv */
    public static final <T> T[] m142085pv(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        C35645f0.m144275o(tArr2, "copyOf(...)");
        C35407q.m143016h4(tArr2, comparator);
        return tArr2;
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: pw */
    public static final int m142086pw(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Integer> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (char c11 : cArr) {
            iIntValue += selector.invoke(Character.valueOf(c11)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35063f
    /* renamed from: px */
    public static final int m142087px(double[] dArr, InterfaceC39210l<? super Double, C36649t1> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        for (double d11 : dArr) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(Double.valueOf(d11)).m149692q0());
        }
        return iM149667j;
    }

    @NotNull
    /* renamed from: py */
    public static final List<Boolean> m142088py(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (boolean z11 : zArr) {
            if (!predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                break;
            }
            arrayList.add(Boolean.valueOf(z11));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: pz */
    public static final Set<Boolean> m142089pz(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return (Set) m140805By(zArr, new LinkedHashSet(C35388j1.m142584j(zArr.length)));
    }

    /* renamed from: q5 */
    public static final boolean m142090q5(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return !(dArr.length == 0);
    }

    @NotNull
    /* renamed from: q6 */
    public static final <K, V> Map<K, V> m142091q6(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Long, ? extends V> valueTransform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(jArr.length), 16));
        for (long j11 : jArr) {
            linkedHashMap.put(keySelector.invoke(Long.valueOf(j11)), valueTransform.invoke(Long.valueOf(j11)));
        }
        return linkedHashMap;
    }

    /* renamed from: q7 */
    public static final double m142092q7(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        double d11 = 0.0d;
        int i11 = 0;
        for (byte b11 : bArr) {
            d11 += b11;
            i11++;
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return d11 / i11;
    }

    @InterfaceC35063f
    /* renamed from: q8 */
    public static final int m142093q8(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return iArr[4];
    }

    @NotNull
    /* renamed from: q9 */
    public static final List<Double> m142094q9(@NotNull double[] dArr, int i11) {
        C35645f0.m144276p(dArr, "<this>");
        if (i11 >= 0) {
            return m141284Qx(dArr, C41577u.m168385u(dArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: qA */
    public static final <V> List<V> m142095qA(@NotNull double[] dArr, @NotNull double[] other, @NotNull InterfaceC39214p<? super Double, ? super Double, ? extends V> transform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(dArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Double.valueOf(dArr[i11]), Double.valueOf(other[i11])));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: qa */
    public static final List<Byte> m142096qa(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (byte b11 : bArr) {
            if (predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                arrayList.add(Byte.valueOf(b11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: qb */
    public static final <C extends Collection<? super Float>> C m142097qb(@NotNull float[] fArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (float f11 : fArr) {
            if (predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                destination.add(Float.valueOf(f11));
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: qc */
    public static final Float m142098qc(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[0]);
    }

    /* renamed from: qd */
    public static final <R> R m142099qd(@NotNull double[] dArr, R r11, @NotNull InterfaceC39214p<? super R, ? super Double, ? extends R> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (double d11 : dArr) {
            r11 = operation.invoke(r11, Double.valueOf(d11));
        }
        return r11;
    }

    @NotNull
    /* renamed from: qe */
    public static C41568l m142100qe(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return new C41568l(0, m142388ze(bArr));
    }

    @NotNull
    /* renamed from: qf */
    public static final <K, V> Map<K, List<V>> m142101qf(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Short, ? extends V> valueTransform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (short s11 : sArr) {
            K kInvoke = keySelector.invoke(Short.valueOf(s11));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(Short.valueOf(s11)));
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: qg */
    public static final Set<Float> m142102qg(@NotNull float[] fArr, @NotNull Iterable<Float> other) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Float> setM141929kz = m141929kz(fArr);
        C35396m0.m142723T0(setM141929kz, other);
        return setM141929kz;
    }

    /* renamed from: qh */
    public static /* synthetic */ String m142103qh(char[] cArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i12 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i12 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        if ((i12 & 16) != 0) {
            charSequence4 = C35212b.f133044f;
        }
        if ((i12 & 32) != 0) {
            interfaceC39210l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC39210l interfaceC39210l2 = interfaceC39210l;
        return m141817hh(cArr, charSequence, charSequence2, charSequence3, i11, charSequence5, interfaceC39210l2);
    }

    @Nullable
    /* renamed from: qi */
    public static final Short m142104qi(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = sArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            short s11 = sArr[length];
            if (predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                return Short.valueOf(s11);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxByOrThrow")
    /* renamed from: qj */
    public static final <R extends Comparable<? super R>> double m142105qj(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double d11 = dArr[0];
        int iM140785Be = m140785Be(dArr);
        if (iM140785Be != 0) {
            R rInvoke = selector.invoke(Double.valueOf(d11));
            int i11 = 1;
            if (1 <= iM140785Be) {
                while (true) {
                    double d12 = dArr[i11];
                    R rInvoke2 = selector.invoke(Double.valueOf(d12));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        d11 = d12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140785Be) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return d11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: qk */
    public static final Float m142106qk(byte[] bArr, InterfaceC39210l<? super Byte, Float> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Byte.valueOf(bArr[0])).floatValue();
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Byte.valueOf(bArr[i11])).floatValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: ql */
    public static final Integer m142107ql(@NotNull int[] iArr, @NotNull Comparator<? super Integer> comparator) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (iArr.length == 0) {
            return null;
        }
        int i11 = iArr[0];
        int iM140849De = m140849De(iArr);
        int i12 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int i13 = iArr[i12];
                if (comparator.compare(Integer.valueOf(i11), Integer.valueOf(i13)) < 0) {
                    i11 = i13;
                }
                if (i12 == iM140849De) {
                    break;
                }
                i12++;
            }
        }
        return Integer.valueOf(i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: qm */
    public static final <R extends Comparable<? super R>> R m142108qm(float[] fArr, InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Float.valueOf(fArr[0]));
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                R rInvoke2 = selector.invoke(Float.valueOf(fArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: qn */
    public static final Character m142109qn(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length == 0) {
            return null;
        }
        char c11 = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                char c12 = cArr[i11];
                if (C35645f0.m144280t(c11, c12) > 0) {
                    c11 = c12;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(c11);
    }

    /* renamed from: qo */
    public static final boolean m142110qo(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return sArr.length == 0;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: qp */
    public static final Byte m142111qp(@NotNull byte[] bArr, @NotNull Random random) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (bArr.length == 0) {
            return null;
        }
        return Byte.valueOf(bArr[random.nextInt(bArr.length)]);
    }

    /* renamed from: qq */
    public static final char m142112qq(@NotNull char[] cArr, @NotNull InterfaceC39214p<? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140753Ae = m140753Ae(cArr);
        if (iM140753Ae < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        char cCharValue = cArr[iM140753Ae];
        for (int i11 = iM140753Ae - 1; i11 >= 0; i11--) {
            cCharValue = operation.invoke(Character.valueOf(cArr[i11]), Character.valueOf(cCharValue)).charValue();
        }
        return cCharValue;
    }

    /* renamed from: qr */
    public static final void m142113qr(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        int length = (zArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iM140977He = m140977He(zArr);
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            boolean z11 = zArr[i11];
            zArr[i11] = zArr[iM140977He];
            zArr[iM140977He] = z11;
            iM140977He--;
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: qs */
    public static final List<Long> m142114qs(long[] jArr, InterfaceC39215q<? super Integer, ? super Long, ? super Long, Long> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (jArr.length == 0) {
            return C35381h0.m142535J();
        }
        long jLongValue = jArr[0];
        ArrayList arrayList = new ArrayList(jArr.length);
        arrayList.add(Long.valueOf(jLongValue));
        int length = jArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            jLongValue = operation.invoke(Integer.valueOf(i11), Long.valueOf(jLongValue), Long.valueOf(jArr[i11])).longValue();
            arrayList.add(Long.valueOf(jLongValue));
        }
        return arrayList;
    }

    /* renamed from: qt */
    public static final long m142115qt(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Long lValueOf = null;
        boolean z11 = false;
        for (long j11 : jArr) {
            if (predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                lValueOf = Long.valueOf(j11);
                z11 = true;
            }
        }
        if (!z11) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C35645f0.m144274n(lValueOf, "null cannot be cast to non-null type kotlin.Long");
        return lValueOf.longValue();
    }

    @NotNull
    /* renamed from: qu */
    public static int[] m142116qu(@NotNull int[] iArr, @NotNull C41568l indices) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? new int[0] : C35407q.m143023j1(iArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
    }

    @NotNull
    /* renamed from: qv */
    public static final <R extends Comparable<? super R>> List<Byte> m142117qv(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141282Qv(bArr, new C3132g.a(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: qw */
    public static final int m142118qw(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Integer> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (double d11 : dArr) {
            iIntValue += selector.invoke(Double.valueOf(d11)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35063f
    /* renamed from: qx */
    public static final int m142119qx(float[] fArr, InterfaceC39210l<? super Float, C36649t1> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        for (float f11 : fArr) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(Float.valueOf(f11)).m149692q0());
        }
        return iM149667j;
    }

    @NotNull
    /* renamed from: qy */
    public static final boolean[] m142120qy(@NotNull Boolean[] boolArr) {
        C35645f0.m144276p(boolArr, "<this>");
        int length = boolArr.length;
        boolean[] zArr = new boolean[length];
        for (int i11 = 0; i11 < length; i11++) {
            zArr[i11] = boolArr[i11].booleanValue();
        }
        return zArr;
    }

    @NotNull
    /* renamed from: qz */
    public static final Set<Byte> m142121qz(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        int length = bArr.length;
        return length != 0 ? length != 1 ? (Set) m142216ty(bArr, new LinkedHashSet(C35388j1.m142584j(bArr.length))) : C35421u1.m143431f(Byte.valueOf(bArr[0])) : C35424v1.m143436k();
    }

    /* renamed from: r5 */
    public static final boolean m142122r5(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (double d11 : dArr) {
            if (predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: r6 */
    public static final <T, K> Map<K, T> m142123r6(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(tArr.length), 16));
        for (T t11 : tArr) {
            linkedHashMap.put(keySelector.invoke(t11), t11);
        }
        return linkedHashMap;
    }

    /* renamed from: r7 */
    public static final double m142124r7(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        double d11 = 0.0d;
        int i11 = 0;
        for (double d12 : dArr) {
            d11 += d12;
            i11++;
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return d11 / i11;
    }

    @InterfaceC35063f
    /* renamed from: r8 */
    public static final long m142125r8(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return jArr[4];
    }

    @NotNull
    /* renamed from: r9 */
    public static final List<Float> m142126r9(@NotNull float[] fArr, int i11) {
        C35645f0.m144276p(fArr, "<this>");
        if (i11 >= 0) {
            return m141316Rx(fArr, C41577u.m168385u(fArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: rA */
    public static final <R> List<Pair<Double, R>> m142127rA(@NotNull double[] dArr, @NotNull R[] other) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(dArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            double d11 = dArr[i11];
            arrayList.add(C35632j1.m144207a(Double.valueOf(d11), other[i11]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: ra */
    public static final List<Character> m142128ra(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (char c11 : cArr) {
            if (predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                arrayList.add(Character.valueOf(c11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: rb */
    public static final <C extends Collection<? super Integer>> C m142129rb(@NotNull int[] iArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 : iArr) {
            if (predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                destination.add(Integer.valueOf(i11));
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: rc */
    public static final Float m142130rc(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (float f11 : fArr) {
            if (predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                return Float.valueOf(f11);
            }
        }
        return null;
    }

    /* renamed from: rd */
    public static final <R> R m142131rd(@NotNull float[] fArr, R r11, @NotNull InterfaceC39214p<? super R, ? super Float, ? extends R> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (float f11 : fArr) {
            r11 = operation.invoke(r11, Float.valueOf(f11));
        }
        return r11;
    }

    @NotNull
    /* renamed from: re */
    public static final C41568l m142132re(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return new C41568l(0, m140753Ae(cArr));
    }

    @NotNull
    /* renamed from: rf */
    public static final <K> Map<K, List<Boolean>> m142133rf(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends K> keySelector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (boolean z11 : zArr) {
            K kInvoke = keySelector.invoke(Boolean.valueOf(z11));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Boolean.valueOf(z11));
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: rg */
    public static final Set<Integer> m142134rg(@NotNull int[] iArr, @NotNull Iterable<Integer> other) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Integer> setM141961lz = m141961lz(iArr);
        C35396m0.m142723T0(setM141961lz, other);
        return setM141961lz;
    }

    /* renamed from: rh */
    public static /* synthetic */ String m142135rh(double[] dArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i12 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i12 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        if ((i12 & 16) != 0) {
            charSequence4 = C35212b.f133044f;
        }
        if ((i12 & 32) != 0) {
            interfaceC39210l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC39210l interfaceC39210l2 = interfaceC39210l;
        return m141848ih(dArr, charSequence, charSequence2, charSequence3, i11, charSequence5, interfaceC39210l2);
    }

    @NotNull
    /* renamed from: ri */
    public static final <R> List<R> m142136ri(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends R> transform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b11 : bArr) {
            arrayList.add(transform.invoke(Byte.valueOf(b11)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxByOrThrow")
    /* renamed from: rj */
    public static final <R extends Comparable<? super R>> float m142137rj(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float f11 = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        if (iM140817Ce != 0) {
            R rInvoke = selector.invoke(Float.valueOf(f11));
            int i11 = 1;
            if (1 <= iM140817Ce) {
                while (true) {
                    float f12 = fArr[i11];
                    R rInvoke2 = selector.invoke(Float.valueOf(f12));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        f11 = f12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140817Ce) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return f11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: rk */
    public static final Float m142138rk(char[] cArr, InterfaceC39210l<? super Character, Float> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Character.valueOf(cArr[0])).floatValue();
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Character.valueOf(cArr[i11])).floatValue());
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: rl */
    public static final Long m142139rl(@NotNull long[] jArr, @NotNull Comparator<? super Long> comparator) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (jArr.length == 0) {
            return null;
        }
        long j11 = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long j12 = jArr[i11];
                if (comparator.compare(Long.valueOf(j11), Long.valueOf(j12)) < 0) {
                    j11 = j12;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Long.valueOf(j11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: rm */
    public static final <R extends Comparable<? super R>> R m142140rm(int[] iArr, InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Integer.valueOf(iArr[0]));
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                R rInvoke2 = selector.invoke(Integer.valueOf(iArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: rn */
    public static final <T extends Comparable<? super T>> T m142141rn(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        T t11 = tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                T t12 = tArr[i11];
                if (t11.compareTo(t12) > 0) {
                    t11 = t12;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return t11;
    }

    /* renamed from: ro */
    public static final boolean m142142ro(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (short s11 : sArr) {
            if (predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: rp */
    public static final Character m142143rp(char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return m142175sp(cArr, Random.Default);
    }

    /* renamed from: rq */
    public static final double m142144rq(@NotNull double[] dArr, @NotNull InterfaceC39214p<? super Double, ? super Double, Double> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140785Be = m140785Be(dArr);
        if (iM140785Be < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        double dDoubleValue = dArr[iM140785Be];
        for (int i11 = iM140785Be - 1; i11 >= 0; i11--) {
            dDoubleValue = operation.invoke(Double.valueOf(dArr[i11]), Double.valueOf(dDoubleValue)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    /* renamed from: rr */
    public static final void m142145rr(@NotNull boolean[] zArr, int i11, int i12) {
        C35645f0.m144276p(zArr, "<this>");
        AbstractC35368d.Companion.m142478d(i11, i12, zArr.length);
        int i13 = (i11 + i12) / 2;
        if (i11 == i13) {
            return;
        }
        int i14 = i12 - 1;
        while (i11 < i13) {
            boolean z11 = zArr[i11];
            zArr[i11] = zArr[i14];
            zArr[i14] = z11;
            i14--;
            i11++;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: rs */
    public static final <S, T extends S> List<S> m142146rs(@NotNull T[] tArr, @NotNull InterfaceC39215q<? super Integer, ? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (tArr.length == 0) {
            return C35381h0.m142535J();
        }
        S sInvoke = (Object) tArr[0];
        ArrayList arrayList = new ArrayList(tArr.length);
        arrayList.add(sInvoke);
        int length = tArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            sInvoke = operation.invoke(Integer.valueOf(i11), sInvoke, (Object) tArr[i11]);
            arrayList.add(sInvoke);
        }
        return arrayList;
    }

    /* renamed from: rt */
    public static <T> T m142147rt(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return tArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @NotNull
    /* renamed from: ru */
    public static long[] m142148ru(@NotNull long[] jArr, @NotNull Collection<Integer> indices) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        long[] jArr2 = new long[indices.size()];
        Iterator<Integer> it = indices.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            jArr2[i11] = jArr[it.next().intValue()];
            i11++;
        }
        return jArr2;
    }

    @NotNull
    /* renamed from: rv */
    public static final <R extends Comparable<? super R>> List<Character> m142149rv(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141314Rv(cArr, new C3132g.a(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: rw */
    public static final int m142150rw(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Integer> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (float f11 : fArr) {
            iIntValue += selector.invoke(Float.valueOf(f11)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35063f
    /* renamed from: rx */
    public static final int m142151rx(int[] iArr, InterfaceC39210l<? super Integer, C36649t1> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        for (int i11 : iArr) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(Integer.valueOf(i11)).m149692q0());
        }
        return iM149667j;
    }

    @NotNull
    /* renamed from: ry */
    public static final byte[] m142152ry(@NotNull Byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr2[i11] = bArr[i11].byteValue();
        }
        return bArr2;
    }

    @NotNull
    /* renamed from: rz */
    public static final Set<Character> m142153rz(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        int length = cArr.length;
        return length != 0 ? length != 1 ? (Set) m142248uy(cArr, new LinkedHashSet(C35388j1.m142584j(C41577u.m168251B(cArr.length, 128)))) : C35421u1.m143431f(Character.valueOf(cArr[0])) : C35424v1.m143436k();
    }

    /* renamed from: s5 */
    public static final boolean m142154s5(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return !(fArr.length == 0);
    }

    @NotNull
    /* renamed from: s6 */
    public static final <T, K, V> Map<K, V> m142155s6(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector, @NotNull InterfaceC39210l<? super T, ? extends V> valueTransform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(tArr.length), 16));
        for (T t11 : tArr) {
            linkedHashMap.put(keySelector.invoke(t11), valueTransform.invoke(t11));
        }
        return linkedHashMap;
    }

    /* renamed from: s7 */
    public static final double m142156s7(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        double d11 = 0.0d;
        int i11 = 0;
        for (float f11 : fArr) {
            d11 += f11;
            i11++;
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return d11 / i11;
    }

    @InterfaceC35063f
    /* renamed from: s8 */
    public static final <T> T m142157s8(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return tArr[4];
    }

    @NotNull
    /* renamed from: s9 */
    public static final List<Integer> m142158s9(@NotNull int[] iArr, int i11) {
        C35645f0.m144276p(iArr, "<this>");
        if (i11 >= 0) {
            return m141348Sx(iArr, C41577u.m168385u(iArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: sA */
    public static final <R, V> List<V> m142159sA(@NotNull double[] dArr, @NotNull R[] other, @NotNull InterfaceC39214p<? super Double, ? super R, ? extends V> transform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(dArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Double.valueOf(dArr[i11]), other[i11]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: sa */
    public static final List<Double> m142160sa(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (double d11 : dArr) {
            if (predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                arrayList.add(Double.valueOf(d11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: sb */
    public static final <C extends Collection<? super Long>> C m142161sb(@NotNull long[] jArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (long j11 : jArr) {
            if (predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                destination.add(Long.valueOf(j11));
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: sc */
    public static final Integer m142162sc(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[0]);
    }

    /* renamed from: sd */
    public static final <R> R m142163sd(@NotNull int[] iArr, R r11, @NotNull InterfaceC39214p<? super R, ? super Integer, ? extends R> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int i11 : iArr) {
            r11 = operation.invoke(r11, Integer.valueOf(i11));
        }
        return r11;
    }

    @NotNull
    /* renamed from: se */
    public static final C41568l m142164se(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return new C41568l(0, m140785Be(dArr));
    }

    @NotNull
    /* renamed from: sf */
    public static final <K, V> Map<K, List<V>> m142165sf(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Boolean, ? extends V> valueTransform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (boolean z11 : zArr) {
            K kInvoke = keySelector.invoke(Boolean.valueOf(z11));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(Boolean.valueOf(z11)));
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: sg */
    public static final Set<Long> m142166sg(@NotNull long[] jArr, @NotNull Iterable<Long> other) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Long> setM141993mz = m141993mz(jArr);
        C35396m0.m142723T0(setM141993mz, other);
        return setM141993mz;
    }

    /* renamed from: sh */
    public static /* synthetic */ String m142167sh(float[] fArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i12 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i12 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        if ((i12 & 16) != 0) {
            charSequence4 = C35212b.f133044f;
        }
        if ((i12 & 32) != 0) {
            interfaceC39210l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC39210l interfaceC39210l2 = interfaceC39210l;
        return m141879jh(fArr, charSequence, charSequence2, charSequence3, i11, charSequence5, interfaceC39210l2);
    }

    @NotNull
    /* renamed from: si */
    public static final <R> List<R> m142168si(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, ? extends R> transform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c11 : cArr) {
            arrayList.add(transform.invoke(Character.valueOf(c11)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxByOrThrow")
    /* renamed from: sj */
    public static final <R extends Comparable<? super R>> int m142169sj(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i11 = iArr[0];
        int iM140849De = m140849De(iArr);
        if (iM140849De != 0) {
            R rInvoke = selector.invoke(Integer.valueOf(i11));
            int i12 = 1;
            if (1 <= iM140849De) {
                while (true) {
                    int i13 = iArr[i12];
                    R rInvoke2 = selector.invoke(Integer.valueOf(i13));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        i11 = i13;
                        rInvoke = rInvoke2;
                    }
                    if (i12 == iM140849De) {
                        break;
                    }
                    i12++;
                }
            }
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: sk */
    public static final Float m142170sk(double[] dArr, InterfaceC39210l<? super Double, Float> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Double.valueOf(dArr[0])).floatValue();
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Double.valueOf(dArr[i11])).floatValue());
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: sl */
    public static final <T> T m142171sl(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (tArr.length == 0) {
            return null;
        }
        T t11 = tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                T t12 = tArr[i11];
                if (comparator.compare(t11, t12) < 0) {
                    t11 = t12;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: sm */
    public static final <R extends Comparable<? super R>> R m142172sm(long[] jArr, InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Long.valueOf(jArr[0]));
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                R rInvoke2 = selector.invoke(Long.valueOf(jArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: sn */
    public static final Double m142173sn(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        double dMin = dArr[0];
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                dMin = Math.min(dMin, dArr[i11]);
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dMin);
    }

    /* renamed from: so */
    public static final boolean m142174so(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return zArr.length == 0;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: sp */
    public static final Character m142175sp(@NotNull char[] cArr, @NotNull Random random) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (cArr.length == 0) {
            return null;
        }
        return Character.valueOf(cArr[random.nextInt(cArr.length)]);
    }

    /* renamed from: sq */
    public static final float m142176sq(@NotNull float[] fArr, @NotNull InterfaceC39214p<? super Float, ? super Float, Float> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140817Ce = m140817Ce(fArr);
        if (iM140817Ce < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        float fFloatValue = fArr[iM140817Ce];
        for (int i11 = iM140817Ce - 1; i11 >= 0; i11--) {
            fFloatValue = operation.invoke(Float.valueOf(fArr[i11]), Float.valueOf(fFloatValue)).floatValue();
        }
        return fFloatValue;
    }

    @NotNull
    /* renamed from: sr */
    public static final List<Byte> m142177sr(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length == 0) {
            return C35381h0.m142535J();
        }
        List<Byte> listM141546Yy = m141546Yy(bArr);
        C35402o0.m142811t1(listM141546Yy);
        return listM141546Yy;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: ss */
    public static final List<Short> m142178ss(short[] sArr, InterfaceC39215q<? super Integer, ? super Short, ? super Short, Short> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (sArr.length == 0) {
            return C35381h0.m142535J();
        }
        short sShortValue = sArr[0];
        ArrayList arrayList = new ArrayList(sArr.length);
        arrayList.add(Short.valueOf(sShortValue));
        int length = sArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            sShortValue = operation.invoke(Integer.valueOf(i11), Short.valueOf(sShortValue), Short.valueOf(sArr[i11])).shortValue();
            arrayList.add(Short.valueOf(sShortValue));
        }
        return arrayList;
    }

    /* renamed from: st */
    public static final <T> T m142179st(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        T t11 = null;
        boolean z11 = false;
        for (T t12 : tArr) {
            if (predicate.invoke(t12).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                t11 = t12;
                z11 = true;
            }
        }
        if (z11) {
            return t11;
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: su */
    public static long[] m142180su(@NotNull long[] jArr, @NotNull C41568l indices) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? new long[0] : C35407q.m143028k1(jArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
    }

    @NotNull
    /* renamed from: sv */
    public static final <R extends Comparable<? super R>> List<Double> m142181sv(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141346Sv(dArr, new C3132g.a(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: sw */
    public static final int m142182sw(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Integer> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (int i11 : iArr) {
            iIntValue += selector.invoke(Integer.valueOf(i11)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35063f
    /* renamed from: sx */
    public static final int m142183sx(long[] jArr, InterfaceC39210l<? super Long, C36649t1> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        for (long j11 : jArr) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(Long.valueOf(j11)).m149692q0());
        }
        return iM149667j;
    }

    @NotNull
    /* renamed from: sy */
    public static final char[] m142184sy(@NotNull Character[] chArr) {
        C35645f0.m144276p(chArr, "<this>");
        int length = chArr.length;
        char[] cArr = new char[length];
        for (int i11 = 0; i11 < length; i11++) {
            cArr[i11] = chArr[i11].charValue();
        }
        return cArr;
    }

    @NotNull
    /* renamed from: sz */
    public static final Set<Double> m142185sz(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        int length = dArr.length;
        return length != 0 ? length != 1 ? (Set) m142280vy(dArr, new LinkedHashSet(C35388j1.m142584j(dArr.length))) : C35421u1.m143431f(Double.valueOf(dArr[0])) : C35424v1.m143436k();
    }

    /* renamed from: t5 */
    public static final boolean m142186t5(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (float f11 : fArr) {
            if (predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: t6 */
    public static final <K> Map<K, Short> m142187t6(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends K> keySelector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(sArr.length), 16));
        for (short s11 : sArr) {
            linkedHashMap.put(keySelector.invoke(Short.valueOf(s11)), Short.valueOf(s11));
        }
        return linkedHashMap;
    }

    /* renamed from: t7 */
    public static final double m142188t7(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        double d11 = 0.0d;
        int i11 = 0;
        for (int i12 : iArr) {
            d11 += i12;
            i11++;
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return d11 / i11;
    }

    @InterfaceC35063f
    /* renamed from: t8 */
    public static final short m142189t8(short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return sArr[4];
    }

    @NotNull
    /* renamed from: t9 */
    public static final List<Long> m142190t9(@NotNull long[] jArr, int i11) {
        C35645f0.m144276p(jArr, "<this>");
        if (i11 >= 0) {
            return m141380Tx(jArr, C41577u.m168385u(jArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: tA */
    public static final <R> List<Pair<Float, R>> m142191tA(@NotNull float[] fArr, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(other, "other");
        int length = fArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(C35632j1.m144207a(Float.valueOf(fArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: ta */
    public static final List<Float> m142192ta(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, Boolean> predicate) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (float f11 : fArr) {
            if (predicate.invoke(Float.valueOf(f11)).booleanValue()) {
                arrayList.add(Float.valueOf(f11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: tb */
    public static final <T, C extends Collection<? super T>> C m142193tb(@NotNull T[] tArr, @NotNull C destination, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : tArr) {
            if (predicate.invoke(t11).booleanValue()) {
                destination.add(t11);
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: tc */
    public static final Integer m142194tc(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 : iArr) {
            if (predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                return Integer.valueOf(i11);
            }
        }
        return null;
    }

    /* renamed from: td */
    public static final <R> R m142195td(@NotNull long[] jArr, R r11, @NotNull InterfaceC39214p<? super R, ? super Long, ? extends R> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (long j11 : jArr) {
            r11 = operation.invoke(r11, Long.valueOf(j11));
        }
        return r11;
    }

    @NotNull
    /* renamed from: te */
    public static final C41568l m142196te(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return new C41568l(0, m140817Ce(fArr));
    }

    @NotNull
    /* renamed from: tf */
    public static final <K, M extends Map<? super K, List<Byte>>> M m142197tf(@NotNull byte[] bArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Byte, ? extends K> keySelector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (byte b11 : bArr) {
            K kInvoke = keySelector.invoke(Byte.valueOf(b11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Byte.valueOf(b11));
        }
        return destination;
    }

    @NotNull
    /* renamed from: tg */
    public static final <T> Set<T> m142198tg(@NotNull T[] tArr, @NotNull Iterable<? extends T> other) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<T> setM142025nz = m142025nz(tArr);
        C35396m0.m142723T0(setM142025nz, other);
        return setM142025nz;
    }

    /* renamed from: th */
    public static /* synthetic */ String m142199th(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i12 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i12 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        if ((i12 & 16) != 0) {
            charSequence4 = C35212b.f133044f;
        }
        if ((i12 & 32) != 0) {
            interfaceC39210l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC39210l interfaceC39210l2 = interfaceC39210l;
        return m141911kh(iArr, charSequence, charSequence2, charSequence3, i11, charSequence5, interfaceC39210l2);
    }

    @NotNull
    /* renamed from: ti */
    public static final <R> List<R> m142200ti(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, ? extends R> transform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d11 : dArr) {
            arrayList.add(transform.invoke(Double.valueOf(d11)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxByOrThrow")
    /* renamed from: tj */
    public static final <R extends Comparable<? super R>> long m142201tj(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        long j11 = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        if (iM140881Ee != 0) {
            R rInvoke = selector.invoke(Long.valueOf(j11));
            int i11 = 1;
            if (1 <= iM140881Ee) {
                while (true) {
                    long j12 = jArr[i11];
                    R rInvoke2 = selector.invoke(Long.valueOf(j12));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        j11 = j12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140881Ee) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return j11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: tk */
    public static final Float m142202tk(float[] fArr, InterfaceC39210l<? super Float, Float> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Float.valueOf(fArr[0])).floatValue();
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Float.valueOf(fArr[i11])).floatValue());
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: tl */
    public static final Short m142203tl(@NotNull short[] sArr, @NotNull Comparator<? super Short> comparator) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (sArr.length == 0) {
            return null;
        }
        short s11 = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short s12 = sArr[i11];
                if (comparator.compare(Short.valueOf(s11), Short.valueOf(s12)) < 0) {
                    s11 = s12;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Short.valueOf(s11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: tm */
    public static final <T, R extends Comparable<? super R>> R m142204tm(T[] tArr, InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(tArr[0]);
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                R rInvoke2 = selector.invoke(tArr[i11]);
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: tn */
    public static final Double m142205tn(@NotNull Double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0].doubleValue();
        int iM140913Fe = m140913Fe(dArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, dArr[i11].doubleValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    /* renamed from: to */
    public static final boolean m142206to(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (boolean z11 : zArr) {
            if (predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: tp */
    public static final Double m142207tp(double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return m142239up(dArr, Random.Default);
    }

    /* renamed from: tq */
    public static final int m142208tq(@NotNull int[] iArr, @NotNull InterfaceC39214p<? super Integer, ? super Integer, Integer> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140849De = m140849De(iArr);
        if (iM140849De < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iIntValue = iArr[iM140849De];
        for (int i11 = iM140849De - 1; i11 >= 0; i11--) {
            iIntValue = operation.invoke(Integer.valueOf(iArr[i11]), Integer.valueOf(iIntValue)).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: tr */
    public static final List<Character> m142209tr(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        if (cArr.length == 0) {
            return C35381h0.m142535J();
        }
        List<Character> listM141579Zy = m141579Zy(cArr);
        C35402o0.m142811t1(listM141579Zy);
        return listM141579Zy;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: ts */
    public static final List<Boolean> m142210ts(boolean[] zArr, InterfaceC39215q<? super Integer, ? super Boolean, ? super Boolean, Boolean> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (zArr.length == 0) {
            return C35381h0.m142535J();
        }
        boolean z11 = zArr[0];
        ArrayList arrayList = new ArrayList(zArr.length);
        arrayList.add(Boolean.valueOf(z11));
        int length = zArr.length;
        int i11 = 1;
        while (i11 < length) {
            Boolean boolInvoke = operation.invoke(Integer.valueOf(i11), Boolean.valueOf(z11), Boolean.valueOf(zArr[i11]));
            boolean zBooleanValue = boolInvoke.booleanValue();
            arrayList.add(boolInvoke);
            i11++;
            z11 = zBooleanValue;
        }
        return arrayList;
    }

    /* renamed from: tt */
    public static short m142211tt(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        int length = sArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return sArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @NotNull
    /* renamed from: tu */
    public static final <T> T[] m142212tu(@NotNull T[] tArr, @NotNull Collection<Integer> indices) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        T[] tArr2 = (T[]) C35401o.m142793a(tArr, indices.size());
        Iterator<Integer> it = indices.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            tArr2[i11] = tArr[it.next().intValue()];
            i11++;
        }
        return tArr2;
    }

    @NotNull
    /* renamed from: tv */
    public static final <R extends Comparable<? super R>> List<Float> m142213tv(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141378Tv(fArr, new C3132g.a(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: tw */
    public static final int m142214tw(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Integer> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (long j11 : jArr) {
            iIntValue += selector.invoke(Long.valueOf(j11)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35063f
    /* renamed from: tx */
    public static final <T> int m142215tx(T[] tArr, InterfaceC39210l<? super T, C36649t1> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        for (T t11 : tArr) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(t11).m149692q0());
        }
        return iM149667j;
    }

    @NotNull
    /* renamed from: ty */
    public static final <C extends Collection<? super Byte>> C m142216ty(@NotNull byte[] bArr, @NotNull C destination) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (byte b11 : bArr) {
            destination.add(Byte.valueOf(b11));
        }
        return destination;
    }

    @NotNull
    /* renamed from: tz */
    public static final Set<Float> m142217tz(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        int length = fArr.length;
        return length != 0 ? length != 1 ? (Set) m142312wy(fArr, new LinkedHashSet(C35388j1.m142584j(fArr.length))) : C35421u1.m143431f(Float.valueOf(fArr[0])) : C35424v1.m143436k();
    }

    /* renamed from: u5 */
    public static boolean m142218u5(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return !(iArr.length == 0);
    }

    @NotNull
    /* renamed from: u6 */
    public static final <K, V> Map<K, V> m142219u6(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Short, ? extends V> valueTransform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(sArr.length), 16));
        for (short s11 : sArr) {
            linkedHashMap.put(keySelector.invoke(Short.valueOf(s11)), valueTransform.invoke(Short.valueOf(s11)));
        }
        return linkedHashMap;
    }

    /* renamed from: u7 */
    public static final double m142220u7(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        double d11 = 0.0d;
        int i11 = 0;
        for (long j11 : jArr) {
            d11 += j11;
            i11++;
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return d11 / i11;
    }

    @InterfaceC35063f
    /* renamed from: u8 */
    public static final boolean m142221u8(boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return zArr[4];
    }

    @NotNull
    /* renamed from: u9 */
    public static <T> List<T> m142222u9(@NotNull T[] tArr, int i11) {
        C35645f0.m144276p(tArr, "<this>");
        if (i11 >= 0) {
            return m141413Ux(tArr, C41577u.m168385u(tArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: uA */
    public static final <R, V> List<V> m142223uA(@NotNull float[] fArr, @NotNull Iterable<? extends R> other, @NotNull InterfaceC39214p<? super Float, ? super R, ? extends V> transform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int length = fArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(transform.invoke(Float.valueOf(fArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: ua */
    public static final List<Integer> m142224ua(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (int i11 : iArr) {
            if (predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: ub */
    public static final <C extends Collection<? super Short>> C m142225ub(@NotNull short[] sArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (short s11 : sArr) {
            if (predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                destination.add(Short.valueOf(s11));
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: uc */
    public static final Long m142226uc(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length == 0) {
            return null;
        }
        return Long.valueOf(jArr[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ud */
    public static final <T, R> R m142227ud(@NotNull T[] tArr, R r11, @NotNull InterfaceC39214p<? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (AbstractC0000a.a aVar : tArr) {
            r11 = operation.invoke(r11, aVar);
        }
        return r11;
    }

    @NotNull
    /* renamed from: ue */
    public static C41568l m142228ue(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return new C41568l(0, m140849De(iArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: uf */
    public static final <K, V, M extends Map<? super K, List<V>>> M m142229uf(@NotNull byte[] bArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Byte, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Byte, ? extends V> valueTransform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (byte b11 : bArr) {
            K kInvoke = keySelector.invoke(Byte.valueOf(b11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(Byte.valueOf(b11)));
        }
        return destination;
    }

    @NotNull
    /* renamed from: ug */
    public static final Set<Short> m142230ug(@NotNull short[] sArr, @NotNull Iterable<Short> other) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Short> setM142057oz = m142057oz(sArr);
        C35396m0.m142723T0(setM142057oz, other);
        return setM142057oz;
    }

    /* renamed from: uh */
    public static /* synthetic */ String m142231uh(long[] jArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i12 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i12 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        if ((i12 & 16) != 0) {
            charSequence4 = C35212b.f133044f;
        }
        if ((i12 & 32) != 0) {
            interfaceC39210l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC39210l interfaceC39210l2 = interfaceC39210l;
        return m141943lh(jArr, charSequence, charSequence2, charSequence3, i11, charSequence5, interfaceC39210l2);
    }

    @NotNull
    /* renamed from: ui */
    public static final <R> List<R> m142232ui(@NotNull float[] fArr, @NotNull InterfaceC39210l<? super Float, ? extends R> transform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f11 : fArr) {
            arrayList.add(transform.invoke(Float.valueOf(f11)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxByOrThrow")
    /* renamed from: uj */
    public static final <T, R extends Comparable<? super R>> T m142233uj(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t11 = tArr[0];
        int iM140913Fe = m140913Fe(tArr);
        if (iM140913Fe != 0) {
            R rInvoke = selector.invoke(t11);
            int i11 = 1;
            if (1 <= iM140913Fe) {
                while (true) {
                    T t12 = tArr[i11];
                    R rInvoke2 = selector.invoke(t12);
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        t11 = t12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140913Fe) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return t11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: uk */
    public static final Float m142234uk(int[] iArr, InterfaceC39210l<? super Integer, Float> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Integer.valueOf(iArr[0])).floatValue();
        int iM140849De = m140849De(iArr);
        int i11 = 1;
        if (1 <= iM140849De) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Integer.valueOf(iArr[i11])).floatValue());
                if (i11 == iM140849De) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow")
    /* renamed from: ul */
    public static final byte m142235ul(@NotNull byte[] bArr, @NotNull Comparator<? super Byte> comparator) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        byte b11 = bArr[0];
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte b12 = bArr[i11];
                if (comparator.compare(Byte.valueOf(b11), Byte.valueOf(b12)) < 0) {
                    b11 = b12;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return b11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: um */
    public static final <R extends Comparable<? super R>> R m142236um(short[] sArr, InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Short.valueOf(sArr[0]));
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                R rInvoke2 = selector.invoke(Short.valueOf(sArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: un */
    public static final Float m142237un(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fMin = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                fMin = Math.min(fMin, fArr[i11]);
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fMin);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: uo */
    public static final byte[] m142238uo(byte[] bArr, InterfaceC39210l<? super Byte, C35487h2> action) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (byte b11 : bArr) {
            action.invoke(Byte.valueOf(b11));
        }
        return bArr;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: up */
    public static final Double m142239up(@NotNull double[] dArr, @NotNull Random random) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (dArr.length == 0) {
            return null;
        }
        return Double.valueOf(dArr[random.nextInt(dArr.length)]);
    }

    /* renamed from: uq */
    public static final long m142240uq(@NotNull long[] jArr, @NotNull InterfaceC39214p<? super Long, ? super Long, Long> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140881Ee = m140881Ee(jArr);
        if (iM140881Ee < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jLongValue = jArr[iM140881Ee];
        for (int i11 = iM140881Ee - 1; i11 >= 0; i11--) {
            jLongValue = operation.invoke(Long.valueOf(jArr[i11]), Long.valueOf(jLongValue)).longValue();
        }
        return jLongValue;
    }

    @NotNull
    /* renamed from: ur */
    public static final List<Double> m142241ur(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        if (dArr.length == 0) {
            return C35381h0.m142535J();
        }
        List<Double> listM141613az = m141613az(dArr);
        C35402o0.m142811t1(listM141613az);
        return listM141613az;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: us */
    public static final <R> List<R> m142242us(byte[] bArr, R r11, InterfaceC39214p<? super R, ? super Byte, ? extends R> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (bArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(bArr.length + 1);
        arrayList.add(r11);
        for (byte b11 : bArr) {
            r11 = operation.invoke(r11, Byte.valueOf(b11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    /* renamed from: ut */
    public static final short m142243ut(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Short shValueOf = null;
        boolean z11 = false;
        for (short s11 : sArr) {
            if (predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                shValueOf = Short.valueOf(s11);
                z11 = true;
            }
        }
        if (!z11) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C35645f0.m144274n(shValueOf, "null cannot be cast to non-null type kotlin.Short");
        return shValueOf.shortValue();
    }

    @NotNull
    /* renamed from: uu */
    public static final <T> T[] m142244uu(@NotNull T[] tArr, @NotNull C41568l indices) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? (T[]) C35407q.m143033l1(tArr, 0, 0) : (T[]) C35407q.m143033l1(tArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
    }

    @NotNull
    /* renamed from: uv */
    public static final <R extends Comparable<? super R>> List<Integer> m142245uv(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends R> selector) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141411Uv(iArr, new C3132g.a(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: uw */
    public static final <T> int m142246uw(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Integer> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (T t11 : tArr) {
            iIntValue += selector.invoke(t11).intValue();
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35063f
    /* renamed from: ux */
    public static final int m142247ux(short[] sArr, InterfaceC39210l<? super Short, C36649t1> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        for (short s11 : sArr) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(Short.valueOf(s11)).m149692q0());
        }
        return iM149667j;
    }

    @NotNull
    /* renamed from: uy */
    public static final <C extends Collection<? super Character>> C m142248uy(@NotNull char[] cArr, @NotNull C destination) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (char c11 : cArr) {
            destination.add(Character.valueOf(c11));
        }
        return destination;
    }

    @NotNull
    /* renamed from: uz */
    public static final Set<Integer> m142249uz(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        int length = iArr.length;
        return length != 0 ? length != 1 ? (Set) m142344xy(iArr, new LinkedHashSet(C35388j1.m142584j(iArr.length))) : C35421u1.m143431f(Integer.valueOf(iArr[0])) : C35424v1.m143436k();
    }

    /* renamed from: v5 */
    public static final boolean m142250v5(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, Boolean> predicate) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 : iArr) {
            if (predicate.invoke(Integer.valueOf(i11)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: v6 */
    public static final <K> Map<K, Boolean> m142251v6(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends K> keySelector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(zArr.length), 16));
        for (boolean z11 : zArr) {
            linkedHashMap.put(keySelector.invoke(Boolean.valueOf(z11)), Boolean.valueOf(z11));
        }
        return linkedHashMap;
    }

    /* renamed from: v7 */
    public static final double m142252v7(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        double d11 = 0.0d;
        int i11 = 0;
        for (short s11 : sArr) {
            d11 += s11;
            i11++;
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return d11 / i11;
    }

    /* renamed from: v8 */
    public static boolean m142253v8(@NotNull byte[] bArr, byte b11) {
        C35645f0.m144276p(bArr, "<this>");
        return m141138Mf(bArr, b11) >= 0;
    }

    @NotNull
    /* renamed from: v9 */
    public static final List<Short> m142254v9(@NotNull short[] sArr, int i11) {
        C35645f0.m144276p(sArr, "<this>");
        if (i11 >= 0) {
            return m141446Vx(sArr, C41577u.m168385u(sArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: vA */
    public static final List<Pair<Float, Float>> m142255vA(@NotNull float[] fArr, @NotNull float[] other) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(fArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(Float.valueOf(fArr[i11]), Float.valueOf(other[i11])));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: va */
    public static final List<Long> m142256va(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (long j11 : jArr) {
            if (predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                arrayList.add(Long.valueOf(j11));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: vb */
    public static final <C extends Collection<? super Boolean>> C m142257vb(@NotNull boolean[] zArr, @NotNull C destination, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (boolean z11 : zArr) {
            if (predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                destination.add(Boolean.valueOf(z11));
            }
        }
        return destination;
    }

    @Nullable
    /* renamed from: vc */
    public static final Long m142258vc(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (long j11 : jArr) {
            if (predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                return Long.valueOf(j11);
            }
        }
        return null;
    }

    /* renamed from: vd */
    public static final <R> R m142259vd(@NotNull short[] sArr, R r11, @NotNull InterfaceC39214p<? super R, ? super Short, ? extends R> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (short s11 : sArr) {
            r11 = operation.invoke(r11, Short.valueOf(s11));
        }
        return r11;
    }

    @NotNull
    /* renamed from: ve */
    public static C41568l m142260ve(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return new C41568l(0, m140881Ee(jArr));
    }

    @NotNull
    /* renamed from: vf */
    public static final <K, M extends Map<? super K, List<Character>>> M m142261vf(@NotNull char[] cArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (char c11 : cArr) {
            K kInvoke = keySelector.invoke(Character.valueOf(c11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Character.valueOf(c11));
        }
        return destination;
    }

    @NotNull
    /* renamed from: vg */
    public static final Set<Boolean> m142262vg(@NotNull boolean[] zArr, @NotNull Iterable<Boolean> other) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(other, "other");
        Set<Boolean> setM142089pz = m142089pz(zArr);
        C35396m0.m142723T0(setM142089pz, other);
        return setM142089pz;
    }

    /* renamed from: vh */
    public static /* synthetic */ String m142263vh(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i12 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i12 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        if ((i12 & 16) != 0) {
            charSequence4 = C35212b.f133044f;
        }
        if ((i12 & 32) != 0) {
            interfaceC39210l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC39210l interfaceC39210l2 = interfaceC39210l;
        return m141975mh(objArr, charSequence, charSequence2, charSequence3, i11, charSequence5, interfaceC39210l2);
    }

    @NotNull
    /* renamed from: vi */
    public static final <R> List<R> m142264vi(@NotNull int[] iArr, @NotNull InterfaceC39210l<? super Integer, ? extends R> transform) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i11 : iArr) {
            arrayList.add(transform.invoke(Integer.valueOf(i11)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxByOrThrow")
    /* renamed from: vj */
    public static final <R extends Comparable<? super R>> short m142265vj(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        short s11 = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        if (iM140945Ge != 0) {
            R rInvoke = selector.invoke(Short.valueOf(s11));
            int i11 = 1;
            if (1 <= iM140945Ge) {
                while (true) {
                    short s12 = sArr[i11];
                    R rInvoke2 = selector.invoke(Short.valueOf(s12));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        s11 = s12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140945Ge) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: vk */
    public static final Float m142266vk(long[] jArr, InterfaceC39210l<? super Long, Float> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Long.valueOf(jArr[0])).floatValue();
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Long.valueOf(jArr[i11])).floatValue());
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow")
    /* renamed from: vl */
    public static final char m142267vl(@NotNull char[] cArr, @NotNull Comparator<? super Character> comparator) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        char c11 = cArr[0];
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                char c12 = cArr[i11];
                if (comparator.compare(Character.valueOf(c11), Character.valueOf(c12)) < 0) {
                    c11 = c12;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return c11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: vm */
    public static final <R extends Comparable<? super R>> R m142268vm(boolean[] zArr, InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Boolean.valueOf(zArr[0]));
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                R rInvoke2 = selector.invoke(Boolean.valueOf(zArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: vn */
    public static final Float m142269vn(@NotNull Float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0].floatValue();
        int iM140913Fe = m140913Fe(fArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, fArr[i11].floatValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: vo */
    public static final char[] m142270vo(char[] cArr, InterfaceC39210l<? super Character, C35487h2> action) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (char c11 : cArr) {
            action.invoke(Character.valueOf(c11));
        }
        return cArr;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: vp */
    public static final Float m142271vp(float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return m142303wp(fArr, Random.Default);
    }

    /* renamed from: vq */
    public static final <S, T extends S> S m142272vq(@NotNull T[] tArr, @NotNull InterfaceC39214p<? super T, ? super S, ? extends S> operation) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140913Fe = m140913Fe(tArr);
        if (iM140913Fe < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        S sInvoke = (S) tArr[iM140913Fe];
        for (int i11 = iM140913Fe - 1; i11 >= 0; i11--) {
            sInvoke = operation.invoke((Object) tArr[i11], sInvoke);
        }
        return sInvoke;
    }

    @NotNull
    /* renamed from: vr */
    public static final List<Float> m142273vr(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        if (fArr.length == 0) {
            return C35381h0.m142535J();
        }
        List<Float> listM141644bz = m141644bz(fArr);
        C35402o0.m142811t1(listM141644bz);
        return listM141644bz;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: vs */
    public static final <R> List<R> m142274vs(char[] cArr, R r11, InterfaceC39214p<? super R, ? super Character, ? extends R> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (cArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(cArr.length + 1);
        arrayList.add(r11);
        for (char c11 : cArr) {
            r11 = operation.invoke(r11, Character.valueOf(c11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    /* renamed from: vt */
    public static final boolean m142275vt(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        int length = zArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return zArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @NotNull
    /* renamed from: vu */
    public static short[] m142276vu(@NotNull short[] sArr, @NotNull Collection<Integer> indices) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        short[] sArr2 = new short[indices.size()];
        Iterator<Integer> it = indices.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            sArr2[i11] = sArr[it.next().intValue()];
            i11++;
        }
        return sArr2;
    }

    @NotNull
    /* renamed from: vv */
    public static final <R extends Comparable<? super R>> List<Long> m142277vv(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends R> selector) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141444Vv(jArr, new C3132g.a(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: vw */
    public static final int m142278vw(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Integer> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (short s11 : sArr) {
            iIntValue += selector.invoke(Short.valueOf(s11)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35063f
    /* renamed from: vx */
    public static final int m142279vx(boolean[] zArr, InterfaceC39210l<? super Boolean, C36649t1> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        for (boolean z11 : zArr) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(Boolean.valueOf(z11)).m149692q0());
        }
        return iM149667j;
    }

    @NotNull
    /* renamed from: vy */
    public static final <C extends Collection<? super Double>> C m142280vy(@NotNull double[] dArr, @NotNull C destination) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (double d11 : dArr) {
            destination.add(Double.valueOf(d11));
        }
        return destination;
    }

    @NotNull
    /* renamed from: vz */
    public static final Set<Long> m142281vz(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        int length = jArr.length;
        return length != 0 ? length != 1 ? (Set) m142376yy(jArr, new LinkedHashSet(C35388j1.m142584j(jArr.length))) : C35421u1.m143431f(Long.valueOf(jArr[0])) : C35424v1.m143436k();
    }

    /* renamed from: w5 */
    public static boolean m142282w5(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return !(jArr.length == 0);
    }

    @NotNull
    /* renamed from: w6 */
    public static final <K, V> Map<K, V> m142283w6(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Boolean, ? extends V> valueTransform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(zArr.length), 16));
        for (boolean z11 : zArr) {
            linkedHashMap.put(keySelector.invoke(Boolean.valueOf(z11)), valueTransform.invoke(Boolean.valueOf(z11)));
        }
        return linkedHashMap;
    }

    @InterfaceC38925j(name = "averageOfByte")
    /* renamed from: w7 */
    public static final double m142284w7(@NotNull Byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        double dByteValue = 0.0d;
        int i11 = 0;
        for (Byte b11 : bArr) {
            dByteValue += b11.byteValue();
            i11++;
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dByteValue / i11;
    }

    /* renamed from: w8 */
    public static boolean m142285w8(@NotNull char[] cArr, char c11) {
        C35645f0.m144276p(cArr, "<this>");
        return m141170Nf(cArr, c11) >= 0;
    }

    @NotNull
    /* renamed from: w9 */
    public static final List<Boolean> m142286w9(@NotNull boolean[] zArr, int i11) {
        C35645f0.m144276p(zArr, "<this>");
        if (i11 >= 0) {
            return m141479Wx(zArr, C41577u.m168385u(zArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: wA */
    public static final <V> List<V> m142287wA(@NotNull float[] fArr, @NotNull float[] other, @NotNull InterfaceC39214p<? super Float, ? super Float, ? extends V> transform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(fArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Float.valueOf(fArr[i11]), Float.valueOf(other[i11])));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: wa */
    public static final <T> List<T> m142288wa(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t11 : tArr) {
            if (predicate.invoke(t11).booleanValue()) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: wb */
    public static final Boolean m142289wb(boolean[] zArr, InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (boolean z11 : zArr) {
            if (predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                return Boolean.valueOf(z11);
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: wc */
    public static <T> T m142290wc(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    /* renamed from: wd */
    public static final <R> R m142291wd(@NotNull boolean[] zArr, R r11, @NotNull InterfaceC39214p<? super R, ? super Boolean, ? extends R> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (boolean z11 : zArr) {
            r11 = operation.invoke(r11, Boolean.valueOf(z11));
        }
        return r11;
    }

    @NotNull
    /* renamed from: we */
    public static final <T> C41568l m142292we(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return new C41568l(0, m140913Fe(tArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: wf */
    public static final <K, V, M extends Map<? super K, List<V>>> M m142293wf(@NotNull char[] cArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Character, ? extends V> valueTransform) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (char c11 : cArr) {
            K kInvoke = keySelector.invoke(Character.valueOf(c11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(Character.valueOf(c11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: wg */
    public static final boolean m142294wg(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return bArr.length == 0;
    }

    /* renamed from: wh */
    public static /* synthetic */ String m142295wh(short[] sArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i12 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i12 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        if ((i12 & 16) != 0) {
            charSequence4 = C35212b.f133044f;
        }
        if ((i12 & 32) != 0) {
            interfaceC39210l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC39210l interfaceC39210l2 = interfaceC39210l;
        return m142007nh(sArr, charSequence, charSequence2, charSequence3, i11, charSequence5, interfaceC39210l2);
    }

    @NotNull
    /* renamed from: wi */
    public static final <R> List<R> m142296wi(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, ? extends R> transform) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j11 : jArr) {
            arrayList.add(transform.invoke(Long.valueOf(j11)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxByOrThrow")
    /* renamed from: wj */
    public static final <R extends Comparable<? super R>> boolean m142297wj(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        boolean z11 = zArr[0];
        int iM140977He = m140977He(zArr);
        if (iM140977He != 0) {
            R rInvoke = selector.invoke(Boolean.valueOf(z11));
            int i11 = 1;
            if (1 <= iM140977He) {
                while (true) {
                    boolean z12 = zArr[i11];
                    R rInvoke2 = selector.invoke(Boolean.valueOf(z12));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        z11 = z12;
                        rInvoke = rInvoke2;
                    }
                    if (i11 == iM140977He) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return z11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: wk */
    public static final <T> Float m142298wk(T[] tArr, InterfaceC39210l<? super T, Float> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(tArr[0]).floatValue();
        int iM140913Fe = m140913Fe(tArr);
        int i11 = 1;
        if (1 <= iM140913Fe) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(tArr[i11]).floatValue());
                if (i11 == iM140913Fe) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow")
    /* renamed from: wl */
    public static final double m142299wl(@NotNull double[] dArr, @NotNull Comparator<? super Double> comparator) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double d11 = dArr[0];
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                double d12 = dArr[i11];
                if (comparator.compare(Double.valueOf(d11), Double.valueOf(d12)) < 0) {
                    d11 = d12;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return d11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: wm */
    public static final <R extends Comparable<? super R>> R m142300wm(byte[] bArr, InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Byte.valueOf(bArr[0]));
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                R rInvoke2 = selector.invoke(Byte.valueOf(bArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: wn */
    public static final Integer m142301wn(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i11 = iArr[0];
        int iM140849De = m140849De(iArr);
        int i12 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int i13 = iArr[i12];
                if (i11 > i13) {
                    i11 = i13;
                }
                if (i12 == iM140849De) {
                    break;
                }
                i12++;
            }
        }
        return Integer.valueOf(i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: wo */
    public static final double[] m142302wo(double[] dArr, InterfaceC39210l<? super Double, C35487h2> action) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (double d11 : dArr) {
            action.invoke(Double.valueOf(d11));
        }
        return dArr;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: wp */
    public static final Float m142303wp(@NotNull float[] fArr, @NotNull Random random) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[random.nextInt(fArr.length)]);
    }

    /* renamed from: wq */
    public static final short m142304wq(@NotNull short[] sArr, @NotNull InterfaceC39214p<? super Short, ? super Short, Short> operation) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140945Ge = m140945Ge(sArr);
        if (iM140945Ge < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sShortValue = sArr[iM140945Ge];
        for (int i11 = iM140945Ge - 1; i11 >= 0; i11--) {
            sShortValue = operation.invoke(Short.valueOf(sArr[i11]), Short.valueOf(sShortValue)).shortValue();
        }
        return sShortValue;
    }

    @NotNull
    /* renamed from: wr */
    public static final List<Integer> m142305wr(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        if (iArr.length == 0) {
            return C35381h0.m142535J();
        }
        List<Integer> listM141676cz = m141676cz(iArr);
        C35402o0.m142811t1(listM141676cz);
        return listM141676cz;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: ws */
    public static final <R> List<R> m142306ws(double[] dArr, R r11, InterfaceC39214p<? super R, ? super Double, ? extends R> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (dArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(dArr.length + 1);
        arrayList.add(r11);
        for (double d11 : dArr) {
            r11 = operation.invoke(r11, Double.valueOf(d11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    /* renamed from: wt */
    public static final boolean m142307wt(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Boolean boolValueOf = null;
        boolean z11 = false;
        for (boolean z12 : zArr) {
            if (predicate.invoke(Boolean.valueOf(z12)).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                boolValueOf = Boolean.valueOf(z12);
                z11 = true;
            }
        }
        if (!z11) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C35645f0.m144274n(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
        return boolValueOf.booleanValue();
    }

    @NotNull
    /* renamed from: wu */
    public static short[] m142308wu(@NotNull short[] sArr, @NotNull C41568l indices) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? new short[0] : C35407q.m143038m1(sArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
    }

    @NotNull
    /* renamed from: wv */
    public static final <T, R extends Comparable<? super R>> List<T> m142309wv(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141477Wv(tArr, new C3132g.a(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: ww */
    public static final int m142310ww(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Integer> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (boolean z11 : zArr) {
            iIntValue += selector.invoke(Boolean.valueOf(z11)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: wx */
    public static final long m142311wx(byte[] bArr, InterfaceC39210l<? super Byte, C36760x1> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        for (byte b11 : bArr) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(Byte.valueOf(b11)).m150980q0());
        }
        return jM150955j;
    }

    @NotNull
    /* renamed from: wy */
    public static final <C extends Collection<? super Float>> C m142312wy(@NotNull float[] fArr, @NotNull C destination) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (float f11 : fArr) {
            destination.add(Float.valueOf(f11));
        }
        return destination;
    }

    @NotNull
    /* renamed from: wz */
    public static <T> Set<T> m142313wz(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        int length = tArr.length;
        return length != 0 ? length != 1 ? (Set) m142408zy(tArr, new LinkedHashSet(C35388j1.m142584j(tArr.length))) : C35421u1.m143431f(tArr[0]) : C35424v1.m143436k();
    }

    /* renamed from: x5 */
    public static final boolean m142314x5(@NotNull long[] jArr, @NotNull InterfaceC39210l<? super Long, Boolean> predicate) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (long j11 : jArr) {
            if (predicate.invoke(Long.valueOf(j11)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: x6 */
    public static final <K, M extends Map<? super K, ? super Byte>> M m142315x6(@NotNull byte[] bArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Byte, ? extends K> keySelector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (byte b11 : bArr) {
            destination.put(keySelector.invoke(Byte.valueOf(b11)), Byte.valueOf(b11));
        }
        return destination;
    }

    @InterfaceC38925j(name = "averageOfDouble")
    /* renamed from: x7 */
    public static final double m142316x7(@NotNull Double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        double dDoubleValue = 0.0d;
        int i11 = 0;
        for (Double d11 : dArr) {
            dDoubleValue += d11.doubleValue();
            i11++;
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dDoubleValue / i11;
    }

    @InterfaceC35700o(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'any { it == element }' instead to continue using this behavior, or '.asList().contains(element: T)' to get the same search behavior as in a list.", replaceWith = @InterfaceC36765z0(expression = "any { it == element }", imports = {}))
    @InterfaceC35703p(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    /* renamed from: x8 */
    public static final /* synthetic */ boolean m142317x8(double[] dArr, double d11) {
        C35645f0.m144276p(dArr, "<this>");
        for (double d12 : dArr) {
            if (d12 == d11) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: x9 */
    public static final List<Byte> m142318x9(@NotNull byte[] bArr, int i11) {
        C35645f0.m144276p(bArr, "<this>");
        if (i11 >= 0) {
            return m140932Fx(bArr, C41577u.m168385u(bArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: xA */
    public static final <R> List<Pair<Float, R>> m142319xA(@NotNull float[] fArr, @NotNull R[] other) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(fArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            float f11 = fArr[i11];
            arrayList.add(C35632j1.m144207a(Float.valueOf(f11), other[i11]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: xa */
    public static final List<Short> m142320xa(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (short s11 : sArr) {
            if (predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                arrayList.add(Short.valueOf(s11));
            }
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: xb */
    public static final Byte m142321xb(byte[] bArr, InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (byte b11 : bArr) {
            if (predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                return Byte.valueOf(b11);
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: xc */
    public static final <T> T m142322xc(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : tArr) {
            if (predicate.invoke(t11).booleanValue()) {
                return t11;
            }
        }
        return null;
    }

    /* renamed from: xd */
    public static final <R> R m142323xd(@NotNull byte[] bArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super Byte, ? extends R> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, Byte.valueOf(bArr[i11]));
            i11++;
            i12++;
        }
        return r11;
    }

    @NotNull
    /* renamed from: xe */
    public static C41568l m142324xe(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return new C41568l(0, m140945Ge(sArr));
    }

    @NotNull
    /* renamed from: xf */
    public static final <K, M extends Map<? super K, List<Double>>> M m142325xf(@NotNull double[] dArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Double, ? extends K> keySelector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (double d11 : dArr) {
            K kInvoke = keySelector.invoke(Double.valueOf(d11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Double.valueOf(d11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: xg */
    public static final boolean m142326xg(char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return cArr.length == 0;
    }

    /* renamed from: xh */
    public static /* synthetic */ String m142327xh(boolean[] zArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i11, CharSequence charSequence4, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i12 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i12 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        if ((i12 & 16) != 0) {
            charSequence4 = C35212b.f133044f;
        }
        if ((i12 & 32) != 0) {
            interfaceC39210l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC39210l interfaceC39210l2 = interfaceC39210l;
        return m142039oh(zArr, charSequence, charSequence2, charSequence3, i11, charSequence5, interfaceC39210l2);
    }

    @NotNull
    /* renamed from: xi */
    public static <T, R> List<R> m142328xi(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(tArr.length);
        for (T t11 : tArr) {
            arrayList.add(transform.invoke(t11));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: xj */
    public static final double m142329xj(byte[] bArr, InterfaceC39210l<? super Byte, Double> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Byte.valueOf(bArr[0])).doubleValue();
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Byte.valueOf(bArr[i11])).doubleValue());
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: xk */
    public static final Float m142330xk(short[] sArr, InterfaceC39210l<? super Short, Float> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Short.valueOf(sArr[0])).floatValue();
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Short.valueOf(sArr[i11])).floatValue());
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow")
    /* renamed from: xl */
    public static final float m142331xl(@NotNull float[] fArr, @NotNull Comparator<? super Float> comparator) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float f11 = fArr[0];
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                float f12 = fArr[i11];
                if (comparator.compare(Float.valueOf(f11), Float.valueOf(f12)) < 0) {
                    f11 = f12;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return f11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: xm */
    public static final <R extends Comparable<? super R>> R m142332xm(char[] cArr, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Character.valueOf(cArr[0]));
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                R rInvoke2 = selector.invoke(Character.valueOf(cArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: xn */
    public static final Long m142333xn(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length == 0) {
            return null;
        }
        long j11 = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long j12 = jArr[i11];
                if (j11 > j12) {
                    j11 = j12;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return Long.valueOf(j11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: xo */
    public static final float[] m142334xo(float[] fArr, InterfaceC39210l<? super Float, C35487h2> action) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (float f11 : fArr) {
            action.invoke(Float.valueOf(f11));
        }
        return fArr;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: xp */
    public static final Integer m142335xp(int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return m142367yp(iArr, Random.Default);
    }

    /* renamed from: xq */
    public static final boolean m142336xq(@NotNull boolean[] zArr, @NotNull InterfaceC39214p<? super Boolean, ? super Boolean, Boolean> operation) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140977He = m140977He(zArr);
        if (iM140977He < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        boolean zBooleanValue = zArr[iM140977He];
        for (int i11 = iM140977He - 1; i11 >= 0; i11--) {
            zBooleanValue = operation.invoke(Boolean.valueOf(zArr[i11]), Boolean.valueOf(zBooleanValue)).booleanValue();
        }
        return zBooleanValue;
    }

    @NotNull
    /* renamed from: xr */
    public static final List<Long> m142337xr(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        if (jArr.length == 0) {
            return C35381h0.m142535J();
        }
        List<Long> listM141707dz = m141707dz(jArr);
        C35402o0.m142811t1(listM141707dz);
        return listM141707dz;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: xs */
    public static final <R> List<R> m142338xs(float[] fArr, R r11, InterfaceC39214p<? super R, ? super Float, ? extends R> operation) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (fArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(fArr.length + 1);
        arrayList.add(r11);
        for (float f11 : fArr) {
            r11 = operation.invoke(r11, Float.valueOf(f11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: xt */
    public static final Boolean m142339xt(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        if (zArr.length == 1) {
            return Boolean.valueOf(zArr[0]);
        }
        return null;
    }

    @NotNull
    /* renamed from: xu */
    public static final boolean[] m142340xu(@NotNull boolean[] zArr, @NotNull Collection<Integer> indices) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        boolean[] zArr2 = new boolean[indices.size()];
        Iterator<Integer> it = indices.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            zArr2[i11] = zArr[it.next().intValue()];
            i11++;
        }
        return zArr2;
    }

    @NotNull
    /* renamed from: xv */
    public static final <R extends Comparable<? super R>> List<Short> m142341xv(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends R> selector) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141510Xv(sArr, new C3132g.a(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: xw */
    public static final double m142342xw(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Double> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (byte b11 : bArr) {
            dDoubleValue += selector.invoke(Byte.valueOf(b11)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: xx */
    public static final long m142343xx(char[] cArr, InterfaceC39210l<? super Character, C36760x1> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        for (char c11 : cArr) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(Character.valueOf(c11)).m150980q0());
        }
        return jM150955j;
    }

    @NotNull
    /* renamed from: xy */
    public static final <C extends Collection<? super Integer>> C m142344xy(@NotNull int[] iArr, @NotNull C destination) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (int i11 : iArr) {
            destination.add(Integer.valueOf(i11));
        }
        return destination;
    }

    @NotNull
    /* renamed from: xz */
    public static final Set<Short> m142345xz(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        int length = sArr.length;
        return length != 0 ? length != 1 ? (Set) m140773Ay(sArr, new LinkedHashSet(C35388j1.m142584j(sArr.length))) : C35421u1.m143431f(Short.valueOf(sArr[0])) : C35424v1.m143436k();
    }

    /* renamed from: y5 */
    public static final <T> boolean m142346y5(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return !(tArr.length == 0);
    }

    @NotNull
    /* renamed from: y6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m142347y6(@NotNull byte[] bArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Byte, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Byte, ? extends V> valueTransform) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (byte b11 : bArr) {
            destination.put(keySelector.invoke(Byte.valueOf(b11)), valueTransform.invoke(Byte.valueOf(b11)));
        }
        return destination;
    }

    @InterfaceC38925j(name = "averageOfFloat")
    /* renamed from: y7 */
    public static final double m142348y7(@NotNull Float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        double dFloatValue = 0.0d;
        int i11 = 0;
        for (Float f11 : fArr) {
            dFloatValue += f11.floatValue();
            i11++;
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dFloatValue / i11;
    }

    @InterfaceC35700o(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'any { it == element }' instead to continue using this behavior, or '.asList().contains(element: T)' to get the same search behavior as in a list.", replaceWith = @InterfaceC36765z0(expression = "any { it == element }", imports = {}))
    @InterfaceC35703p(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    /* renamed from: y8 */
    public static final /* synthetic */ boolean m142349y8(float[] fArr, float f11) {
        C35645f0.m144276p(fArr, "<this>");
        for (float f12 : fArr) {
            if (f12 == f11) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: y9 */
    public static final List<Character> m142350y9(@NotNull char[] cArr, int i11) {
        C35645f0.m144276p(cArr, "<this>");
        if (i11 >= 0) {
            return m140964Gx(cArr, C41577u.m168385u(cArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: yA */
    public static final <R, V> List<V> m142351yA(@NotNull float[] fArr, @NotNull R[] other, @NotNull InterfaceC39214p<? super Float, ? super R, ? extends V> transform) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(fArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Float.valueOf(fArr[i11]), other[i11]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: ya */
    public static final List<Boolean> m142352ya(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (boolean z11 : zArr) {
            if (predicate.invoke(Boolean.valueOf(z11)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z11));
            }
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: yb */
    public static final Character m142353yb(char[] cArr, InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (char c11 : cArr) {
            if (predicate.invoke(Character.valueOf(c11)).booleanValue()) {
                return Character.valueOf(c11);
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: yc */
    public static final Short m142354yc(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length == 0) {
            return null;
        }
        return Short.valueOf(sArr[0]);
    }

    /* renamed from: yd */
    public static final <R> R m142355yd(@NotNull char[] cArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super Character, ? extends R> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int length = cArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, Character.valueOf(cArr[i11]));
            i11++;
            i12++;
        }
        return r11;
    }

    @NotNull
    /* renamed from: ye */
    public static final C41568l m142356ye(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return new C41568l(0, m140977He(zArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: yf */
    public static final <K, V, M extends Map<? super K, List<V>>> M m142357yf(@NotNull double[] dArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Double, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Double, ? extends V> valueTransform) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (double d11 : dArr) {
            K kInvoke = keySelector.invoke(Double.valueOf(d11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(Double.valueOf(d11)));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: yg */
    public static final boolean m142358yg(double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return dArr.length == 0;
    }

    /* renamed from: yh */
    public static byte m142359yh(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length != 0) {
            return bArr[m142388ze(bArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @NotNull
    /* renamed from: yi */
    public static final <R> List<R> m142360yi(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, ? extends R> transform) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s11 : sArr) {
            arrayList.add(transform.invoke(Short.valueOf(s11)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: yj */
    public static final double m142361yj(char[] cArr, InterfaceC39210l<? super Character, Double> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Character.valueOf(cArr[0])).doubleValue();
        int iM140753Ae = m140753Ae(cArr);
        int i11 = 1;
        if (1 <= iM140753Ae) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Character.valueOf(cArr[i11])).doubleValue());
                if (i11 == iM140753Ae) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: yk */
    public static final Float m142362yk(boolean[] zArr, InterfaceC39210l<? super Boolean, Float> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (zArr.length == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Boolean.valueOf(zArr[0])).floatValue();
        int iM140977He = m140977He(zArr);
        int i11 = 1;
        if (1 <= iM140977He) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Boolean.valueOf(zArr[i11])).floatValue());
                if (i11 == iM140977He) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow")
    /* renamed from: yl */
    public static final int m142363yl(@NotNull int[] iArr, @NotNull Comparator<? super Integer> comparator) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i11 = iArr[0];
        int iM140849De = m140849De(iArr);
        int i12 = 1;
        if (1 <= iM140849De) {
            while (true) {
                int i13 = iArr[i12];
                if (comparator.compare(Integer.valueOf(i11), Integer.valueOf(i13)) < 0) {
                    i11 = i13;
                }
                if (i12 == iM140849De) {
                    break;
                }
                i12++;
            }
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: ym */
    public static final <R extends Comparable<? super R>> R m142364ym(double[] dArr, InterfaceC39210l<? super Double, ? extends R> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Double.valueOf(dArr[0]));
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                R rInvoke2 = selector.invoke(Double.valueOf(dArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: yn */
    public static final Short m142365yn(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length == 0) {
            return null;
        }
        short s11 = sArr[0];
        int iM140945Ge = m140945Ge(sArr);
        int i11 = 1;
        if (1 <= iM140945Ge) {
            while (true) {
                short s12 = sArr[i11];
                if (s11 > s12) {
                    s11 = s12;
                }
                if (i11 == iM140945Ge) {
                    break;
                }
                i11++;
            }
        }
        return Short.valueOf(s11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: yo */
    public static final int[] m142366yo(int[] iArr, InterfaceC39210l<? super Integer, C35487h2> action) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (int i11 : iArr) {
            action.invoke(Integer.valueOf(i11));
        }
        return iArr;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: yp */
    public static final Integer m142367yp(@NotNull int[] iArr, @NotNull Random random) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(random, "random");
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[random.nextInt(iArr.length)]);
    }

    /* renamed from: yq */
    public static final byte m142368yq(@NotNull byte[] bArr, @NotNull InterfaceC39215q<? super Integer, ? super Byte, ? super Byte, Byte> operation) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM142388ze = m142388ze(bArr);
        if (iM142388ze < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bByteValue = bArr[iM142388ze];
        for (int i11 = iM142388ze - 1; i11 >= 0; i11--) {
            bByteValue = operation.invoke(Integer.valueOf(i11), Byte.valueOf(bArr[i11]), Byte.valueOf(bByteValue)).byteValue();
        }
        return bByteValue;
    }

    @NotNull
    /* renamed from: yr */
    public static final <T> List<T> m142369yr(@NotNull T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        if (tArr.length == 0) {
            return C35381h0.m142535J();
        }
        List<T> listM141739ez = m141739ez(tArr);
        C35402o0.m142811t1(listM141739ez);
        return listM141739ez;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: ys */
    public static final <R> List<R> m142370ys(int[] iArr, R r11, InterfaceC39214p<? super R, ? super Integer, ? extends R> operation) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (iArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(iArr.length + 1);
        arrayList.add(r11);
        for (int i11 : iArr) {
            r11 = operation.invoke(r11, Integer.valueOf(i11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: yt */
    public static final Boolean m142371yt(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, Boolean> predicate) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Boolean boolValueOf = null;
        boolean z11 = false;
        for (boolean z12 : zArr) {
            if (predicate.invoke(Boolean.valueOf(z12)).booleanValue()) {
                if (z11) {
                    return null;
                }
                boolValueOf = Boolean.valueOf(z12);
                z11 = true;
            }
        }
        if (z11) {
            return boolValueOf;
        }
        return null;
    }

    @NotNull
    /* renamed from: yu */
    public static final boolean[] m142372yu(@NotNull boolean[] zArr, @NotNull C41568l indices) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? new boolean[0] : C35407q.m143044n1(zArr, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
    }

    @NotNull
    /* renamed from: yv */
    public static final <R extends Comparable<? super R>> List<Boolean> m142373yv(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends R> selector) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141543Yv(zArr, new C3132g.a(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: yw */
    public static final double m142374yw(@NotNull char[] cArr, @NotNull InterfaceC39210l<? super Character, Double> selector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (char c11 : cArr) {
            dDoubleValue += selector.invoke(Character.valueOf(c11)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: yx */
    public static final long m142375yx(double[] dArr, InterfaceC39210l<? super Double, C36760x1> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        for (double d11 : dArr) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(Double.valueOf(d11)).m150980q0());
        }
        return jM150955j;
    }

    @NotNull
    /* renamed from: yy */
    public static final <C extends Collection<? super Long>> C m142376yy(@NotNull long[] jArr, @NotNull C destination) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (long j11 : jArr) {
            destination.add(Long.valueOf(j11));
        }
        return destination;
    }

    @NotNull
    /* renamed from: yz */
    public static final Set<Boolean> m142377yz(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        int length = zArr.length;
        return length != 0 ? length != 1 ? (Set) m140805By(zArr, new LinkedHashSet(C35388j1.m142584j(zArr.length))) : C35421u1.m143431f(Boolean.valueOf(zArr[0])) : C35424v1.m143436k();
    }

    /* renamed from: z5 */
    public static final <T> boolean m142378z5(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (T t11 : tArr) {
            if (predicate.invoke(t11).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: z6 */
    public static final <K, M extends Map<? super K, ? super Character>> M m142379z6(@NotNull char[] cArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (char c11 : cArr) {
            destination.put(keySelector.invoke(Character.valueOf(c11)), Character.valueOf(c11));
        }
        return destination;
    }

    @InterfaceC38925j(name = "averageOfInt")
    /* renamed from: z7 */
    public static final double m142380z7(@NotNull Integer[] numArr) {
        C35645f0.m144276p(numArr, "<this>");
        double dIntValue = 0.0d;
        int i11 = 0;
        for (Integer num : numArr) {
            dIntValue += num.intValue();
            i11++;
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dIntValue / i11;
    }

    /* renamed from: z8 */
    public static boolean m142381z8(@NotNull int[] iArr, int i11) {
        C35645f0.m144276p(iArr, "<this>");
        return m141266Qf(iArr, i11) >= 0;
    }

    @NotNull
    /* renamed from: z9 */
    public static final List<Double> m142382z9(@NotNull double[] dArr, int i11) {
        C35645f0.m144276p(dArr, "<this>");
        if (i11 >= 0) {
            return m140996Hx(dArr, C41577u.m168385u(dArr.length - i11, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: zA */
    public static final <R> List<Pair<Integer, R>> m142383zA(@NotNull int[] iArr, @NotNull Iterable<? extends R> other) {
        C35645f0.m144276p(iArr, "<this>");
        C35645f0.m144276p(other, "other");
        int length = iArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C35384i0.m142570d0(other, 10), length));
        int i11 = 0;
        for (R r11 : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(C35632j1.m144207a(Integer.valueOf(iArr[i11]), r11));
            i11++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: za */
    public static final List<Byte> m142384za(@NotNull byte[] bArr, @NotNull InterfaceC39214p<? super Integer, ? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            byte b11 = bArr[i11];
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Byte.valueOf(b11)).booleanValue()) {
                arrayList.add(Byte.valueOf(b11));
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: zb */
    public static final Double m142385zb(double[] dArr, InterfaceC39210l<? super Double, Boolean> predicate) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (double d11 : dArr) {
            if (predicate.invoke(Double.valueOf(d11)).booleanValue()) {
                return Double.valueOf(d11);
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: zc */
    public static final Short m142386zc(@NotNull short[] sArr, @NotNull InterfaceC39210l<? super Short, Boolean> predicate) {
        C35645f0.m144276p(sArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (short s11 : sArr) {
            if (predicate.invoke(Short.valueOf(s11)).booleanValue()) {
                return Short.valueOf(s11);
            }
        }
        return null;
    }

    /* renamed from: zd */
    public static final <R> R m142387zd(@NotNull double[] dArr, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super Double, ? extends R> operation) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int length = dArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, Double.valueOf(dArr[i11]));
            i11++;
            i12++;
        }
        return r11;
    }

    /* renamed from: ze */
    public static int m142388ze(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return bArr.length - 1;
    }

    @NotNull
    /* renamed from: zf */
    public static final <K, M extends Map<? super K, List<Float>>> M m142389zf(@NotNull float[] fArr, @NotNull M destination, @NotNull InterfaceC39210l<? super Float, ? extends K> keySelector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (float f11 : fArr) {
            K kInvoke = keySelector.invoke(Float.valueOf(f11));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Float.valueOf(f11));
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: zg */
    public static final boolean m142390zg(float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return fArr.length == 0;
    }

    /* renamed from: zh */
    public static final byte m142391zh(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, Boolean> predicate) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                byte b11 = bArr[length];
                if (!predicate.invoke(Byte.valueOf(b11)).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    length = i11;
                } else {
                    return b11;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @NotNull
    /* renamed from: zi */
    public static final <R> List<R> m142392zi(@NotNull boolean[] zArr, @NotNull InterfaceC39210l<? super Boolean, ? extends R> transform) {
        C35645f0.m144276p(zArr, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z11 : zArr) {
            arrayList.add(transform.invoke(Boolean.valueOf(z11)));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: zj */
    public static final double m142393zj(double[] dArr, InterfaceC39210l<? super Double, Double> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Double.valueOf(dArr[0])).doubleValue();
        int iM140785Be = m140785Be(dArr);
        int i11 = 1;
        if (1 <= iM140785Be) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Double.valueOf(dArr[i11])).doubleValue());
                if (i11 == iM140785Be) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: zk */
    public static final <R> R m142394zk(byte[] bArr, Comparator<? super R> comparator, InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Byte.valueOf(bArr[0]));
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                Object obj2 = (R) selector.invoke(Byte.valueOf(bArr[i11]));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow")
    /* renamed from: zl */
    public static final long m142395zl(@NotNull long[] jArr, @NotNull Comparator<? super Long> comparator) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        long j11 = jArr[0];
        int iM140881Ee = m140881Ee(jArr);
        int i11 = 1;
        if (1 <= iM140881Ee) {
            while (true) {
                long j12 = jArr[i11];
                if (comparator.compare(Long.valueOf(j11), Long.valueOf(j12)) < 0) {
                    j11 = j12;
                }
                if (i11 == iM140881Ee) {
                    break;
                }
                i11++;
            }
        }
        return j11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: zm */
    public static final <R extends Comparable<? super R>> R m142396zm(float[] fArr, InterfaceC39210l<? super Float, ? extends R> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (fArr.length == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Float.valueOf(fArr[0]));
        int iM140817Ce = m140817Ce(fArr);
        int i11 = 1;
        if (1 <= iM140817Ce) {
            while (true) {
                R rInvoke2 = selector.invoke(Float.valueOf(fArr[i11]));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM140817Ce) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: zn */
    public static final byte m142397zn(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        byte b11 = bArr[0];
        int iM142388ze = m142388ze(bArr);
        int i11 = 1;
        if (1 <= iM142388ze) {
            while (true) {
                byte b12 = bArr[i11];
                if (b11 > b12) {
                    b11 = b12;
                }
                if (i11 == iM142388ze) {
                    break;
                }
                i11++;
            }
        }
        return b11;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: zo */
    public static final long[] m142398zo(long[] jArr, InterfaceC39210l<? super Long, C35487h2> action) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(action, "action");
        for (long j11 : jArr) {
            action.invoke(Long.valueOf(j11));
        }
        return jArr;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: zp */
    public static final Long m142399zp(long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return m140764Ap(jArr, Random.Default);
    }

    /* renamed from: zq */
    public static final char m142400zq(@NotNull char[] cArr, @NotNull InterfaceC39215q<? super Integer, ? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(cArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM140753Ae = m140753Ae(cArr);
        if (iM140753Ae < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        char cCharValue = cArr[iM140753Ae];
        for (int i11 = iM140753Ae - 1; i11 >= 0; i11--) {
            cCharValue = operation.invoke(Integer.valueOf(i11), Character.valueOf(cArr[i11]), Character.valueOf(cCharValue)).charValue();
        }
        return cCharValue;
    }

    @NotNull
    /* renamed from: zr */
    public static final List<Short> m142401zr(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        if (sArr.length == 0) {
            return C35381h0.m142535J();
        }
        List<Short> listM141771fz = m141771fz(sArr);
        C35402o0.m142811t1(listM141771fz);
        return listM141771fz;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: zs */
    public static final <R> List<R> m142402zs(long[] jArr, R r11, InterfaceC39214p<? super R, ? super Long, ? extends R> operation) {
        C35645f0.m144276p(jArr, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (jArr.length == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(jArr.length + 1);
        arrayList.add(r11);
        for (long j11 : jArr) {
            r11 = operation.invoke(r11, Long.valueOf(j11));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: zt */
    public static final Byte m142403zt(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        if (bArr.length == 1) {
            return Byte.valueOf(bArr[0]);
        }
        return null;
    }

    /* renamed from: zu */
    public static final <T, R extends Comparable<? super R>> void m142404zu(@NotNull T[] tArr, @NotNull InterfaceC39210l<? super T, ? extends R> selector) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (tArr.length > 1) {
            C35407q.m143016h4(tArr, new C3132g.a(selector));
        }
    }

    @NotNull
    /* renamed from: zv */
    public static final <R extends Comparable<? super R>> List<Byte> m142405zv(@NotNull byte[] bArr, @NotNull InterfaceC39210l<? super Byte, ? extends R> selector) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        return m141282Qv(bArr, new C3132g.c(selector));
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: zw */
    public static final double m142406zw(@NotNull double[] dArr, @NotNull InterfaceC39210l<? super Double, Double> selector) {
        C35645f0.m144276p(dArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (double d11 : dArr) {
            dDoubleValue += selector.invoke(Double.valueOf(d11)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: zx */
    public static final long m142407zx(float[] fArr, InterfaceC39210l<? super Float, C36760x1> selector) {
        C35645f0.m144276p(fArr, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        for (float f11 : fArr) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(Float.valueOf(f11)).m150980q0());
        }
        return jM150955j;
    }

    @NotNull
    /* renamed from: zy */
    public static final <T, C extends Collection<? super T>> C m142408zy(@NotNull T[] tArr, @NotNull C destination) {
        C35645f0.m144276p(tArr, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (T t11 : tArr) {
            destination.add(t11);
        }
        return destination;
    }

    @NotNull
    /* renamed from: zz */
    public static final short[] m142409zz(@NotNull Short[] shArr) {
        C35645f0.m144276p(shArr, "<this>");
        int length = shArr.length;
        short[] sArr = new short[length];
        for (int i11 = 0; i11 < length; i11++) {
            sArr[i11] = shArr[i11].shortValue();
        }
        return sArr;
    }

    /* renamed from: Sz */
    public static final Iterator m141350Sz(Object[] objArr) {
        return C35648h.m144289a(objArr);
    }

    /* renamed from: Tz */
    public static final Iterator m141382Tz(byte[] bArr) {
        return C35650i.m144293b(bArr);
    }

    /* renamed from: Uz */
    public static final Iterator m141415Uz(short[] sArr) {
        return C35650i.m144299h(sArr);
    }

    /* renamed from: Vz */
    public static final Iterator m141448Vz(int[] iArr) {
        return C35650i.m144297f(iArr);
    }

    /* renamed from: Wz */
    public static final Iterator m141481Wz(long[] jArr) {
        return C35650i.m144298g(jArr);
    }

    /* renamed from: Xz */
    public static final Iterator m141514Xz(float[] fArr) {
        return C35650i.m144296e(fArr);
    }

    /* renamed from: Yz */
    public static final Iterator m141547Yz(double[] dArr) {
        return C35650i.m144295d(dArr);
    }

    /* renamed from: Zz */
    public static final Iterator m141580Zz(boolean[] zArr) {
        return C35650i.m144292a(zArr);
    }

    /* renamed from: aA */
    public static final Iterator m141586aA(char[] cArr) {
        return C35650i.m144294c(cArr);
    }
}
