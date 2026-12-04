package io.bitizens.pdf;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Arrays;

/**
 * FileBookmarks has {@code merge} add one bookmark per PDF, at its first page, with the PDF's own bookmarks nested under
 * it. Without options, each is labelled by the PDF's title, or by its filename without the extension when it has none.
 * Needs Gotenberg 9.7 or later.
 */
public final class FileBookmarks {
    private final JSONObject json = new JSONObject();

    private FileBookmarks() {
    }

    /**
     * @return File bookmarks labelled by title, then filename.
     */
    public static FileBookmarks create() {
        return new FileBookmarks();
    }

    /**
     * @param sources The sources to label each bookmark from, in order; the filename always comes last.
     * @return These file bookmarks.
     */
    public FileBookmarks labelFrom(BookmarkLabel... sources) {
        json.put("label", new JSONArray(Arrays.stream(sources).map(BookmarkLabel::value).toList()));
        return this;
    }

    /**
     * @param filename The name of an input PDF, such as {@code annex.pdf}; one that matches no input is refused.
     * @param label    The label of its bookmark.
     * @return These file bookmarks.
     */
    public FileBookmarks label(String filename, String label) {
        JSONObject labels = json.optJSONObject("labels");
        if (labels == null) {
            labels = new JSONObject();
            json.put("labels", labels);
        }
        labels.put(filename, label);
        return this;
    }

    JSONObject toJson() {
        return new JSONObject(json.toMap());
    }
}
