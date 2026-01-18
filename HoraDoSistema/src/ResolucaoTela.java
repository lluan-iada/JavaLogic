import java.awt.*;

public class ResolucaoTela {
    public static void main (String[] args){
        Toolkit tk = Toolkit.getDefaultToolkit();
        Dimension d = tk.getScreenSize();
        System.out.print("A resolução da máquina é: " +d.width + "x" +d.height);
    }
}
