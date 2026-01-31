package core;

public class DomCleaner {

    public static String clean(String html) {

        html = html.replaceAll("(?s)<style.*?>.*?</style>", "");
        html = html.replaceAll("(?s)<script.*?>.*?</script>", "");
        html = html.replaceAll("(?s)<svg.*?>.*?</svg>", "");
        html = html.replaceAll("\\s{2,}", " ");

        if (html.length() > 6000) {
            return html.substring(0, 6000);
        }
        return html;
    }
}
