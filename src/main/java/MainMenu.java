public enum MainMenu {
    COLLECTING("גבייה"),
    BENEFITS("קצבאות והטבות"),
    PAYMENTS("תשלומים"),
    INSURANCE_RIGHTS("זכויות וביטוח");

    private final String menuText;

    MainMenu(String menuText) {
        this.menuText = menuText;
    }

    public String getMenuText() {
        return menuText;
    }
}