import java.util.ArrayList;

public class Warehouse {
    ArrayList<Zone> zones;
    ArrayList<Pest> pestTypes;
    ArrayList<Pest> activePests;
    int money;
    int day;
    int dailyRent;
    boolean gameOver;
    String lastEvent;

    Warehouse() {
        zones = new ArrayList<>();
        zones.add(new Zone(1, "Продукты"));
        zones.add(new Zone(2, "Стройматериалы"));
        zones.add(new Zone(3, "Мыло"));
        zones.add(new Zone(4, "Одежда"));

        pestTypes = new ArrayList<>();
        pestTypes.add(new Rat());
        pestTypes.add(new Mouse());
        pestTypes.add(new Cockroach());
        pestTypes.add(new Moth());

        activePests = new ArrayList<>();
        money = 100;
        day = 1;
        dailyRent = 20;
        gameOver = false;
        lastEvent = "";
    }

    void nextDay() {
        if (gameOver) return;
        day = day + 1;
        money += dailyRent;

        //Появляются вредители
        StringBuilder events = new StringBuilder();
        for (Pest p : pestTypes) {
            if (Math.random() < p.probability) {
                activePests.add(p);
                events.append("Появились ").append(p.name).append(". ");
            }
        }

        for (Pest p : activePests) {
            for (Zone z : zones) {
                if (p.affectedResources.contains(z.resource)) {
                    z.increaseDamage((int)(Math.random() * 5));
                }
            }
        }

        //Уничтожение зон
        for (Zone z : zones) {
            if (z.isDestroyed()) {
                gameOver = true;
                events.append("Зона ").append(z.id).append(" уничтожена. Игра окончена.");
                break;
            }
        }
        lastEvent = events.toString();
        if (lastEvent.isEmpty()) lastEvent = "Вредителей за день не обнаружено.";
    }

    void usePoison() {
        if (gameOver) return;
        if (money >= 50) {
            money -= 50;
            activePests.clear();
            lastEvent = "Отрава уничтожила вредителей.";
        } else {
            lastEvent = "Недостаточно денег для покупки отравы.";
        }
    }

    void useTrap() {
        if (gameOver) return;
        if (money < 20) {
            lastEvent = "Недостаточно денег для капкана.";
            return;
        }
        money -= 20;
        //Капкан - только крысы и мыши
        ArrayList<Pest> rodents = new ArrayList<>();
        for (Pest p : activePests) {
            if (p.name.equals("Крысы") || p.name.equals("Мыши")) {
                rodents.add(p);
            }
        }
        if (rodents.isEmpty()) {
            lastEvent = "Нет грызунов для капкана.";
        } else {
            activePests.removeAll(rodents);
            StringBuilder sb = new StringBuilder("Капкан поймал: ");
            for (Pest p : rodents) {
                sb.append(p.name).append(" ");
            }
            lastEvent = sb.toString();
        }
    }

    void useUltrasound() {
        if (gameOver) return;
        if (money < 30) {
            lastEvent = "Недостаточно денег для ультразвука.";
            return;
        }
        money -= 30;
        //Ультразвук - крысы, мыши, тараканы
        ArrayList<Pest> removed = new ArrayList<>();
        for (Pest p : activePests) {
            if (p.name.equals("Крысы") || p.name.equals("Мыши") || p.name.equals("Тараканы")) {
                removed.add(p);
            }
        }
        if (removed.isEmpty()) {
            lastEvent = "Некого изгонять ультразвуком.";
        } else {
            activePests.removeAll(removed);
            StringBuilder sb = new StringBuilder("Ультразвук изгнал: ");
            for (Pest p : removed) {
                sb.append(p.name).append(" ");
            }
            lastEvent = sb.toString();
        }
    }

    ArrayList<Zone> getZones() { return zones; }
    ArrayList<Pest> getActivePests() { return activePests; }
    int getMoney() { return money; }
    int getDay() { return day; }
    int getDailyRent() { return dailyRent; }
    boolean isGameOver() { return gameOver; }
    String getLastEvent() { return lastEvent; }
}