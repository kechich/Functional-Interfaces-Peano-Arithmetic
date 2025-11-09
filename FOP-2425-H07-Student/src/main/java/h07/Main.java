package h07;

import h07.Peano.*;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.util.function.IntPredicate;

import static org.tudalgo.algoutils.student.Student.crash;

/**
 * Main entry point in executing the program.
 */
public class Main {
    /**
     * Main entry point in executing the program.
     *
     * @param args program arguments, currently ignored
     */
    public static void main(String[] args) {
        testHeader("Multiplication Table");
        numberExpressionMultiplicationTableTests();

        testHeader("Peano Number Expressions");
        peanoNumberExpressionTests();

        testHeader("Filter, Fold, Map");
        filterFoldMapTests();
    }

    @DoNotTouch
    private static void testHeader(String testName) {
        System.out.println("-----------------------------------");
        System.out.println("Running test: " + testName);
        System.out.println("-----------------------------------");
    }

    @DoNotTouch
    private static void numberExpressionMultiplicationTableTests() {
        // TODO: H2.2 - uncomment to test
        int lowerBound = 1;
        int upperBound = 10;
        NumberExpression[] multiplicationTable = NumberExpressionFactory.multiplicationTable(lowerBound, upperBound);

        for (int i = lowerBound; i <= upperBound; i++) {
            for (int j = lowerBound; j <= upperBound; j++) {
                System.out.printf("| %4s ", multiplicationTable[(i - lowerBound) * (upperBound - lowerBound + 1) + (j - lowerBound)].evaluate());
            }
            System.out.println("|");
        }
    }

    private static final NaturalNumber THREE = new Successor(new Successor(new Successor(new Zero())));
    private static final NaturalNumber SEVEN = new Successor(new Successor(new Successor(new Successor(new Successor(new Successor(new Successor(new Zero())))))));

    @StudentImplementationRequired
    private static void peanoNumberExpressionTests() {
         // TODO: H3.3 - remove if implemented
        PeanoNumberExpression t1= ()->THREE;
        PeanoNumberExpression s1= ()->SEVEN;
        PeanoAddExpression add= new PeanoAddExpression();
        PeanoMultiplyExpression multiply= new PeanoMultiplyExpression();
        PeanoNumberExpression sum= add.evaluate(t1,s1);
        PeanoNumberExpression mul= multiply.evaluate(t1,s1);
        ConvertPeanoToNumberExpressionImpl c= new ConvertPeanoToNumberExpressionImpl();
        System.out.println((c.convert(mul)).evaluate());
    }

    @StudentImplementationRequired
    private static void filterFoldMapTests() {
        NumberExpression[] multiplicationTable = NumberExpressionFactory.multiplicationTable(1, 10);
        IntPredicate a= x-> x % 3==0;
        multiplicationTable=NumberExpressionFactory.filter(multiplicationTable,a);


//        System.out.println(Arrays.toString(multiplicationTable));
        PeanoNumberExpression[] tab= new PeanoNumberExpression[multiplicationTable.length];
        tab= PeanoNumberExpressionFactory.fromNumberExpressions(multiplicationTable);
        PeanoArithmeticExpression PeanoAddExpression=new PeanoAddExpression();
        NaturalNumber z= new Zero();
        PeanoNumberExpression p=()->z;
        PeanoNumberExpression ab=PeanoNumberExpressionFactory.fold(tab, p,PeanoAddExpression);
        ConvertPeanoToNumberExpressionImpl c= new ConvertPeanoToNumberExpressionImpl();
        System.out.println(c.convert(ab).evaluate());
    }
}
