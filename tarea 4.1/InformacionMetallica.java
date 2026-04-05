
import java.util.Scanner;
public class InformacionMetallica {
    
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner (System.in)) {
            String Album;

            System.out.println("Ingresa el Albúm de Metállica del que quieras información (Kill em All, Ride the Lightning, Master of Puppets, And justice for all, Black Album, Load, Reload, St. Anger, Death Magnetic, Hardwired to self destruct, 72 Seasons");
            Album = teclado.nextLine();

            switch (Album) {
                case "Kill em all" :
                     System.out.println("Kill 'Em All es el álbum debut de estudio de la banda estadounidense de thrash metal Metallica, lanzado el 25 de julio de 1983 por Megaforce Records. Fue un disco fundamental que sentó las bases del thrash metal, caracterizado por su velocidad, riffs agresivos y solos frenéticos. Aunque tuvo ventas iniciales modestas, hoy es considerado un clásico, certificado tres veces platino. ");
                    break;

                case "Ride the Lightning" : 
                 System.out.println("\"Ride the Lightning\" es el segundo álbum de estudio de Metallica, lanzado el 27 de julio de 1984. Es considerado un clásico del thrash metal que marcó un avance musical y técnico hacia el metal progresivo, con letras más profundas y complejas. El álbum, certificado 6 veces platino, consolidó a la banda gracias a temas icónicos como «For Whom the Bell Tolls» y «Fade to Black»");

                 break;
                case "Master of Puppets" : 
                 System.out.println("Master of Puppets (1986) es el tercer álbum de estudio de Metallica, considerado una obra maestra del thrash metal y el último trabajo con el bajista Cliff Burton. Grabado en Copenhague, presenta letras sobre manipulación (drogas, guerra) con un sonido maduro y complejo, consolidándolos como leyendas del metal.");

                 break;

                case "And justice for all" : 
                 System.out.println("...And Justice for All» es el cuarto álbum de estudio de la banda estadounidense de thrash metal Metallica, lanzado el 25 de agosto de 1988. Fue el primer álbum de estudio con el bajista Jason Newsted. Reconocido por sus canciones complejas, largas y líricas de protesta social, destaca por la casi total ausencia de sonido de bajo en la mezcla final.");


                 break;
                case "Black Album" : 
                 System.out.println("El Black Album (titulado Metallica), lanzado el 12 de agosto de 1991, es el quinto álbum de estudio de Metallica, producido por Bob Rock. Marcó un cambio de estilo del thrash metal a un sonido hard rock más comercial y directo, convirtiéndose en el disco más exitoso de la banda con más de 30 millones de copias vendidas mundialmente.");


                 break;
                case "Load" : 
                 System.out.println("Load (1996) es el sexto álbum de estudio de Metallica, marcando un cambio drástico de sonido hacia el hard rock, blues rock y rock alternativo. Fue un éxito comercial masivo (número uno en Billboard), pero generó controversia por su estilo menos \"thrash\" y un cambio de imagen de la banda. ");


                 break;
                case "Reload" : 
                 System.out.println("ReLoad es el séptimo álbum de estudio de Metallica, lanzado el 18 de noviembre de 1997. Actuó como compañero de Load (1996), con un sonido hard rock/heavy metal más melódico, sureño y experimental. Debutó en el número uno del Billboard 200 y cuenta con éxitos como \"The Memory Remains\", \"Fuel\" y \"The Unforgiven II\". ");


                 break;
                case "St. Anger" : 
                 System.out.println("St. Anger es el octavo álbum de estudio de Metallica, lanzado el 5 de junio de 2003 por Elektra Records. Es conocido por ser el trabajo más crudo, controvertido y experimental de la banda, influenciado por el nu metal y el metal alternativo, sin solos de guitarra y con un sonido característico de tarola (caja) de Lars Ulrich.");



                 break;

                case "Death Magnetic" : 
                 System.out.println("Death Magnetic (2008) es el noveno álbum de estudio de Metallica, marcando un regreso a sus raíces thrash metal con estructuras complejas y riffs pesados, producido por Rick Rubin. Fue el primero con el bajista Robert Trujillo y aclamado por revitalizar el sonido de la banda tras el controvertido St. Anger");


                 break;
                case "Harwired to self destruct" : 
                 System.out.println("Hardwired... to Self-Destruct es el décimo álbum de estudio de Metallica, lanzado el 18 de noviembre de 2016 como un disco doble a través de su sello Blackened Recordings. Producido por Greg Fidelman, marcó un regreso al estilo thrash metal más rápido de la banda, siendo su primer disco de estudio en ocho años desde Death Magnetic. ");


                 break;
                case "72 Seasons" : 
                 System.out.println("72 Seasons es el undécimo álbum de estudio de Metallica, lanzado el 14 de abril de 2023. Producido por Greg Fidelman, este álbum de 77 minutos aborda la formación de la personalidad durante los primeros 18 años de vida (72 estaciones de 3 meses), explorando la lucha entre la luz y la oscuridad, y cómo superar los traumas de la infancia. ");
                default:
                     System.out.println("No existe ese album");

                     break;
            }
        }
       
}
}


