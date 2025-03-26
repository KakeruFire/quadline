package mechanic;

class TeleporterSide extends Side {
    public TeleporterSide(int label, Form parentForm) {
        super(label, parentForm);
    }
    
    @Override
    public void onBlackLineEnter(BlackLine blackLine) {
        if (getConnectedSide() != null) {
            blackLine.moveTo(getConnectedSide().getNext());
        }
    }
}