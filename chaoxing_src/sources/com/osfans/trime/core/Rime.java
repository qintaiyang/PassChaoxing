package com.osfans.trime.core;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.input.C7636j;
import com.osfans.trime.core.RimeEvent;
import java.io.BufferedReader;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p1152zc.C41920a;
import p1152zc.C41924e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Rime {
    public static int META_ALT_ON;
    public static int META_CTRL_ON;
    public static int META_META_ON;
    public static int META_RELEASE_ON;
    public static int META_SHIFT_ON;
    public static int META_SYM_ON;
    private static boolean mOnMessage;
    private static RimeSchema mSchema;
    private static List<?> mSchemaList;
    private static Map<String, Object> mSymbols;
    private static final RimeCommit mCommit = new RimeCommit();
    private static final RimeContext mContext = new RimeContext();
    private static final RimeStatus mStatus = new RimeStatus();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RimeCommit {
        int data_size;
        String text;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RimeComposition {
        byte[] bytes;
        int cursor_pos;
        int length;
        String preedit;
        int sel_end;
        int sel_start;

        public int getEnd() {
            if (this.length == 0) {
                return 0;
            }
            return new String(this.bytes, 0, this.sel_end).length();
        }

        public int getStart() {
            if (this.length == 0) {
                return 0;
            }
            return new String(this.bytes, 0, this.sel_start).length();
        }

        public String getText() {
            if (this.length == 0) {
                return "";
            }
            this.bytes = this.preedit.getBytes();
            return this.preedit;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RimeContext {
        String commit_text_preview;
        RimeComposition composition;
        int data_size;
        RimeMenu menu;
        String[] select_labels;

        public CandidateData getCandidates2() {
            CandidateData candidateData = new CandidateData();
            RimeMenu rimeMenu = this.menu;
            if (rimeMenu != null && rimeMenu.num_candidates > 0) {
                candidateData.setPageNo(rimeMenu.page_no);
                candidateData.setPageSize(this.menu.page_size);
                candidateData.setLastPage(this.menu.is_last_page);
                candidateData.setNumCandidates(this.menu.num_candidates);
                RimeMenu rimeMenu2 = this.menu;
                candidateData.setCandidates(rimeMenu2.num_candidates > 0 ? Arrays.asList(rimeMenu2.candidates) : null);
            }
            return candidateData;
        }

        public int size() {
            RimeMenu rimeMenu = this.menu;
            if (rimeMenu == null) {
                return 0;
            }
            return rimeMenu.num_candidates;
        }

        public RimeCandidate[] getCandidates() {
            if (size() == 0) {
                return null;
            }
            return this.menu.candidates;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RimeMenu {
        RimeCandidate[] candidates;
        int highlighted_candidate_index;
        boolean is_last_page;
        int num_candidates;
        int page_no;
        int page_size;
        String select_keys;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RimeSchema {
        private final String kRadioSelected = " ✓";
        Map<String, Object> schema;
        List<Map<String, Object>> switches;
        Map<String, Object> symbolMap;

        public void check() {
            if (this.switches.isEmpty()) {
                return;
            }
            Iterator<Map<String, Object>> it = this.switches.iterator();
            while (it.hasNext()) {
                if (!it.next().containsKey("states")) {
                    it.remove();
                }
            }
        }

        public RimeCandidate[] getCandidates() {
            if (this.switches.isEmpty()) {
                return null;
            }
            RimeCandidate[] rimeCandidateArr = new RimeCandidate[this.switches.size()];
            int i11 = 0;
            for (Map<String, Object> map : this.switches) {
                rimeCandidateArr[i11] = new RimeCandidate();
                List list = (List) map.get("states");
                Integer num = (Integer) map.get("value");
                if (num == null) {
                    num = 0;
                }
                rimeCandidateArr[i11].text = list.get(num.intValue()).toString();
                if (Rime.getAppPrefs().m169507b().m169572z()) {
                    RimeCandidate rimeCandidate = rimeCandidateArr[i11];
                    rimeCandidate.comment = map.containsKey("options") ? "" : "→ " + list.get(1 - num.intValue()).toString();
                } else {
                    rimeCandidateArr[i11].comment = map.containsKey("options") ? "" : list.get(1 - num.intValue()).toString();
                }
                i11++;
            }
            return rimeCandidateArr;
        }

        public void getValue() {
            if (this.switches.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < this.switches.size(); i11++) {
                Map<String, Object> map = this.switches.get(i11);
                if (map.containsKey("options")) {
                    List list = (List) map.get("options");
                    int i12 = 0;
                    while (true) {
                        if (i12 >= list.size()) {
                            break;
                        }
                        if (Rime.get_option((String) list.get(i12))) {
                            map.put("value", Integer.valueOf(i12));
                            break;
                        }
                        i12++;
                    }
                } else {
                    map.put("value", Integer.valueOf(Rime.get_option(map.get("name").toString()) ? 1 : 0));
                }
                this.switches.set(i11, map);
            }
        }

        public void toggleOption(int i11) {
            Integer numValueOf;
            try {
                if (this.switches.isEmpty()) {
                    return;
                }
                Map<String, Object> map = this.switches.get(i11);
                Integer num = (Integer) map.get("value");
                if (num == null) {
                    num = 0;
                }
                if (map.containsKey("options")) {
                    List list = (List) map.get("options");
                    Rime.setOption((String) list.get(num.intValue()), false);
                    int iIntValue = (num.intValue() + 1) % list.size();
                    numValueOf = Integer.valueOf(iIntValue);
                    Rime.setOption((String) list.get(iIntValue), true);
                } else {
                    int iIntValue2 = 1 - num.intValue();
                    Integer numValueOf2 = Integer.valueOf(iIntValue2);
                    Rime.setOption(map.get("name").toString(), iIntValue2 == 1);
                    numValueOf = numValueOf2;
                }
                map.put("value", numValueOf);
                this.switches.set(i11, map);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        public RimeSchema(String str) {
            this.schema = new HashMap();
            this.switches = new ArrayList();
            this.symbolMap = new HashMap();
            Object objSchema_get_value = Rime.schema_get_value(str, "schema");
            if (objSchema_get_value != null && (objSchema_get_value instanceof Map)) {
                this.schema = (Map) objSchema_get_value;
                Object objSchema_get_value2 = Rime.schema_get_value(str, "switches");
                if (objSchema_get_value2 != null && (objSchema_get_value2 instanceof List)) {
                    this.switches = (List) objSchema_get_value2;
                    check();
                    Object objSchema_get_value3 = Rime.schema_get_value(str, "menu");
                    if (objSchema_get_value3 != null && (objSchema_get_value3 instanceof HashMap)) {
                        Object objSchema_get_value4 = Rime.schema_get_value(str, "punctuator/symbols");
                        if (objSchema_get_value4 != null && (objSchema_get_value4 instanceof HashMap)) {
                            this.symbolMap = (Map) objSchema_get_value4;
                        } else {
                            this.symbolMap = new HashMap();
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RimeStatus {
        int data_size;
        boolean is_ascii_mode;
        boolean is_ascii_punct;
        boolean is_composing;
        boolean is_disabled;
        boolean is_full_shape;
        boolean is_simplified;
        boolean is_traditional;
        String schema_id;
        String schema_name;
    }

    public static native void cleanup_all_sessions();

    public static native void cleanup_stale_sessions();

    public static native void clear_composition();

    public static native boolean commit_composition();

    public static native Boolean config_get_bool(String str, String str2);

    public static native Double config_get_double(String str, String str2);

    public static native Integer config_get_int(String str, String str2);

    public static native List config_get_list(String str, String str2);

    @Nullable
    public static native Map<String, Map<String, ?>> config_get_map(String str, String str2);

    public static native String config_get_string(String str, String str2);

    public static native Object config_get_value(String str, String str2);

    public static native int config_list_size(String str, String str2);

    public static native boolean config_set_bool(String str, String str2, boolean z11);

    public static native boolean config_set_double(String str, String str2, double d11);

    public static native boolean config_set_int(String str, String str2, int i11);

    public static native boolean config_set_string(String str, String str2, String str3);

    public static native int create_session();

    public static native boolean customize_bool(String str, String str2, boolean z11);

    public static native boolean customize_double(String str, String str2, double d11);

    public static native boolean customize_int(String str, String str2, int i11);

    public static native boolean customize_string(String str, String str2, String str3);

    public static native boolean delete_candidate(int i11);

    public static native boolean delete_candidate_on_current_page(int i11);

    public static native boolean deploy();

    public static native boolean deploy_config_file(String str, String str2);

    public static boolean deploy_config_file(String str, boolean z11) {
        String str2 = str + ".yaml";
        if (z11) {
            File file = new File(get_user_data_dir() + File.separator + "build", str2);
            if (!file.exists()) {
                return deploy_config_file(str2, "config_version");
            }
            if (file.length() > 10000) {
                return true;
            }
        }
        return deploy_config_file(str2, "config_version");
    }

    public static native boolean deploy_schema(String str);

    public static native void deployer_initialize(String str, String str2);

    public static native boolean destroy_session();

    public static native void finalize1();

    public static native boolean find_session();

    @Nullable
    public static native List<Map<String, String>> get_available_schema_list();

    public static native int get_caret_pos();

    public static native boolean get_commit(RimeCommit rimeCommit);

    public static native boolean get_context(RimeContext rimeContext);

    @Nullable
    public static native String get_current_schema();

    public static native String get_input();

    public static native int get_keycode_by_name(String str);

    public static native String get_librime_version();

    public static native int get_modifier_by_name(String str);

    public static native String get_opencc_version();

    public static native boolean get_option(String str);

    public static native String get_property(String str);

    public static native int get_query_mode();

    @Nullable
    public static native List<Map<String, String>> get_schema_list();

    @Nullable
    public static native List<Map<String, String>> get_selected_schema_list();

    public static native String get_shared_data_dir();

    public static native boolean get_status(RimeStatus rimeStatus);

    public static native String get_sync_dir();

    public static native String get_trime_version();

    public static native String get_user_data_dir();

    public static native String get_user_id();

    public static native String get_version();

    public static void handleRimeNotification(String str, String str2) {
        mOnMessage = true;
        RimeEvent rimeEventCreate = RimeEvent.create(str, str2);
        if (rimeEventCreate instanceof RimeEvent.SchemaEvent) {
            initSchema();
        } else if (rimeEventCreate instanceof RimeEvent.OptionEvent) {
            getStatus();
            getContexts();
            boolean zStartsWith = str2.startsWith("!");
            boolean z11 = !zStartsWith;
            C7636j.m28743l().m28759s(str2.substring(zStartsWith ? 1 : 0), z11);
        }
        mOnMessage = false;
    }

    public static void init() {
        mOnMessage = false;
        String strM169625j = C41924e.m169615b().m169625j();
        String strM169626k = C41924e.m169615b().m169626k();
        setup(strM169625j, strM169626k);
        initialize(strM169625j, strM169626k);
    }

    public static native void initialize(String str, String str2);

    private static boolean isEmpty(@NonNull String str) {
        return str.contentEquals(".default");
    }

    public static boolean isValidText(CharSequence charSequence) {
        int iCodePointAt;
        return charSequence != null && charSequence.length() != 0 && (iCodePointAt = charSequence.toString().codePointAt(0)) >= 32 && iCodePointAt < 128;
    }

    public static native boolean is_maintenance_mode();

    public static native void join_maintenance_thread();

    private static boolean onKey(int i11, int i12) {
        if (isVoidKeycode(i11)) {
            return false;
        }
        boolean zProcess_key = process_key(i11, i12);
        getContexts();
        return zProcess_key;
    }

    public static native String opencc_convert(String str, String str2);

    public static native void opencc_convert_dictionary(String str, String str2, String str3, String str4);

    private static boolean overWriteSchema(String str) {
        HashMap map = new HashMap();
        String strM169535a = C41920a.m169506a().m169507b().m169535a();
        if (!strM169535a.equals("0")) {
            map.put("page_size", strM169535a);
        }
        if (map.isEmpty()) {
            return false;
        }
        return overWriteSchema(str, map);
    }

    public static native boolean prebuild();

    public static native boolean process_key(int i11, int i12);

    public static native boolean run_task(String str);

    public static native Object schema_get_value(String str, String str2);

    private static boolean selectSchema(String str) {
        boolean zSelect_schema = select_schema(str);
        getContexts();
        return zSelect_schema;
    }

    public static native boolean select_candidate(int i11);

    public static native boolean select_candidate_on_current_page(int i11);

    public static native boolean select_schema(String str);

    public static native boolean select_schemas(String[] strArr);

    public static native void set_caret_pos(int i11);

    public static native void set_notification_handler();

    public static native void set_option(String str, boolean z11);

    public static native void set_property(String str, String str2);

    public static native void set_query_mode(int i11);

    public static native void setup(String str, String str2);

    public static native boolean simulate_key_sequence(String str);

    public static native boolean start_maintenance(boolean z11);

    public static boolean syncUserData(Context context) {
        return false;
    }

    public static native boolean sync_user_data();

    public static void toggleOption(String str) {
        setOption(str, !getOption(str));
    }

    static {
        System.loadLibrary("rime_jni");
        META_SHIFT_ON = get_modifier_by_name("Shift");
        META_CTRL_ON = get_modifier_by_name("Control");
        META_ALT_ON = get_modifier_by_name("Alt");
        META_SYM_ON = get_modifier_by_name("Super");
        META_META_ON = get_modifier_by_name("Meta");
        META_RELEASE_ON = get_modifier_by_name("Release");
    }

    public static boolean getCommit() {
        return get_commit(mCommit);
    }

    public static String getCommitText() {
        return mCommit.text;
    }

    public static String getComposingText() {
        String str = mContext.commit_text_preview;
        return str == null ? "" : str;
    }

    public static RimeComposition getComposition() {
        RimeContext rimeContext = mContext;
        if (rimeContext == null) {
            return null;
        }
        return rimeContext.composition;
    }

    public static void getContexts() {
        get_context(mContext);
        getStatus();
    }

    public static String getSchemaName() {
        return mStatus.schema_name;
    }

    public static String[] getSchemaNames() {
        String[] strArr = new String[mSchemaList.size()];
        Iterator<?> it = mSchemaList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            strArr[i11] = (String) ((Map) it.next()).get("name");
            i11++;
        }
        return strArr;
    }

    public static String[] getSelectLabels() {
        RimeContext rimeContext = mContext;
        if (rimeContext == null || rimeContext.size() <= 0) {
            return null;
        }
        String[] strArr = rimeContext.select_labels;
        if (strArr != null) {
            return strArr;
        }
        String str = rimeContext.menu.select_keys;
        if (str != null) {
            return str.split("\\B");
        }
        int size = rimeContext.size();
        String[] strArr2 = new String[size];
        int i11 = 0;
        while (i11 < size) {
            int i12 = i11 + 1;
            strArr2[i11] = String.valueOf(i12 % 10);
            i11 = i12;
        }
        return strArr2;
    }

    private static boolean getStatus() {
        mSchema.getValue();
        return get_status(mStatus);
    }

    public static List<String> getSymbols(String str) {
        return mSymbols.containsKey(str) ? (List) mSymbols.get(str) : new ArrayList();
    }

    public static boolean hasSymbols(String str) {
        return mSymbols.containsKey(str);
    }

    public static boolean isAsciiMode() {
        return mStatus.is_ascii_mode;
    }

    public static boolean isAsciiPunch() {
        return mStatus.is_ascii_punct;
    }

    public static boolean isComposing() {
        return mStatus.is_composing;
    }

    public static boolean isEmpty() {
        return isEmpty(getSchemaId());
    }

    public static boolean isEnAsciiMode() {
        return getOption("ascii_mode");
    }

    public static boolean isVoidKeycode(int i11) {
        return i11 <= 0 || i11 == 16777215;
    }

    public static void setOption(String str, boolean z11) {
        if (mOnMessage) {
            return;
        }
        set_option(str, z11);
    }

    public static void setProperty(String str, String str2) {
        if (mOnMessage) {
            return;
        }
        set_property(str, str2);
    }

    public static boolean showAsciiPunch() {
        RimeStatus rimeStatus = mStatus;
        return rimeStatus.is_ascii_punct || rimeStatus.is_ascii_mode;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RimeCandidate {
        public String comment;
        public int position;
        public String text;

        public RimeCandidate(String str, String str2) {
            this.text = str;
            this.comment = str2;
        }

        public RimeCandidate() {
        }
    }

    public static int RimeGetCaretPos() {
        return get_caret_pos();
    }

    public static String RimeGetInput() {
        String str = get_input();
        if (str == null) {
            return "";
        }
        return str;
    }

    public static void RimeSetCaretPos(int i11) {
        set_caret_pos(i11);
        getContexts();
    }

    public static void applySchemaChange() {
        String schemaId = getSchemaId();
        if (overWriteSchema(schemaId)) {
            select_schema("nill");
            select_schema(schemaId);
        }
        getContexts();
    }

    public static void check(boolean z11) {
        if (start_maintenance(z11) && is_maintenance_mode()) {
            join_maintenance_thread();
        }
    }

    public static void clearComposition() {
        clear_composition();
        getContexts();
    }

    public static boolean commitComposition() {
        boolean zCommit_composition = commit_composition();
        getContexts();
        return zCommit_composition;
    }

    public static boolean deleteCandidate(int i11) {
        boolean zDelete_candidate = delete_candidate(i11);
        getContexts();
        return zDelete_candidate;
    }

    public static void destroy() {
        destroy_session();
        finalize1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static C41920a getAppPrefs() {
        return C41920a.m169506a();
    }

    public static int getCandHighlightIndex() {
        if (isComposing()) {
            return mContext.menu.highlighted_candidate_index;
        }
        return -1;
    }

    public static RimeCandidate[] getCandidates() {
        boolean zM169509A = getAppPrefs().m169507b().m169509A();
        if (!isComposing() && zM169509A) {
            return mSchema.getCandidates();
        }
        return mContext.getCandidates();
    }

    public static CandidateData getCandidatesWithoutSwitch() {
        if (isComposing()) {
            return mContext.getCandidates2();
        }
        return new CandidateData();
    }

    public static String getCompositionText() {
        String str;
        RimeComposition composition = getComposition();
        if (composition != null && (str = composition.preedit) != null) {
            return str;
        }
        return "";
    }

    public static boolean getOption(String str) {
        return get_option(str);
    }

    public static String getProperty(String str) {
        return get_property(str);
    }

    public static String getSchemaId() {
        return get_current_schema();
    }

    public static int getSchemaIndex() {
        String schemaId = getSchemaId();
        Iterator<?> it = mSchemaList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (((Map) it.next()).get("schema_id").toString().contentEquals(schemaId)) {
                return i11;
            }
            i11++;
        }
        return 0;
    }

    public static boolean hasLeft() {
        if (hasMenu() && mContext.menu.page_no != 0) {
            return true;
        }
        return false;
    }

    public static boolean hasMenu() {
        if (isComposing() && mContext.menu.num_candidates != 0) {
            return true;
        }
        return false;
    }

    public static boolean hasRight() {
        if (hasMenu() && !mContext.menu.is_last_page) {
            return true;
        }
        return false;
    }

    public static void init2(boolean z11) {
        check(z11);
        set_notification_handler();
        if (!find_session() && create_session() == 0) {
            return;
        }
        initSchema();
    }

    private static void initSchema() {
        mSchemaList = get_schema_list();
        mSchema = new RimeSchema(getSchemaId());
        getStatus();
        mSymbols = mSchema.symbolMap;
    }

    public static boolean isPaging() {
        return hasLeft();
    }

    public static boolean onText(CharSequence charSequence) {
        if (!isValidText(charSequence)) {
            return false;
        }
        boolean zSimulate_key_sequence = simulate_key_sequence(charSequence.toString().replace("{}", "{braceleft}{braceright}"));
        getContexts();
        return zSimulate_key_sequence;
    }

    public static boolean selectCandidate(int i11) {
        boolean zSelect_candidate = select_candidate(i11);
        getContexts();
        return zSelect_candidate;
    }

    public static boolean selectSchema(int i11) {
        int size = mSchemaList.size();
        if (i11 < 0 || i11 >= size) {
            return false;
        }
        String schemaId = getSchemaId();
        String str = (String) ((Map) mSchemaList.get(i11)).get("schema_id");
        if (str.contentEquals(schemaId)) {
            return false;
        }
        return selectSchema(str);
    }

    public static void toggleOption(int i11) {
        mSchema.toggleOption(i11);
    }

    public static boolean onKey(int[] iArr) {
        if (iArr == null || iArr.length != 2) {
            return false;
        }
        return onKey(iArr[0], iArr[1]);
    }

    private static boolean overWriteSchema(String str, Map<String, String> map) throws IOException {
        if (str == null) {
            str = getSchemaId();
        }
        File file = new File(get_user_data_dir() + File.separator + "build", str + ".schema.yaml");
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            CharArrayWriter charArrayWriter = new CharArrayWriter();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    Iterator<String> it = map.keySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String next = it.next();
                            if (line.contains(next + ": ")) {
                                charArrayWriter.write(line.replaceFirst(":.+", ": " + map.get(next) + System.getProperty("line.separator")));
                                map.remove(next);
                                break;
                            }
                        } else {
                            charArrayWriter.write(line);
                            charArrayWriter.append((CharSequence) System.getProperty("line.separator"));
                            break;
                        }
                    }
                } else {
                    bufferedReader.close();
                    FileWriter fileWriter = new FileWriter(file);
                    charArrayWriter.writeTo(fileWriter);
                    fileWriter.close();
                    return map.isEmpty();
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }
}
