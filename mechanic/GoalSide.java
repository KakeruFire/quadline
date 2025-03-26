package mechanic;

class GoalSide extends Side {
    public GoalSide(int label, Form parentForm) {
        super(label, parentForm);
    }
    
    @Override
    public void onBlackLineEnter(BlackLine blackLine) {
        System.out.println("BlackLine a atteint un Goal!");
    }
}