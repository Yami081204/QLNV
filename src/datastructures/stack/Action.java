package datastructures.stack;

import model.Employee;

public class Action {

    public enum ActionType {
        ADD, DELETE, UPDATE
    }

    private ActionType type;
    private Employee before;  // trạng thái trước
    private Employee after;   // trạng thái sau

    public Action(ActionType type, Employee before, Employee after) {
        this.type = type;
        this.before = before;
        this.after = after;
    }

    public ActionType getType() { return type; }
    public Employee getBefore() { return before; }
    public Employee getAfter() { return after; }
}