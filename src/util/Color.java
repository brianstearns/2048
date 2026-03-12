package util;
public enum Color {
    RED("\u001B[31m"),
    GREEN("\u001B[32m"), 
    YELLOW("\u001B[33m"), 
    BLUE("\u001B[34m"), 
    MAGENTA("\u001B[35m"), 
    CYAN("\u001B[36m"),
    GRAY3("\u001B[38m"),
    GRAY4("\u001B[39m"),
    BLACK_HI("\u001B[40m"),
    RED_HI("\u001B[41m"),
    GREEN_HI("\u001B[42m"),
    YELLOW_HI("\u001B[43m"),
    BLUE_HI("\u001B[44m"),
    PURPLE_HI("\u001B[45m"),
    LIGHT_GREY("\u001B[90m"),
    RESET("\u001B[0m");

    private final String code;

    Color(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
