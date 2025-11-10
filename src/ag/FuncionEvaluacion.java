/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ag;

import org.jgap.FitnessFunction;
import org.jgap.IChromosome;

/**
 *
 * @author P3E002-B
 */
public class FuncionEvaluacion extends FitnessFunction{

    @Override
    protected double evaluate(IChromosome ic) {
        
        int x0 = (int)ic.getGene(0).getAllele();
        int x1 = (int)ic.getGene(1).getAllele();
        int x2 = (int)ic.getGene(2).getAllele();
        int x3 = (int)ic.getGene(3).getAllele();
        int x4 = (int)ic.getGene(4).getAllele();
        
        int y0 = (int)ic.getGene(5).getAllele();
        int y1 = (int)ic.getGene(6).getAllele();
        int y2 = (int)ic.getGene(7).getAllele();
        int y3 = (int)ic.getGene(8).getAllele();
        int y4 = (int)ic.getGene(9).getAllele();
        
        String vX = x1+""+x2+""+x3+""+x4;
        String vY = y1+""+y2+""+y3+""+y4;        
        int vXentero = (Integer.parseInt(vX,2));
        int vYentero = (Integer.parseInt(vY,2));
        if (x0 == 0){
            vXentero = -vXentero;
        }
        if (y0 == 0){
            vYentero = -vYentero;
        }        
        return 450-((vXentero*vXentero)+(vYentero*vYentero));//f(x) = ?
    }
    
}
