package patterns.mvp.view;

import logic.tiles.Property;

import java.util.List;

public interface TradeView {

    void setMyProperties(List<Property> properties);

    void setOtherProperties(List<Property> properties);

    void showMessage(String message);
}