package org.scilab.forge.jlatexmath;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.Character;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.scilab.forge.jlatexmath.cyrillic.CyrillicRegistration;
import org.scilab.forge.jlatexmath.greek.GreekRegistration;
import w80.C41157c;
import w80.C41162h;
import w80.C41167m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class TeXFormula {
    public static final int BOLD = 2;
    public static float FONT_SCALE_FACTOR = 100.0f;
    public static final int ITALIC = 4;
    public static float PIXELS_PER_POINT = 1.0f;
    protected static final float PREC = 1.0E-7f;
    public static final int ROMAN = 8;
    public static final int SANSSERIF = 1;
    public static final int SERIF = 0;
    public static final int TYPEWRITER = 16;
    public static final String VERSION = "1.0.3";
    public boolean isColored;
    protected Map<String, String> jlmXMLMap;
    public List<MiddleAtom> middle;
    private TeXParser parser;
    public Atom root;
    public String textStyle;
    public static Map<String, TeXFormula> predefinedTeXFormulas = new HashMap(150);
    public static Map<String, String> predefinedTeXFormulasAsString = new HashMap(150);
    public static String[] symbolMappings = new String[65536];
    public static String[] symbolTextMappings = new String[65536];
    public static String[] symbolFormulaMappings = new String[65536];
    public static Map<Character.UnicodeBlock, FontInfos> externalFontMap = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TeXIconBuilder {
        private Integer align;
        private C41157c fgcolor;
        private Float interLineSpacing;
        private Integer interLineUnit;
        private Float size;
        private Integer style;
        private Float textWidth;
        private Integer type;
        private Integer widthUnit;
        private boolean trueValues = false;
        private boolean isMaxWidth = false;

        public TeXIconBuilder() {
        }

        public TeXIcon build() {
            TeXIcon teXIcon;
            HorizontalBox horizontalBox;
            if (this.style == null) {
                throw new IllegalStateException("A style is required. Use setStyle()");
            }
            Float f11 = this.size;
            if (f11 == null) {
                throw new IllegalStateException("A size is required. Use setStyle()");
            }
            DefaultTeXFont defaultTeXFont = this.type == null ? new DefaultTeXFont(this.size.floatValue()) : TeXFormula.this.createFont(f11.floatValue(), this.type.intValue());
            TeXEnvironment teXEnvironment = this.widthUnit != null ? new TeXEnvironment(this.style.intValue(), defaultTeXFont, this.widthUnit.intValue(), this.textWidth.floatValue()) : new TeXEnvironment(this.style.intValue(), defaultTeXFont);
            Integer num = this.interLineUnit;
            if (num != null) {
                teXEnvironment.setInterline(num.intValue(), this.interLineSpacing.floatValue());
            }
            Box boxCreateBox = TeXFormula.this.createBox(teXEnvironment);
            if (this.widthUnit != null) {
                if (this.interLineUnit != null) {
                    Box boxSplit = BreakFormula.split(boxCreateBox, teXEnvironment.getTextwidth(), this.interLineSpacing.floatValue() * SpaceAtom.getFactor(this.interLineUnit.intValue(), teXEnvironment));
                    horizontalBox = new HorizontalBox(boxSplit, this.isMaxWidth ? boxSplit.getWidth() : teXEnvironment.getTextwidth(), this.align.intValue());
                } else {
                    horizontalBox = new HorizontalBox(boxCreateBox, this.isMaxWidth ? boxCreateBox.getWidth() : teXEnvironment.getTextwidth(), this.align.intValue());
                }
                teXIcon = new TeXIcon(horizontalBox, this.size.floatValue(), this.trueValues);
            } else {
                teXIcon = new TeXIcon(boxCreateBox, this.size.floatValue(), this.trueValues);
            }
            C41157c c41157c = this.fgcolor;
            if (c41157c != null) {
                teXIcon.setForeground(c41157c);
            }
            teXIcon.isColored = teXEnvironment.isColored;
            return teXIcon;
        }

        public TeXIconBuilder setFGColor(C41157c c41157c) {
            this.fgcolor = c41157c;
            return this;
        }

        public TeXIconBuilder setInterLineSpacing(int i11, float f11) {
            if (this.widthUnit == null) {
                throw new IllegalStateException("Cannot set inter line spacing without having specified a width!");
            }
            this.interLineUnit = Integer.valueOf(i11);
            this.interLineSpacing = Float.valueOf(f11);
            return this;
        }

        public TeXIconBuilder setIsMaxWidth(boolean z11) {
            if (this.widthUnit == null) {
                throw new IllegalStateException("Cannot set 'isMaxWidth' without having specified a width!");
            }
            if (z11) {
                this.align = 0;
            }
            this.isMaxWidth = z11;
            return this;
        }

        public TeXIconBuilder setTrueValues(boolean z11) {
            this.trueValues = z11;
            return this;
        }

        public TeXIconBuilder setSize(float f11) {
            this.size = Float.valueOf(f11);
            return this;
        }

        public TeXIconBuilder setStyle(int i11) {
            this.style = Integer.valueOf(i11);
            return this;
        }

        public TeXIconBuilder setType(int i11) {
            this.type = Integer.valueOf(i11);
            return this;
        }

        public TeXIconBuilder setWidth(int i11, float f11, int i12) {
            this.widthUnit = Integer.valueOf(i11);
            this.textWidth = Float.valueOf(f11);
            this.align = Integer.valueOf(i12);
            this.trueValues = true;
            return this;
        }
    }

    public TeXFormula() {
        this.middle = new LinkedList();
        this.root = null;
        this.textStyle = null;
        this.isColored = false;
        this.parser = new TeXParser("", this, false);
    }

    public static void addSymbolMappings(String str) throws ResourceParseException {
        try {
            addSymbolMappings(new FileInputStream(str), str);
        } catch (FileNotFoundException e11) {
            throw new ResourceParseException(str, e11);
        }
    }

    public static void registerExternalFont(Character.UnicodeBlock unicodeBlock, String str, String str2) {
        if (str == null && str2 == null) {
            externalFontMap.remove(unicodeBlock);
            return;
        }
        externalFontMap.put(unicodeBlock, new FontInfos(str, str2));
        if (unicodeBlock.equals(Character.UnicodeBlock.BASIC_LATIN)) {
            predefinedTeXFormulas.clear();
        }
    }

    public TeXFormula add(Atom atom) {
        int rightType;
        if (atom != null) {
            if (atom instanceof MiddleAtom) {
                this.middle.add((MiddleAtom) atom);
            }
            Atom atom2 = this.root;
            if (atom2 == null) {
                this.root = atom;
                return this;
            }
            if (!(atom2 instanceof RowAtom)) {
                this.root = new RowAtom(this.root);
            }
            ((RowAtom) this.root).add(atom);
            if ((atom instanceof TypedAtom) && ((rightType = ((TypedAtom) atom).getRightType()) == 2 || rightType == 3)) {
                ((RowAtom) this.root).add(new BreakMarkAtom());
            }
        }
        return this;
    }

    public TeXFormula addStrut(int i11, float f11, float f12, float f13) throws InvalidUnitException {
        return add(new SpaceAtom(i11, f11, f12, f13));
    }

    public TeXFormula append(String str) throws ParseException {
        return append(false, str);
    }

    public TeXIcon createTeXIcon(int i11, float f11) {
        return new TeXIconBuilder().setStyle(i11).setSize(f11).build();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FontInfos {
        String sansserif;
        String serif;

        public FontInfos(String str, String str2) {
            this.sansserif = str;
            this.serif = str2;
        }
    }

    static {
        TeXFormulaSettingsParser teXFormulaSettingsParser = new TeXFormulaSettingsParser();
        teXFormulaSettingsParser.parseSymbolMappings(symbolMappings, symbolTextMappings);
        new PredefinedCommands();
        new PredefinedTeXFormulas();
        new PredefMacros();
        teXFormulaSettingsParser.parseSymbolToFormulaMappings(symbolFormulaMappings, symbolTextMappings);
        try {
            DefaultTeXFont.registerAlphabet((AlphabetRegistration) CyrillicRegistration.class.newInstance());
            DefaultTeXFont.registerAlphabet((AlphabetRegistration) GreekRegistration.class.newInstance());
        } catch (Exception unused) {
        }
    }

    private void addImpl(TeXFormula teXFormula) {
        Atom atom = teXFormula.root;
        if (atom != null) {
            if (atom instanceof RowAtom) {
                add(new RowAtom(teXFormula.root));
            } else {
                add(atom);
            }
        }
    }

    public static void addPredefinedCommands(InputStream inputStream) throws ResourceParseException {
        new PredefinedTeXFormulaParser(inputStream, "Command").parse(MacroInfo.Commands);
    }

    public static void addPredefinedTeXFormula(InputStream inputStream) throws ResourceParseException {
        new PredefinedTeXFormulaParser(inputStream, "TeXFormula").parse(predefinedTeXFormulas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Box createBox(TeXEnvironment teXEnvironment) {
        Atom atom = this.root;
        return atom == null ? new StrutBox(0.0f, 0.0f, 0.0f, 0.0f) : atom.createBox(teXEnvironment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DefaultTeXFont createFont(float f11, int i11) {
        DefaultTeXFont defaultTeXFont = new DefaultTeXFont(f11);
        if (i11 == 0) {
            defaultTeXFont.setSs(false);
        }
        if ((i11 & 8) != 0) {
            defaultTeXFont.setRoman(true);
        }
        if ((i11 & 16) != 0) {
            defaultTeXFont.setTt(true);
        }
        if ((i11 & 1) != 0) {
            defaultTeXFont.setSs(true);
        }
        if ((i11 & 4) != 0) {
            defaultTeXFont.setIt(true);
        }
        if ((i11 & 2) != 0) {
            defaultTeXFont.setBold(true);
        }
        return defaultTeXFont;
    }

    public static TeXFormula get(String str) throws FormulaNotFoundException {
        TeXFormula teXFormula = predefinedTeXFormulas.get(str);
        if (teXFormula != null) {
            return new TeXFormula(teXFormula);
        }
        String str2 = predefinedTeXFormulasAsString.get(str);
        if (str2 == null) {
            throw new FormulaNotFoundException(str);
        }
        TeXFormula teXFormula2 = new TeXFormula(str2);
        if (!(teXFormula2.root instanceof RowAtom)) {
            predefinedTeXFormulas.put(str, teXFormula2);
        }
        return teXFormula2;
    }

    public static TeXFormula getAsText(String str, int i11) throws ParseException {
        TeXFormula teXFormula = new TeXFormula();
        if (str == null || "".equals(str)) {
            teXFormula.add(new EmptyAtom());
            return teXFormula;
        }
        String[] strArrSplit = str.split("\n|\\\\\\\\|\\\\cr");
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        for (String str2 : strArrSplit) {
            arrayOfAtoms.add(new RomanAtom(new TeXFormula(str2, "mathnormal", true, false).root));
            arrayOfAtoms.addRow();
        }
        arrayOfAtoms.checkDimensions();
        teXFormula.add(new MatrixAtom(false, arrayOfAtoms, 0, i11));
        return teXFormula;
    }

    public static FontInfos getExternalFont(Character.UnicodeBlock unicodeBlock) {
        FontInfos fontInfos = externalFontMap.get(unicodeBlock);
        if (fontInfos != null) {
            return fontInfos;
        }
        FontInfos fontInfos2 = new FontInfos("SansSerif", "Serif");
        externalFontMap.put(unicodeBlock, fontInfos2);
        return fontInfos2;
    }

    public static TeXFormula getPartialTeXFormula(String str) {
        TeXFormula teXFormula = new TeXFormula();
        if (str == null) {
            teXFormula.add(new EmptyAtom());
            return teXFormula;
        }
        try {
            new TeXParser(true, str, teXFormula).parse();
            return teXFormula;
        } catch (Exception unused) {
            if (teXFormula.root == null) {
                teXFormula.root = new EmptyAtom();
            }
            return teXFormula;
        }
    }

    public static boolean isRegisteredBlock(Character.UnicodeBlock unicodeBlock) {
        return externalFontMap.get(unicodeBlock) != null;
    }

    public static void setDPITarget(float f11) {
        PIXELS_PER_POINT = f11 / 72.0f;
    }

    public TeXFormula addStrut(int i11) throws InvalidUnitException {
        return add(new SpaceAtom(i11));
    }

    public TeXFormula append(boolean z11, String str) throws ParseException {
        if (str != null && str.length() != 0) {
            new TeXParser(z11, str, this).parse();
        }
        return this;
    }

    public TeXFormula centerOnAxis() {
        this.root = new VCenteredAtom(this.root);
        return this;
    }

    public TeXIcon createTeXIcon(int i11, float f11, int i12) {
        return new TeXIconBuilder().setStyle(i11).setSize(f11).setType(i12).build();
    }

    public boolean getLookAtLastAtom() {
        Atom atom = this.root;
        if (atom instanceof RowAtom) {
            return ((RowAtom) atom).lookAtLastAtom;
        }
        return false;
    }

    public TeXFormula setBackground(C41157c c41157c) {
        if (c41157c != null) {
            if (this.root instanceof ColorAtom) {
                this.root = new ColorAtom(c41157c, (C41157c) null, (ColorAtom) this.root);
                return this;
            }
            this.root = new ColorAtom(this.root, c41157c, (C41157c) null);
        }
        return this;
    }

    public TeXFormula setColor(C41157c c41157c) {
        if (c41157c != null) {
            if (this.root instanceof ColorAtom) {
                this.root = new ColorAtom((C41157c) null, c41157c, (ColorAtom) this.root);
                return this;
            }
            this.root = new ColorAtom(this.root, (C41157c) null, c41157c);
        }
        return this;
    }

    public void setDEBUG(boolean z11) {
        Box.DEBUG = z11;
    }

    public TeXFormula setFixedTypes(int i11, int i12) throws InvalidAtomTypeException {
        this.root = new TypedAtom(i11, i12, this.root);
        return this;
    }

    public void setLaTeX(String str) throws ParseException {
        this.parser.reset(str);
        if (str == null || str.length() == 0) {
            return;
        }
        this.parser.parse();
    }

    public void setLookAtLastAtom(boolean z11) {
        Atom atom = this.root;
        if (atom instanceof RowAtom) {
            ((RowAtom) atom).lookAtLastAtom = z11;
        }
    }

    public static void registerFonts(boolean z11) {
        DefaultTeXFontParser.registerFonts(z11);
    }

    public static void setDefaultDPI() {
        if (!C41162h.m166554b()) {
            setDPITarget(C41167m.m166555a().m166556b());
        }
    }

    public TeXFormula addStrut(int i11, float f11, int i12, float f12, int i13, float f13) throws InvalidUnitException {
        return add(new SpaceAtom(i11, f11, i12, f12, i13, f13));
    }

    public TeXIcon createTeXIcon(int i11, float f11, int i12, C41157c c41157c) {
        return new TeXIconBuilder().setStyle(i11).setSize(f11).setType(i12).setFGColor(c41157c).build();
    }

    public static void addSymbolMappings(InputStream inputStream, String str) throws ResourceParseException {
        TeXFormulaSettingsParser teXFormulaSettingsParser = new TeXFormulaSettingsParser(inputStream, str);
        teXFormulaSettingsParser.parseSymbolMappings(symbolMappings, symbolTextMappings);
        teXFormulaSettingsParser.parseSymbolToFormulaMappings(symbolFormulaMappings, symbolTextMappings);
    }

    public TeXIcon createTeXIcon(int i11, float f11, boolean z11) {
        return new TeXIconBuilder().setStyle(i11).setSize(f11).setTrueValues(z11).build();
    }

    public static void registerExternalFont(Character.UnicodeBlock unicodeBlock, String str) {
        registerExternalFont(unicodeBlock, str, str);
    }

    public TeXIcon createTeXIcon(int i11, float f11, int i12, float f12, int i13) {
        return createTeXIcon(i11, f11, 0, i12, f12, i13);
    }

    public TeXIcon createTeXIcon(int i11, float f11, int i12, int i13, float f12, int i14) {
        return new TeXIconBuilder().setStyle(i11).setSize(f11).setType(i12).setWidth(i13, f12, i14).build();
    }

    public TeXFormula(String str, Map<String, String> map) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.textStyle = null;
        this.isColored = false;
        this.jlmXMLMap = map;
        TeXParser teXParser = new TeXParser(str, this);
        this.parser = teXParser;
        teXParser.parse();
    }

    public TeXIcon createTeXIcon(int i11, float f11, int i12, float f12, int i13, int i14, float f13) {
        return createTeXIcon(i11, f11, 0, i12, f12, i13, i14, f13);
    }

    public TeXIcon createTeXIcon(int i11, float f11, int i12, int i13, float f12, int i14, int i15, float f13) {
        return new TeXIconBuilder().setStyle(i11).setSize(f11).setType(i12).setWidth(i13, f12, i14).setInterLineSpacing(i15, f13).build();
    }

    public TeXFormula add(String str) throws ParseException {
        if (str != null && str.length() != 0) {
            this.textStyle = null;
            add(new TeXFormula(str));
        }
        return this;
    }

    public TeXFormula(String str) throws ParseException {
        this(str, (String) null);
    }

    public TeXFormula add(TeXFormula teXFormula) {
        addImpl(teXFormula);
        return this;
    }

    public TeXFormula(String str, boolean z11) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.isColored = false;
        this.textStyle = null;
        TeXParser teXParser = new TeXParser(str, this, z11);
        this.parser = teXParser;
        teXParser.parse();
    }

    public TeXFormula(String str, String str2) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.isColored = false;
        this.textStyle = str2;
        TeXParser teXParser = new TeXParser(str, this);
        this.parser = teXParser;
        teXParser.parse();
    }

    public TeXFormula(String str, String str2, boolean z11, boolean z12) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.isColored = false;
        this.textStyle = str2;
        TeXParser teXParser = new TeXParser(str, this, z11, z12);
        this.parser = teXParser;
        teXParser.parse();
    }

    public TeXFormula(TeXFormula teXFormula) {
        this.middle = new LinkedList();
        this.root = null;
        this.textStyle = null;
        this.isColored = false;
        if (teXFormula != null) {
            addImpl(teXFormula);
        }
    }

    public TeXFormula(TeXParser teXParser) {
        this.middle = new LinkedList();
        this.root = null;
        this.textStyle = null;
        this.isColored = false;
        this.jlmXMLMap = teXParser.formula.jlmXMLMap;
        this.parser = new TeXParser(teXParser.getIsPartial(), "", this, false);
    }

    public TeXFormula(TeXParser teXParser, String str) throws ParseException {
        this(teXParser, str, (String) null);
    }

    public TeXFormula(TeXParser teXParser, String str, boolean z11) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.isColored = false;
        this.textStyle = null;
        this.jlmXMLMap = teXParser.formula.jlmXMLMap;
        boolean isPartial = teXParser.getIsPartial();
        TeXParser teXParser2 = new TeXParser(isPartial, str, this, z11);
        this.parser = teXParser2;
        if (isPartial) {
            try {
                teXParser2.parse();
            } catch (Exception unused) {
            }
        } else {
            teXParser2.parse();
        }
    }

    public TeXFormula(TeXParser teXParser, String str, String str2) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.isColored = false;
        this.textStyle = str2;
        this.jlmXMLMap = teXParser.formula.jlmXMLMap;
        boolean isPartial = teXParser.getIsPartial();
        TeXParser teXParser2 = new TeXParser(isPartial, str, this);
        this.parser = teXParser2;
        if (isPartial) {
            try {
                teXParser2.parse();
                return;
            } catch (Exception unused) {
                if (this.root == null) {
                    this.root = new EmptyAtom();
                    return;
                }
                return;
            }
        }
        teXParser2.parse();
    }

    public TeXFormula(TeXParser teXParser, String str, String str2, boolean z11, boolean z12) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.isColored = false;
        this.textStyle = str2;
        this.jlmXMLMap = teXParser.formula.jlmXMLMap;
        boolean isPartial = teXParser.getIsPartial();
        TeXParser teXParser2 = new TeXParser(isPartial, str, this, z11, z12);
        this.parser = teXParser2;
        if (isPartial) {
            try {
                teXParser2.parse();
                return;
            } catch (Exception unused) {
                if (this.root == null) {
                    this.root = new EmptyAtom();
                    return;
                }
                return;
            }
        }
        teXParser2.parse();
    }
}
