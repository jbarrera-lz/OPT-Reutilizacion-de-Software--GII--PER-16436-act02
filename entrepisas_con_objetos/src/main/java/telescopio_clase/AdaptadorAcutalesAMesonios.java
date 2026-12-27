package telescopio_clase;

public class AdaptadorAcutalesAMesonios extends LocalizadorMesonesio {

    // Attributes
    private LocalizadorAcutal loc_;

    public void AdaptadorAcutalesAMesonios() {
        this.loc_ = new LocalizadorAcutal();
    }

    @Override
    public final void ubicarPlanares(){
        System.out.println(
            "Localizador Mesonesio: inicio de ubicación de planares ===================>"
        );

        this.loc_.ajustarGammas();
        super.ubicarPlanares();
        this.loc_.ajustarAlfas();
        
        System.out.println(
            "<=================== Localizador Mesonesio: fin de ubicación de planares"
        );
    }

    @Override
    public final void ubicarGranulos(){
        System.out.println(
            "Localizador Mesonesio: inicio de ubicación de granulos ===================>"
        );

        this.loc_.ajustarAlfas();
        super.ubicarGranulos();
        System.out.println(
            "<=================== Localizador Mesonesio: fin de ubicación de granulos"
        );
    }

    @Override
    public final void ubicarSemicuantos(){
        System.out.println(
            "Localizador Mesonesio: inicio de ubicación de semicuantos ===================>"
        );

        this.loc_.ajustarGammas();
        super.ubicarSemicuantos();
        System.out.println(
            "<=================== Localizador Mesonesio: fin de ubicación de semicuantos"
        );
    }
}
