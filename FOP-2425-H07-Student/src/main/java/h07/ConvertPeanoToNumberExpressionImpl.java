package h07;

import h07.Peano.PeanoNumberExpression;
import h07.Peano.Successor;
import h07.Peano.Zero;

public class ConvertPeanoToNumberExpressionImpl implements ConvertPeanoToNumberExpression {
    @Override
    public NumberExpression convert (PeanoNumberExpression n){
        return ()->{
            if (n.evaluate() instanceof Zero){
                return 0;
            }
            PeanoNumberExpression n2=()-> ((Successor)(n.evaluate())).predecessor;
            return ((convert(n2)).evaluate())+1;
        };
    }

}
