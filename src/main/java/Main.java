import javax.swing.JOptionPane;
import model.Media;

public class Main {

    public static void main(String[] args) {
        //declara a instância ao objeto.
        Media x = new Media();
        
        x.setA(Double.parseDouble(JOptionPane.showInputDialog("Digite sua primeira nota: ")));
        x.setB(Double.parseDouble(JOptionPane.showInputDialog("Digite sua segunda nota: ")));
        x.setC(Double.parseDouble(JOptionPane.showInputDialog("Digite sua terceira nota: ")));
        
        JOptionPane.showMessageDialog(null, "Sua média foi:" + x.getMedia());
        
        if(x.getMedia()>=7){
            JOptionPane.showMessageDialog(null, "Aprovado!");
            
        }else {
            JOptionPane.showMessageDialog(null, "Reprovado!");
        }
    }
}
