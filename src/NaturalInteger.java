import javax.swing.*;

public class NaturalInteger {

    private int positiveNumber;

    public NaturalInteger(int positiveNumber) {
        if (positiveNumber < 0){
            throw new NegativeNumberException("enter a positve number" , positiveNumber);
        }
        this.positiveNumber = positiveNumber;
    }

    public int getPositiveNumber() {
        return positiveNumber;
    }

    public void setPositiveNumber(int positiveNumber) {
        if (positiveNumber < 0)
        {
            throw new NegativeNumberException("please enter an positive number" , positiveNumber);
        }
        this.positiveNumber = positiveNumber;
    }

    public int decramentTheNumber()
    {
        if (positiveNumber == 0) {
            throw new NegativeNumberException("Cannot decrement below zero");
        }
        positiveNumber--;
        return positiveNumber;
    }

    public int decramentTheNumberByurChoice(int number)
    {
        if(positiveNumber == 0)
        {
            throw new NegativeNumberException("Cannot decrement below zero" , number);
        }
        if(positiveNumber - number < 0)
        {
            throw new NegativeNumberException("Cannot decrement below zero" , number);
        }
        positiveNumber = positiveNumber - number;
        return positiveNumber;
    }
}
