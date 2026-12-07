package org.example;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@ComponentScan(basePackages = "org.example")
@EnableAspectJAutoProxy(proxyTargetClass = true)//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Site site = new Site();
        site.setNom("Casa");
        site.setTypeSite(TypeSite.Depot);

        Site site2 = new Site();
        site.setNom("Casa");
        site.setTypeSite(TypeSite.CentreTri);

        Site site3 = new Site();
        site.setNom("Casa");
        site.setTypeSite(TypeSite.Relais);

        Trancon trancon = new Trancon(site,site2,12);
        trancon.setTarifStrategy(new TarifStandard());
        Trancon trancon2 = new Trancon(site2,site3,10);
        trancon.setTarifStrategy(new TarifOption());

        Colis colis = new Colis("1",12);

        Expedition expedition = new Expedition();
        expedition.setColis(colis);
        expedition.addTrancon(trancon);
        //expedition.addTrancon(trancon2);
        System.out.println("cout "+ expedition.estimerCout());


        AdapterCalculateur adapterCalculateur =new AdapterCalculateur();
        adapterCalculateur.setAncienCalculateur(new AncienCalculateurConcret());

        trancon2.setTarifStrategy(adapterCalculateur);
        System.out.println("cout "+ expedition.estimerCout());



        ApplicationContext context =
                new AnnotationConfigApplicationContext(Main.class);


        TarifStrategy strategy = context.getBean(TarifStrategy.class);
        strategy.calculertarif(10,40);




        expedition.expedier();
        System.out.println("Etat : " + expedition.getEtat());


        expedition.confirmerLivraison();
        System.out.println("Etat : " + expedition.getEtat());


        try {
            expedition.addTrancon(trancon);
        } catch (RuntimeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }


    }
}