package h07.Peano;

public class PeanoAddExpression implements PeanoArithmeticExpression{

    @Override
    public PeanoNumberExpression evaluate(PeanoNumberExpression a, PeanoNumberExpression b) {
        return () -> {
            if (b.evaluate() instanceof Zero){
                return a.evaluate();
            }
            NaturalNumber predecessor= ((Successor)(b.evaluate())).predecessor;
            PeanoNumberExpression pred = ()-> predecessor;
            return new Successor((evaluate(a,pred).evaluate()));
        };
    }



}
