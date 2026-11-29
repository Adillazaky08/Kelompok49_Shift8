import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Main extends JFrame {
    private ArrayList<String> daftarRekap = new ArrayList<>();
    private ArrayList<Double> daftarNilaiAkhir = new ArrayList<>();

    private JTextField fieldNama;
    private JTextField fieldTugas;
    private JTextField fieldUts;
    private JTextField fieldUas;
    private JLabel labelHasil;
    private JLabel labelRataRata;
    private JTextArea areaRekap;

    public Main() {
        setTitle("CekNilaiMhs - Kalkulator Nilai Mahasiswa | Kelompok49 Shift8");
        setSize(540, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(25, 55, 109));
        JLabel judul = new JLabel("SISTEM REKAP & PREDIKAT NILAI MAHASISWA");
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelHeader.add(judul);
        add(panelHeader, BorderLayout.NORTH);

        JPanel panelInput = new JPanel(new GridLayout(6, 2, 8, 8));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        panelInput.add(new JLabel("Nama Mahasiswa:"));
        fieldNama = new JTextField();
        panelInput.add(fieldNama);

        panelInput.add(new JLabel("Nilai Tugas (30%):"));
        fieldTugas = new JTextField();
        panelInput.add(fieldTugas);

        panelInput.add(new JLabel("Nilai UTS (35%):"));
        fieldUts = new JTextField();
        panelInput.add(fieldUts);

        panelInput.add(new JLabel("Nilai UAS (35%):"));
        fieldUas = new JTextField();
        panelInput.add(fieldUas);

        JButton btnHitung = new JButton("Hitung & Simpan");
        btnHitung.setBackground(new Color(39, 174, 96));
        btnHitung.setForeground(Color.WHITE);
        panelInput.add(btnHitung);

        JButton btnReset = new JButton("Hapus Semua Data");
        btnReset.setBackground(new Color(192, 57, 43));
        btnReset.setForeground(Color.WHITE);
        panelInput.add(btnReset);

        panelInput.add(new JLabel("Hasil Terakhir:"));
        labelHasil = new JLabel("-");
        labelHasil.setFont(new Font("SansSerif", Font.BOLD, 12));
        panelInput.add(labelHasil);

        JPanel panelTengah = new JPanel(new BorderLayout(5, 5));
        panelTengah.setBorder(BorderFactory.createEmptyBorder(0, 20, 5, 20));

        JPanel panelInfoRekap = new JPanel(new BorderLayout());
        panelInfoRekap.add(new JLabel("Daftar Nilai Mahasiswa:"), BorderLayout.WEST);
        labelRataRata = new JLabel("Rata-rata Kelas: 0.00");
        labelRataRata.setFont(new Font("SansSerif", Font.BOLD, 12));
        panelInfoRekap.add(labelRataRata, BorderLayout.EAST);
        panelTengah.add(panelInfoRekap, BorderLayout.NORTH);

        areaRekap = new JTextArea(8, 40);
        areaRekap.setEditable(false);
        areaRekap.setFont(new Font("Monospaced", Font.PLAIN, 12));
        panelTengah.add(new JScrollPane(areaRekap), BorderLayout.CENTER);

        JPanel kontainer = new JPanel(new BorderLayout());
        kontainer.add(panelInput, BorderLayout.NORTH);
        kontainer.add(panelTengah, BorderLayout.CENTER);
        add(kontainer, BorderLayout.CENTER);

        JPanel panelFooter = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelFooter.setBorder(BorderFactory.createEmptyBorder(0, 15, 5, 15));
        JLabel watermark = new JLabel("Kelompok49 Shift8");
        watermark.setFont(new Font("SansSerif", Font.ITALIC, 12));
        watermark.setForeground(Color.DARK_GRAY);
        panelFooter.add(watermark);
        add(panelFooter, BorderLayout.SOUTH);

        btnHitung.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesData();
            }
        });

        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                daftarRekap.clear();
                daftarNilaiAkhir.clear();
                perbaruiTampilan();
                labelHasil.setText("-");
                labelRataRata.setText("Rata-rata Kelas: 0.00");
            }
        });
    }

    private void prosesData() {
        String nama = fieldNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama mahasiswa wajib diisi!",
                    "Peringatan - Kelompok49 Shift8", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            double tugas = Double.parseDouble(fieldTugas.getText());
            double uts = Double.parseDouble(fieldUts.getText());
            double uas = Double.parseDouble(fieldUas.getText());

            if (tugas < 0 || tugas > 100 || uts < 0 || uts > 100 || uas < 0 || uas > 100) {
                JOptionPane.showMessageDialog(this, "Nilai harus berada di rentang 0 - 100!",
                        "Input Tidak Valid - Kelompok49 Shift8", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double nilaiAkhir = hitungNilaiAkhir(tugas, uts, uas);
            String grade = tentukanGrade(nilaiAkhir);
            String status = (nilaiAkhir >= 60.0) ? "LULUS" : "TIDAK LULUS";

            String hasilTeks = String.format("%s | Akhir: %.2f | Grade: %s (%s)",
                    nama, nilaiAkhir, grade, status);

            labelHasil.setText(hasilTeks);
            daftarRekap.add(hasilTeks);
            daftarNilaiAkhir.add(nilaiAkhir);

            perbaruiTampilan();
            kosongkanForm();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Masukkan angka yang valid pada kolom nilai!",
                    "Error Format - Kelompok49 Shift8", JOptionPane.ERROR_MESSAGE);
        }
    }

    private double hitungNilaiAkhir(double tugas, double uts, double uas) {
        return (tugas * 0.30) + (uts * 0.35) + (uas * 0.35);
    }

    private String tentukanGrade(double nilai) {
        if (nilai >= 80.0) {
            return "A";
        } else if (nilai >= 70.0) {
            return "B";
        } else if (nilai >= 60.0) {
            return "C";
        } else if (nilai >= 50.0) {
            return "D";
        } else {
            return "E";
        }
    }

    private void perbaruiTampilan() {
        areaRekap.setText("");
        double total = 0;

        for (int i = 0; i < daftarRekap.size(); i++) {
            areaRekap.append((i + 1) + ". " + daftarRekap.get(i) + "\n");
            total += daftarNilaiAkhir.get(i);
        }

        if (!daftarNilaiAkhir.isEmpty()) {
            double rataRata = total / daftarNilaiAkhir.size();
            labelRataRata.setText(String.format("Rata-rata Kelas: %.2f", rataRata));
        }
    }

    private void kosongkanForm() {
        fieldNama.setText("");
        fieldTugas.setText("");
        fieldUts.setText("");
        fieldUas.setText("");
        fieldNama.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}