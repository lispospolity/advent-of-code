package day_6;

import java.util.*;

public class LightGrid {
    private HashMap<Integer, Light> lightsById;

    private Light[][] mainMap;

    public Light getCenter() {
        return findCenter();
    }

    public LightGrid(List<String> instructions) {
        this.lightsById = buildRelationList(instructions);

        mainMap = mapAll(lightsById);



        Point point1 = getCoordsOfLight(1);
        Point point2 = getCoordsOfLight(2);
        Point point3 = getCoordsOfLight(3);

        System.out.println("point1: " + point1);
        System.out.println("point2: " + point2);
        System.out.println("point3: " + point3);

        int deltaX1To2 = point1.getX() - point2.getX();
        int deltaY1To2 = point1.getY() - point2.getY();

        int deltaX2To3 = point2.getX() - point3.getX();
        int deltaY2To3 = point2.getY() - point3.getY();

        int deltaX1To3 = point1.getX() - point3.getX();
        int deltaY1To3 = point1.getY() - point3.getY();

        System.out.println("Delta x 1-2: " + deltaX1To2);
        System.out.println("Delta y 1-2: " + deltaY1To2);

        System.out.println("Delta x 1-3: " + deltaX1To3);
        System.out.println("Delta y 1-3: " + deltaY1To3);

        System.out.println("Delta x 2-3: " + deltaX2To3);
        System.out.println("Delta y 2-3: " + deltaY2To3);

        //47 - 13 = 34
        //30 - 36 = -6

        //26 + 34 = 60
        //14 + -6 = 8

        System.out.println("Point on alleged 2026 coords: " + mainMap[14][26]);
    }

    public Point getCoordsOfLight(int id) {
        Light light = lightsById.get(id);

        return light.getCoords();
    }

    private HashMap<Integer, Light> buildRelationList(List<String> instructions) {
        HashMap<Integer, Light> lightById = new HashMap<>();

        for (String instruction : instructions) {
            String[] parts = instruction.split("-");

            int id = Integer.parseInt(parts[0]);

            String[] lights = parts[1].split(",");

            List<Integer> relationships = new ArrayList<>();

            for (String lightStr : lights) {
                int secondaryId = Integer.parseInt(lightStr);

                relationships.add(secondaryId);

                Light secondaryLight = lightById.get(secondaryId);
                if (secondaryLight == null)
                    lightById.put(secondaryId, new Light(secondaryId, id));
                else
                    secondaryLight.addToRelationships(id);
            }

            Light primaryLight = lightById.get(id);
            if (primaryLight == null)
                lightById.put(id, new Light(id, relationships));
            else
                primaryLight.addListToRelationships(relationships);
        }

        return lightById;
    }

    private Light[][] mapAll(HashMap<Integer, Light> lightsById) {
        Light[] corners = getCorners(lightsById);

        Light[][] map = initFirstTwoRows(lightsById, corners[1]);

        for (int i = 2; i < map.length; i++) {
            initRow(lightsById, map, i, i-1);
        }

        return map;
    }

    private Light[][] initFirstTwoRows(HashMap<Integer, Light> lightsById, Light firstCorner) {

        int length = (int) Math.sqrt(lightsById.size());
        Light[][] map = new Light[length][length];
        map[0][0] = firstCorner;
        firstCorner.setCoords(new Point(0, 0));

        Light previousLight = firstCorner;
        Light currentLight = firstCorner;

        Light nextLight = null;
        int x = 0;
        while (x < length) {
            if (currentLight.getAmountOfRelationships() == 2 && x == 0) {
                nextLight = lightsById.get(currentLight.getRelationships().get(1));
                map[0][x+1] = nextLight;
                nextLight.setCoords(new Point(x+1, 0));

                Light light2 = lightsById.get(currentLight.getRelationships().get(0));
                map[1][x] = light2;
                light2.setCoords(new Point(x, 1));;

                previousLight = currentLight;
                currentLight = nextLight;
                x++;
                continue;
            } else if (currentLight.getAmountOfRelationships() == 2 && x > 0) {
                for (int relLightId : currentLight.getRelationships()) {
                    Light relLight = lightsById.get(relLightId);

                    if (relLight.isMapped()) continue;

                    map[1][x] = relLight;
                    relLight.setCoords(new Point(x, 1));
                }
                break;
            }

            for (int relatedId : currentLight.getRelationships()) {
                Light relatedLight = lightsById.get(relatedId);

                switch (relatedLight.getAmountOfRelationships()) {
                    case 4 -> {
                        if (relatedLight.isMapped()) continue;
                        if (relatedLight.equals(previousLight)) continue;

                        map[1][x] = relatedLight;
                        relatedLight.setCoords(new Point(x, 1));
                    }
                    case 2, 3 -> {
                        if (relatedLight.isMapped()) continue;
                        if (relatedLight.equals(previousLight)) continue;

                        map[0][x+1] = relatedLight;
                        relatedLight.setCoords(new Point(x+1, 0));

                        nextLight = relatedLight;
                    }
                }
            }

            previousLight = currentLight;
            currentLight = nextLight;
            x++;
        }

        return map;
    }

    private void initRow(HashMap<Integer, Light> lightsById, Light[][] map, int targetRow, int referenceRow) {
        int x = 0;

        while (x < map[targetRow].length) {
            Light referenceLight = map[referenceRow][x];

            for (int relLightId : referenceLight.getRelationships()) {
                Light relatedLight = lightsById.get(relLightId);

                if (relatedLight.isMapped()) continue;

                map[targetRow][x] = relatedLight;
                relatedLight.setCoords(new Point(x, targetRow));
            }

            x++;
        }
    }

    private Light[] getCorners(HashMap<Integer, Light> lightsById) {
        Light[] corners = new Light[4];

        int i = 0;
        for (Light light : lightsById.values()) {
            if (light.getAmountOfRelationships() != 2) continue;

            corners[i] = light;
            i++;
        }

        return corners;
    }

    private Light findCenter() {
        int y = mainMap.length / 2;
        int x = mainMap[0].length / 2;

        return mainMap[y][x];
    }
}