/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ag;

import org.jgap.Chromosome;
import org.jgap.Configuration;
import org.jgap.Gene;
import org.jgap.Genotype;
import org.jgap.IChromosome;
import org.jgap.InvalidConfigurationException;
import org.jgap.impl.DefaultConfiguration;
import org.jgap.impl.IntegerGene;

/**
 *
 * @author P3E002-B
 */
public class ConfiguracionGenetica {
    public void configuracion(int tamanioCromosoma, int tamanioPoblacion, int iteracion, int evoluacion){
        try {
            Configuration configuration = new DefaultConfiguration();
            FuncionEvaluacion fitnessFun = new FuncionEvaluacion();
            try {
                configuration.setFitnessFunction(fitnessFun);
            } catch (InvalidConfigurationException ex) {
                System.getLogger(ConfiguracionGenetica.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
            Gene[]exampleGenes = genExample(tamanioCromosoma, configuration);
            IChromosome iChromosome = new Chromosome(configuration, exampleGenes);
            configuration.setSampleChromosome(iChromosome);
            configuration.setPopulationSize(tamanioPoblacion);
            Genotype poblacion = Genotype.randomInitialGenotype(configuration);
            evolucionar(poblacion, iteracion, evoluacion);
            
            
        } catch (InvalidConfigurationException ex) {
            System.getLogger(ConfiguracionGenetica.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }        
    }
    
    private void evolucionar(Genotype poblacion, int iteracion, int evoluacion){
        for (int i = 0; i < iteracion; i++) {
            imprimirPoblacion(poblacion.getChromosomes());
            poblacion.evolve(evoluacion);
            System.out.println("--------El mejor Individuo por generacion:-------");
            imprimirIndividuo(poblacion.getFittestChromosome());
        }
        System.out.println("--------El mejor Individuo:-------");
        imprimirIndividuo(poblacion.getFittestChromosome());
    }
    private void imprimirPoblacion(IChromosome[] ic){
        System.out.println("------Poblacion------");
        for (IChromosome iChromosome : ic) {
            imprimirIndividuo(iChromosome);
        }
        System.out.println("---------------");
    }
    private void imprimirIndividuo(IChromosome ic){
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
        System.out.println("("+vXentero+","+vYentero+")");
    }
    private Gene[] genExample(int tamanio, Configuration config){
        Gene[] genes = new Gene[tamanio];
        for (int i = 0; i < tamanio; i++) {
            try {
                genes[i] = new IntegerGene(config, 0, 1);
            } catch (InvalidConfigurationException ex) {
                System.getLogger(ConfiguracionGenetica.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
            
        }
        return  genes;
    }
    
}
