

public class Player {
    private String name;
    private Color color;
    private boolean active;
    private boolean isPc;

    public Player(Color color, boolean pc) {
        this.color = color;
        this.active = color == Color.RED;
        this.isPc = pc;
        this.name = (color == Color.RED) ? "player RED" : "player BLUE";
    }

    public Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Color getColor() {
        return color;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isPc() {
        return isPc;
    }

    public void setName(String name) {
        this.name = name;
    }
}
