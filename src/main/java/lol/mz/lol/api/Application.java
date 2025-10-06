package lol.mz.lol.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import lol.mz.lol.api.entity.Aldea;
import lol.mz.lol.api.entity.Pj;
import lol.mz.lol.api.entity.Poder;


@SpringBootApplication
@EnableJpaRepositories(basePackages = "lol.mz.lol.repository")
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
		Poder p1 = new Poder("Shuriken de afeitar", 3250);
		Poder p2 = new Poder("Portador del anochecer", 2500);
		Aldea a1 = new Aldea("Jonia");
		Aldea a2 = new Aldea("Desconocido");
		Pj pj1 = new Pj("Zed","Humano magicamente alterado", 3500,"", a1,p1 );
		Pj pj2 = new Pj("Nocturne","Desconocido", 4600,"", a2,p2 );
		
		System.out.println(pj1.getNombre()+" "+pj1.getvida()+" "+pj1.getAldea().getNombre()+" "+pj1.getPoder().getNombre());
		System.out.println(pj2.getNombre()+" "+pj2.getvida()+" "+pj2.getAldea().getNombre()+" "+pj2.getPoder().getNombre());

		do {
			System.out.println("Empieza atacando "+pj1.getNombre());
			pj2.setvida((int) (pj2.getvida()-pj1.getPoder().getataque()));
			System.out.println(pj1.getNombre()+" lanzo "+pj1.getPoder().getNombre()+ " y le bajo "+pj1.getPoder().getataque()+ " dejandoló a "+pj2.getvida());
			
		if (pj2.getvida() < 0) {
			System.out.println("Gano " + pj1.getvida() + "por OneShot");	
			return;
		} 
		
		
			System.out.println("Ahora le toca a "+pj2.getNombre());
			pj1.setvida((int) (pj1.getvida()-pj2.getPoder().getataque()));
			System.out.println(pj2.getNombre()+" lanzo "+pj2.getPoder().getNombre()+ " y le bajo "+pj2.getPoder().getataque()+ " dejandoló a "+pj1.getvida());	
			
		} while (pj1.getvida() > 0 && pj2.getvida() > 0);
		
		if(pj1.getvida() <= 0 && pj2.getvida() <= 0){
		    System.out.println("Fue un empate");
		} else if(pj1.getvida() <= 0){
		    System.out.println("Ganó " + pj2.getNombre());
		} else {
		    System.out.println("Ganó " + pj1.getNombre());
		}
	}
	

}

