package logic.factory;

import logic.cards.ChanceCard;
import logic.cards.CommunityChestCard;
import logic.event.GoToJailEvent;
import logic.event.GoToTileEvent;
import logic.event.MoneyEvent;
import logic.event.MoveRelativeEvent;
import logic.tiles.*;
import logic.model.Board;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

public class BoardFactory {

    public static Board<Tile> createClassicBoard() {
        List<Tile> tiles = new ArrayList<>();

        List<CommunityChestCard> communityChestCards = List.of(
                new CommunityChestCard("Bank error in your favor. Collect $200.", new MoneyEvent(200)),
                new CommunityChestCard("Doctor's fee. Pay $50.", new MoneyEvent(-50)),
                new CommunityChestCard("From sale of stock you get $50.", new MoneyEvent(50)),
                new CommunityChestCard("Holiday fund matures. Receive $100.", new MoneyEvent(100)),
                new CommunityChestCard("Income tax refund. Collect $20.", new MoneyEvent(20)),
                new CommunityChestCard("You inherit $100.", new MoneyEvent(100)),
                new CommunityChestCard("Pay hospital fees of $100.", new MoneyEvent(-100)),
                new CommunityChestCard("Pay school fees of $50.", new MoneyEvent(-50)),
                new CommunityChestCard("Advance to GO.", new GoToTileEvent(0)),
                new CommunityChestCard("Go to Jail. Go directly to jail.", new GoToJailEvent())
        );

        List<ChanceCard> chanceCards = List.of(
                new ChanceCard("Advance to GO.", new GoToTileEvent(0)),
                new ChanceCard("Go back 3 spaces.", new MoveRelativeEvent(-3)),
                new ChanceCard("Advance 3 spaces.", new MoveRelativeEvent(3)),
                new ChanceCard("Bank pays you dividend of $50.", new MoneyEvent(50)),
                new ChanceCard("Speeding fine. Pay $15.", new MoneyEvent(-15)),
                new ChanceCard("Your building loan matures. Collect $150.", new MoneyEvent(150)),
                new ChanceCard("Pay poor tax of $15.", new MoneyEvent(-15)),
                new ChanceCard("Go to Jail. Go directly to jail.", new GoToJailEvent())
        );

        tiles.add(createTile(GoTile.class, "GO")); // 0
        tiles.add(createTile(Property.class, "Mediterranean Avenue", 60, 2)); // 1
        tiles.add(createTile(CommunityChestTile.class, "Community Chest", communityChestCards)); // 2
        tiles.add(createTile(Property.class, "Baltic Avenue", 60, 4)); // 3
        tiles.add(createTile(TaxTile.class, "Income Tax", 200)); // 4
        tiles.add(createTile(RailroadProperty.class, "Reading Railroad", 200, 25)); // 5
        tiles.add(createTile(Property.class, "Oriental Avenue", 100, 6)); // 6
        tiles.add(createTile(ChanceTile.class, "Chance", chanceCards)); // 7
        tiles.add(createTile(Property.class, "Vermont Avenue", 100, 6)); // 8
        tiles.add(createTile(Property.class, "Connecticut Avenue", 120, 8)); // 9

        tiles.add(createTile(JailTile.class, "Jail / Just Visiting")); // 10
        tiles.add(createTile(Property.class, "St. Charles Place", 140, 10)); // 11
        tiles.add(createTile(Property.class, "Electric Company", 150, 10)); // 12
        tiles.add(createTile(Property.class, "States Avenue", 140, 10)); // 13
        tiles.add(createTile(Property.class, "Virginia Avenue", 160, 12)); // 14
        tiles.add(createTile(RailroadProperty.class, "Pennsylvania Railroad", 200, 25)); // 15
        tiles.add(createTile(Property.class, "St. James Place", 180, 14)); // 16
        tiles.add(createTile(CommunityChestTile.class, "Community Chest", communityChestCards)); // 17
        tiles.add(createTile(Property.class, "Tennessee Avenue", 180, 14)); // 18
        tiles.add(createTile(Property.class, "New York Avenue", 200, 16)); // 19

        tiles.add(createTile(FreeParkingTile.class, "Free Parking")); // 20
        tiles.add(createTile(Property.class, "Kentucky Avenue", 220, 18)); // 21
        tiles.add(createTile(ChanceTile.class, "Chance", chanceCards)); // 22
        tiles.add(createTile(Property.class, "Indiana Avenue", 220, 18)); // 23
        tiles.add(createTile(Property.class, "Illinois Avenue", 240, 20)); // 24
        tiles.add(createTile(RailroadProperty.class, "B&O Railroad", 200, 25)); // 25
        tiles.add(createTile(Property.class, "Atlantic Avenue", 260, 22)); // 26
        tiles.add(createTile(Property.class, "Ventnor Avenue", 260, 22)); // 27
        tiles.add(createTile(Property.class, "Water Works", 150, 10)); // 28
        tiles.add(createTile(Property.class, "Marvin Gardens", 280, 24)); // 29

        tiles.add(createTile(GoToJailTile.class, "Go To Jail")); // 30
        tiles.add(createTile(Property.class, "Pacific Avenue", 300, 26)); // 31
        tiles.add(createTile(Property.class, "North Carolina Avenue", 300, 26)); // 32
        tiles.add(createTile(CommunityChestTile.class, "Community Chest", communityChestCards)); // 33
        tiles.add(createTile(Property.class, "Pennsylvania Avenue", 320, 28)); // 34
        tiles.add(createTile(RailroadProperty.class, "Short Line", 200, 25)); // 35
        tiles.add(createTile(ChanceTile.class, "Chance", chanceCards)); // 36
        tiles.add(createTile(Property.class, "Park Place", 350, 35)); // 37
        tiles.add(createTile(TaxTile.class, "Luxury Tax", 100)); // 38
        tiles.add(createTile(Property.class, "Boardwalk", 400, 50)); // 39

        return new Board<>(tiles);
    }

    private static Tile createTile(Class<? extends Tile> tileClass, Object... args) {
        try {
            for (Constructor<?> constructor : tileClass.getConstructors()) {
                if (isMatchingConstructor(constructor.getParameterTypes(), args)) {
                    return (Tile) constructor.newInstance(args);
                }
            }

            throw new RuntimeException("No matching constructor found for " + tileClass.getSimpleName());
        } catch (Exception e) {
            throw new RuntimeException("Failed to create tile: " + tileClass.getSimpleName(), e);
        }
    }

    private static boolean isMatchingConstructor(Class<?>[] parameterTypes, Object[] args) {
        if (parameterTypes.length != args.length) {
            return false;
        }

        for (int i = 0; i < parameterTypes.length; i++) {
            if (!isCompatible(parameterTypes[i], args[i])) {
                return false;
            }
        }

        return true;
    }

    private static boolean isCompatible(Class<?> parameterType, Object arg) {
        if (arg == null) {
            return !parameterType.isPrimitive();
        }

        Class<?> argClass = arg.getClass();

        if (parameterType.isPrimitive()) {
            return isPrimitiveWrapperMatch(parameterType, argClass);
        }

        return parameterType.isAssignableFrom(argClass);
    }

    private static boolean isPrimitiveWrapperMatch(Class<?> primitiveType, Class<?> wrapperType) {
        return (primitiveType == int.class && wrapperType == Integer.class)
                || (primitiveType == boolean.class && wrapperType == Boolean.class)
                || (primitiveType == double.class && wrapperType == Double.class)
                || (primitiveType == long.class && wrapperType == Long.class)
                || (primitiveType == float.class && wrapperType == Float.class)
                || (primitiveType == char.class && wrapperType == Character.class)
                || (primitiveType == byte.class && wrapperType == Byte.class)
                || (primitiveType == short.class && wrapperType == Short.class);
    }
}