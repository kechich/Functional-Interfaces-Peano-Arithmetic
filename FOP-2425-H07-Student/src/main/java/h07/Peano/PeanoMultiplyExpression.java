package h07.Peano;

import java.beans.Expression;

public class PeanoMultiplyExpression implements PeanoArithmeticExpression{

@Override
    public PeanoNumberExpression evaluate(PeanoNumberExpression a, PeanoNumberExpression b) {
        return () -> {
            if (b.evaluate() instanceof Zero){
                return b.evaluate();
            };
            NaturalNumber p = ((Successor)(b.evaluate())).predecessor;
            PeanoNumberExpression p1=()->p;
            PeanoAddExpression add= new PeanoAddExpression();
            return add.evaluate(a,evaluate(a,p1)).evaluate();
        };
    }
}
