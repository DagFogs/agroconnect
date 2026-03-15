public class Main {

    public static void main(String[] args) {
        CropService cropService = new CropService();
        Crop crop = cropService.createNewCrop("Arroz");
        crop.addTip(new Tip("Geralmente em terras umidas."));
        crop.addTip(new Tip("Usar fertilizantes especializados."));
        crop.addTip(new Tip("Realizar rotação de culturas para manter a saúde do solo."));
        
        System.out.println("Cultura: " + crop.getName());
        System.out.println("Dicas:");
        for (Tip tip : crop.listTips()) {
            System.out.println("- " + tip.getDescription());

        }
    }
}