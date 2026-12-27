package telescopio_clase;

public class Cliente 
{
    public static void main( String[] args )
    {
        System.out.println(
            "------------------- INICIO ENTREPRISAS -------------------\n"
        );

        AdaptadorAcutalesAMesonios adapter = new AdaptadorAcutalesAMesonios();
        adapter.ubicarGranulos();
        adapter.ubicarPlanares();
        adapter.ubicarSemicuantos();

        System.out.println(
            "\n------------------- FIN ENTREPRISAS -------------------"
            
        );
    }
}
