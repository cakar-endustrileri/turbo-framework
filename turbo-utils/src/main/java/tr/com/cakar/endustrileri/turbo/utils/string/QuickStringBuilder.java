package tr.com.cakar.endustrileri.turbo.utils.string;

import java.util.Collection;

public class QuickStringBuilder {

    public static final char NEW_LINE = '\n';
    public static final char TAB = '\t';
    private final StringBuilder sb;


    public QuickStringBuilder() {
        this.sb = new StringBuilder();
    }

    public QuickStringBuilder newLine(String... words) {
        line(words);
        this.sb.append(NEW_LINE);
        return this;
    }


    public QuickStringBuilder ifNewLine(boolean condition, String... words) {
        if (condition) {
            newLine(words);
        }
        return this;
    }

    public QuickStringBuilder newLine(int tab, String... words) {
        tab(tab);
        line(words);
        this.sb.append(NEW_LINE);
        return this;
    }

    public QuickStringBuilder ifNewLine(boolean condition, int tab, String... words) {
        if (condition) {
            newLine(tab, words);
        }
        return this;
    }

    public QuickStringBuilder linesWithTabsAndAssociateBy(Collection<String> lines, int tabCount, String associate) {
        if (!lines.isEmpty()) {
            String lineTab = "";
            for (int i = 0; i < tabCount; i++) {
                lineTab = lineTab + TAB;
            }
            for (String line : lines) {
                this.sb.append(lineTab).append(line).append(associate).append(NEW_LINE);
            }
            removeLastChars(2);
            this.sb.append(NEW_LINE);
        }
        return this;
    }

    public QuickStringBuilder associateWordsBy(Collection<String> words, String associate) {
        if (!words.isEmpty()) {
            for (String word : words) {
                this.sb.append(word).append(associate);
            }
            removeLastChars(1);
        }
        return this;
    }

    public QuickStringBuilder associateWordsBy(String[] words, String associate) {
        if (words.length > 0) {
            for (String word : words) {
                this.sb.append(word).append(associate);
            }
            removeLastChars(1);
        }
        return this;
    }

    public <T> QuickStringBuilder mapAndAssociateWordsBy(T[] items, String associate, StringMapFunction<T> stringMapFunction) {
        if (items.length > 0) {
            for (T item : items) {
                this.sb.append(stringMapFunction.map(item)).append(associate);
            }
            removeLastChars(1);
        }
        return this;
    }

    public QuickStringBuilder linesWithTabs(Collection<String> lines, int tabCount) {
        String lineTab = "";
        for (int i = 0; i < tabCount; i++) {
            lineTab = lineTab + TAB;
        }
        for (String line : lines) {
            this.sb.append(lineTab).append(line).append(NEW_LINE);
        }
        return this;
    }

    public QuickStringBuilder lines(Collection<String> lines) {
        for (String line : lines) {
            this.sb.append(line).append(NEW_LINE);
        }
        return this;
    }

    public QuickStringBuilder line(Object... words) {
        for (Object word : words) {
            this.sb.append(word);
        }
        return this;
    }

    public QuickStringBuilder ifLine(boolean condition, Object... words) {
        if (condition) {
            for (Object word : words) {
                this.sb.append(word);
            }
        }
        return this;
    }

    public void removeLastChars(int count) {
        this.sb.setLength(sb.length() - count);
    }

    public void setLength(int length) {
        this.sb.setLength(length);
    }

    public int length() {
        return this.sb.length();
    }


    public QuickStringBuilder nl() {
        this.sb.append(NEW_LINE);
        return this;
    }

    public QuickStringBuilder tab() {
        this.sb.append(TAB);
        return this;
    }

    public QuickStringBuilder tab(int count) {
        for (int i = 0; i < count; i++) {
            this.sb.append(TAB);
        }
        return this;
    }

    public String toString() {
        return sb.toString();
    }

    public interface StringMapFunction<T> {
        String map(T item);
    }
}
