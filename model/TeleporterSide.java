package model;

/**
 * Représente un côté spécial qui téléporte la BlackLine vers un autre côté connecté.
 */
class TeleporterSide extends Side {

    /**
     * Crée un TeleporterSide avec un label donné.
     *
     * @param label       index du côté
     * @param parentForm  forme parente
     */
    public TeleporterSide(int label, Form parentForm) {
        super(label, parentForm);
    }

    /**
     * Lorsqu'une BlackLine entre sur ce côté, elle est téléportée vers le côté connecté suivant.
     *
     * @param blackLine ligne noire entrant
     */
    @Override
    public void onBlackLineEnter(BlackLine blackLine) {
        if (getConnectedSide() != null) {
            blackLine.moveTo(getConnectedSide().getNext());
        }
    }
}