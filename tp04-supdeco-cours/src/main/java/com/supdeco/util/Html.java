package com.supdeco.util;

/** Utilitaire d'échappement HTML (protection contre les injections XSS dans les vues). */
public final class Html {

    private Html() {
    }

    public static String e(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
