package formislmleri2;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
public class standartform extends JFrame {
    private JTextField txturunAdi;
    private JTextField txtFiyat;
    private JLabel lblSonuc;

    public standartform(){
        setTitle("form örnek");
        setSize(428,260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        //panel
        JPanel anaPanel = new JPanel(new GridBagLayout());
        anaPanel.setBorder("20");

        //1.satırı
        anaPanel.add(new JLabel("URUN ADI"));
        txturunAdi = new JTextField();
        anaPanel.add(txturunAdi);
        //2.sıtır
        anaPanel.add(new JLabel("urun fiyatı"));
        txtFiyat= new JTextField();
        anaPanel.add(txtFiyat);
        //3.sıtırrr
        JButton btnHesapla = new JButton("kdvdahil hesapla %20");
        JButton btnTemizle = new JButton("temizle");
        anaPanel.add(btnHesapla);
        anaPanel.add(btnTemizle);

        //
    }

    private void kdvhesapla(){

        String urunAdi= txturunAdi.getText().trim();
        if(urunAdi.isEmpty()){

        }
    }
}
