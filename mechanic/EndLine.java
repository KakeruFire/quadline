package mechanic;

public class EndLine {
    private Side side;

    public EndLine(Side endSide) {
        this.side = endSide;
        endSide.setEndLine(this);
    }

    public void setSide(Side side) {
        this.side = side;
    }

    public Side getSide() {
        return side;
    }
}
