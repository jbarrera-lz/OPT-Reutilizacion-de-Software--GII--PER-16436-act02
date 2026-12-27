package telescopio_clase;

public class AdaptadorAcutalesAMesonios extends LocalizadorAcutal implements LocalizadorMesonesio {
    @Override
    public final void ubicarPlanares(){
        System.out.println(
            "Localizador Mesonesio: inicio de ubicación de planares ===================>"
        );

        ajustarGammas();
        System.out.println(
            "Localizador Mesonesio: Ajuste de los parámetros gammas ajustados para completar los planares con alfas"
        );
        ajustarAlfas();
        
        System.out.println(
            "<=================== Localizador Mesonesio: fin de ubicación de planares"
        );
    }

    @Override
    public final void ubicarGranulos(){
        System.out.println(
            "Localizador Mesonesio: inicio de ubicación de granulos ===================>"
        );

        ajustarAlfas();
        System.out.println(
            "Localizador Mesonesio: Ajuste de los parámetros gammas ajustados para completar los gránulos"
        );

        System.out.println(
            "<=================== Localizador Mesonesio: fin de ubicación de granulos"
        );
    }

    @Override
    public final void ubicarSemicuantos(){
        System.out.println(
            "Localizador Mesonesio: inicio de ubicación de semicuantos ===================>"
        );

        ajustarGammas();
        System.out.println(
            "Localizador Mesonesio: Ajuste de los parámetros gammas ajustados para completar los semicuantos"
        );
        System.out.println(
            "<=================== Localizador Mesonesio: fin de ubicación de semicuantos"
        );
    }
}
