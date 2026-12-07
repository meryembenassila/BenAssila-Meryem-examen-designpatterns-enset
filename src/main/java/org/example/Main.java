package org.example;


import org.springframework.boot.autoconfigure.web.WebProperties;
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
//Strategy
        Expedition expedition = new Expedition();
        expedition.setColis(colis);
        expedition.addTrancon(trancon);
        //expedition.addTrancon(trancon2);
        System.out.println("cout "+ expedition.estimerCout());

//Adaptateur
        AdapterCalculateur adapterCalculateur =new AdapterCalculateur();
        adapterCalculateur.setAncienCalculateur(new AncienCalculateurConcret());

        trancon2.setTarifStrategy(adapterCalculateur);
        System.out.println("cout "+ expedition.estimerCout());

//Log Aspect

        ApplicationContext context =
                new AnnotationConfigApplicationContext(Main.class);


        TarifStrategy strategy = context.getBean(TarifStrategy.class);
        strategy.calculertarif(10,40);



// Design Pattern Etat

      /*  expedition.expedier();
        System.out.println("Etat : " + expedition.getEtat());


        expedition.confirmerLivraison();
        System.out.println("Etat : " + expedition.getEtat());


        try {
            expedition.addTrancon(trancon);
        } catch (RuntimeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }*/


        // security aspect
        try {
            System.out.println("Securité entré");
            SecurityContext.authenticate("root", "1234", new String[]{"AGENT"});
            Expedition expedetion1  = context.getBean(Expedition.class);

            expedetion1.setColis(colis);
            expedetion1.addTrancon(trancon);

            expedetion1.expedier();
            System.out.println("Etat : " + expedition.getEtat());

            expedetion1.confirmerLivraison();
            System.out.println("Etat : " + expedition.getEtat());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


//Decorateur Design Pattern


        Trancon trancon1 = new Trancon(site,site2,12);
       TarifStrategy tarifStrategy = new TarifStandard();

        tarifStrategy = new OptionManutention(tarifStrategy);
        tarifStrategy = new OptionSuivi(tarifStrategy);
        trancon1.setTarifStrategy(tarifStrategy);

        Expedition expedition1 =new Expedition();
        expedition1.addTrancon(trancon1);
        Colis colis1 = new Colis("1",12);
        expedition1.setColis(colis1);

        System.out.println("cout "+ expedition1.estimerCout());





    }
}