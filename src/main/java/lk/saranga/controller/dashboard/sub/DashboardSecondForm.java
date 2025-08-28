package lk.saranga.controller.dashboard.sub;

import javafx.scene.layout.AnchorPane;

public class DashboardSecondForm {
    public AnchorPane anchorDashboardSecond;
    private DashboardFirstForm dashboardFirstForm;

    public DashboardFirstForm getDashboardFirstForm() {
        return dashboardFirstForm;
    }

    public void setDashboardFirstForm(DashboardFirstForm dashboardFirstForm) {
        this.dashboardFirstForm = dashboardFirstForm;
    }
}
