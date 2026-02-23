import controle.UsuarioControle;
import controle.EventoControle;
import tela.MenuPrincipal;

public class Main {
    public static void main(String[] args) {
        // 1. Instancia dos controladores "xCtrl" (eles carregarão os arquivos .txt e .data)
        UsuarioControle uCtrl = new UsuarioControle();
        EventoControle eCtrl = new EventoControle();
        
        // 2. Passar AMBOS para o MenuPrincipal (Injeção de Dependência)
        // Passar uCtrl E eCtrl
        MenuPrincipal menu = new MenuPrincipal(uCtrl, eCtrl);
        
        // 3. Iniciar o loop do programa
        menu.exibir();
    }
}