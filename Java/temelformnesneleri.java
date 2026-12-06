import javax.swing.JFrame;
import javax.swing.border.tmptyBorder;
import java.awt.*;

public class temelformnesneleri extends Jframe {

//metodlara daha kolay erişebilmek için form nesneleri tanımlanır.
private JTextField txtUrunAdi;
private JTextField txtFiyat;
private JTextLabel lblSonuc;

public temelformnesneleri() {

    setTitle("Form örnekleri TextField-Label-Button");
    setSize(420, 260);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    //panelin 1. satırı

    anaPanel.add(new JLabel("Ürün adı: "));
    txtUrunAdi = new JTextField();
    anaPanel.add(txtUrunAdi);

    //panelin 2. satırı

    anaPanel.add(new JLabel("Birim fiyat (tl): "));
    txtFiyat = new JTextField();
    anaPanel.add(txtFiyat);

    //panelin 3. satırı

    anaPanel.add(new JLabel(""));
    txt
    anaPanel.add(txt);

    lblSonuc = new JLabel("Henüz hesaplama yapılmadı.");
    anaPanel.add(lblSonuc);

    btnHesapla.addActionListener(kdvHesapla());
    btnTemizle.addActionlistener(formuTemizle());

}

private void kdvHesapla () {
    String
}

}