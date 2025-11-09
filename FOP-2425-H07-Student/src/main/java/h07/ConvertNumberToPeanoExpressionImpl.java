package h07;

import h07.Peano.PeanoNumberExpression;
import h07.Peano.Successor;
import h07.Peano.Zero;

public class ConvertNumberToPeanoExpressionImpl implements ConvertNumberToPeanoExpression {
    @Override
    public PeanoNumberExpression convert(NumberExpression n){
        return ()->{
            if(n.evaluate()==0){
                return (new Zero());
            }
            NumberExpression n2=()-> (n.evaluate()-1);
            return new Successor((convert(n2)).evaluate());
        };

    }
}
